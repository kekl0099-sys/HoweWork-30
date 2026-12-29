package kg.attractor.java.homework;

import com.google.gson.Gson;
import kg.attractor.java.homework.domain.Customer;
import kg.attractor.java.homework.domain.Item;
import kg.attractor.java.homework.domain.Order;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;
import java.util.stream.Collectors;

public class RestaurantOrders {
    // Этот блок кода менять нельзя! НАЧАЛО!
    private List<Order> orders;

    private RestaurantOrders(String fileName) {
        var filePath = Path.of("data", fileName);
        Gson gson = new Gson();
        try {
            orders = List.of(gson.fromJson(Files.readString(filePath), Order[].class));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static RestaurantOrders read(String fileName) {
        var ro = new RestaurantOrders(fileName);
        ro.getOrders().forEach(Order::calculateTotal);
        return ro;
    }

    public List<Order> getOrders() {
        return orders;
    }
    // Этот блок кода менять нельзя! КОНЕЦ!

    //----------------------------------------------------------------------
    //------   Реализация ваших методов должна быть ниже этой линии   ------
    //----------------------------------------------------------------------

    public static void printOrders(List<Order> orders) {
        orders.forEach(order -> System.out.println("Клиент " + order.getCustomer().getFullName()
                + " | Сумма " + order.getTotal() + " | Доставка " + order.isHomeDelivery()));
    }

    public static List<Order> getTopNOrders(List<Order> orders, int n) {
        return orders.stream()
                .sorted(Comparator.comparingDouble(Order::getTotal).reversed())
                .limit(Math.max(0, n)).collect(Collectors.toList());
    }

    public static List<Order> getBottomNOrders(List<Order> orders, int n) {
        return orders.stream()
                .sorted(Comparator.comparingDouble(Order::getTotal))
                .limit(Math.max(0, n)).collect(Collectors.toList());
    }

    public static List<Order> getHomeDeliOrders(List<Order> orders) {
        return orders.stream()
                .filter(Order::isHomeDelivery)
                .collect(Collectors.toList());
    }

    public static Order getHomeDeliveryOrder(List<Order> orders, boolean mostExpensive) {
        return orders.stream()
                .filter(Order::isHomeDelivery).reduce((order1, order2) -> {
                    if (mostExpensive) {
                        return order1.getTotal() > order2.getTotal() ? order1 : order2;
                    } else {
                        return order1.getTotal() < order2.getTotal() ? order1 : order2;
                    }
                }).orElse(null);
    }

    public static List<Order> getOrdersBetween(List<Order> orders, double minOrderTotal, double maxOrderTotal) {
        return orders.stream()
                .filter(order -> order.getTotal() > minOrderTotal && order.getTotal() < maxOrderTotal)
                .collect(Collectors.toList());
    }

    public static double getTotalAllOrders(List<Order> orders) {
        return orders.stream().mapToDouble(Order::getTotal).sum();
    }

    public static List<String> getUniqalEmails(List<Order> orders){
        return orders.stream()
                .map(order -> order.getCustomer().getEmail())
                .collect(Collectors.toCollection(TreeSet::new))
                .stream().collect(Collectors.toList());
    }

    public static Map<String, List<Order>> getOrdersByCustomer(List<Order> orders) {
        return orders.stream().collect(Collectors.groupingBy(order -> order.getCustomer().getFullName()));
    }

    public static Map<String, Double>  getCustomerTotal(List<Order> orders) {
        return orders.stream()
                .collect(Collectors.groupingBy(
                        order -> order.getCustomer().getFullName(), Collectors.summingDouble(Order::getTotal)));
    }

    public static Map.Entry<String, Double> getCustomerWithMaxTotal(List<Order> orders) {
        return getCustomerTotal(orders).entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .orElse(null);
    }

    public static Map.Entry<String, Double> getCustomerWithMinTotal(List<Order> orders) {
        return getCustomerTotal(orders).entrySet().stream()
                .min(Map.Entry.comparingByValue())
                .orElse(null);
    }

    public static Map<String, Integer> getProductAmounts(List<Order> orders) {
        return orders.stream()
                .flatMap(order -> order.getItems().stream())
                .collect(Collectors.groupingBy(
                        Item::getName,
                        Collectors.summingInt(Item::getAmount)
                ));
    }

}
