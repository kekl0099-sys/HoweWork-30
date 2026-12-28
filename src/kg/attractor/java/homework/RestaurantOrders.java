package kg.attractor.java.homework;

import com.google.gson.Gson;

import kg.attractor.java.homework.domain.Order;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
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

    public void printOrders() {
        orders.forEach(order -> {
            System.out.println("Клиент: " +
                    order.getCustomer().getFullName());

            System.out.println("Эмайл: " +
                    order.getCustomer().getEmail());

            System.out.println("Товары: " +
                    order.getItems().stream().
                            map(item -> item.getName()
                                    + "x" + item.getAmount())
                            .collect(Collectors.joining(", ")));

            System.out.println("Доставка: " +
                    order.isHomeDelivery());

            System.out.println("Общ стоимость: " + order.getTotal());



        });
    }
}
