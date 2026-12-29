package kg.attractor.java;

import kg.attractor.java.homework.RestaurantOrders;
import kg.attractor.java.homework.domain.Order;
import kg.attractor.java.lesson.MovieCollection;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        // это для занятия
//        var movieCollection = MovieCollection.readFromJson();

        // это для домашки
        // выберите любое количество заказов, какое вам нравится.

        //var orders = RestaurantOrders.read("orders_100.json").getOrders();
        //var orders = RestaurantOrders.read("orders_1000.json").getOrders();
        //var orders = RestaurantOrders.read("orders_10_000.json").getOrders();

        // протестировать ваши методы вы можете как раз в этом файле (или в любом другом, в котором вам будет удобно)

        var orders = RestaurantOrders.read("orders_100.json").getOrders();
        System.out.println("-----------------------------------------------------------------------");
        System.out.println("\nПРВЕРКА ПЕРВОЙ ЧАСТИ");

        System.out.println("\nВСЕ ЗАКАЗЫ");
        RestaurantOrders.printOrders(orders);

        System.out.println("\nСАМЫЕ ДОРОГИЕ ЗАКАЗЫ");
        RestaurantOrders.printOrders(RestaurantOrders.getTopNOrders(orders, 5));

        System.out.println("\nСАМЫЕ ДЕШЁВЫЕ ЗАКАЗЫ");
        RestaurantOrders.printOrders(RestaurantOrders.getBottomNOrders(orders, 5));

        System.out.println("\nЗАКАЗЫ НА ДОМ");
        RestaurantOrders.printOrders(RestaurantOrders.getHomeDeliOrders(orders));

        System.out.println("\nСАМЫЙ ДОРОГОЙ ЗАКАЗ НА ДОМ");
        Order expensive = RestaurantOrders.getHomeDeliveryOrder(orders, true);

        if (expensive != null) {
            RestaurantOrders.printOrders(List.of(expensive));
        } else {
            System.out.println("Заказов на дом нет");
        }

        System.out.println("\nСАМЫЙ ДЕШЁВЫЙ ЗАКАЗ НА ДОМ");
        Order cheap = RestaurantOrders.getHomeDeliveryOrder(orders, false);

        if (cheap != null) {
            RestaurantOrders.printOrders(List.of(cheap));
        } else {
            System.out.println("Заказов на дом нет");
        }

        System.out.println("\nЗАКАЗЫ МЕЖДУ 100 И 1000");
        RestaurantOrders.printOrders(RestaurantOrders.getOrdersBetween(orders, 100, 1000));

        System.out.println("\nОБЩАЯ СТОИМОСТЬ");
        System.out.println(RestaurantOrders.getTotalAllOrders(orders));


        System.out.println("\nУНИКАЛЬНЫЕ EMAIL");
        RestaurantOrders.getUniqalEmails(orders)
                .forEach(System.out::println);
        System.out.println("-----------------------------------------------------------------------");

        System.out.println("-----------------------------------------------------------------------");
        System.out.println("\nПРВЕРКА ВТОРОЙ ЧАСТИ");

        System.out.println("\nЗАКАЗЫ КАЖДОГО КЛИЕНТА");

        RestaurantOrders.getOrdersByCustomer(orders)
                .forEach((name, customerOrders) -> {
                    System.out.println("\nКлиент: " + name);
                    RestaurantOrders.printOrders(customerOrders);});

        System.out.println("\nОБЩАЯ СУММА ЗАКАЗОВ КЛИЕНТОВ");

        RestaurantOrders.getCustomerTotal(orders)
                .forEach((name, total) -> System.out.println(name + " | " + total));

        System.out.println("\nКЛИЕНТ С МАКСИМАЛЬНОЙ СУММОЙ");

        var maxCustomer = RestaurantOrders.getCustomerWithMaxTotal(orders);

        if (maxCustomer != null) {
            System.out.println(maxCustomer.getKey() + " | " + maxCustomer.getValue());
        }

        System.out.println("\nКЛИЕНТ С МИНИМАЛЬНОЙ СУММОЙ");

        var minCustomer = RestaurantOrders.getCustomerWithMinTotal(orders);

        if (minCustomer != null) {
            System.out.println(minCustomer.getKey() + " | " + minCustomer.getValue());
        }

        System.out.println("\nПРОДАННЫЕ ТОВАРЫ");

        RestaurantOrders.getProductAmounts(orders)
                .forEach((name, amount) ->
                        System.out.println(name + " | " + amount));
        System.out.println("-----------------------------------------------------------------------");
    }
}
