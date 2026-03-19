import entities.Customer;
import entities.Order;
import entities.Product;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Application {

    public static void main(String[] args) {

        Product p1 = new Product(1L, "Book 1", "Books", 120.0);
        Product p2 = new Product(2L, "Book 2", "Books", 90.0);
        Product p3 = new Product(3L, "Toy", "Baby", 40.0);
        Product p4 = new Product(4L, "T-shirt", "Boys", 80.0);
        Product p5 = new Product(5L, "Shoes", "Boys", 100.0);
        Product p6 = new Product(6L, "Laptop", "Tech", 900.0);

        List<Product> products = List.of(p1, p2, p3, p4, p5, p6);

        Customer c1 = new Customer(1L, "Mario", 1);
        Customer c2 = new Customer(2L, "Luca", 2);
        Customer c3 = new Customer(3L, "Anna", 1);

        Order o1 = new Order(
                1L,
                "Delivered",
                LocalDate.of(2025, 3, 1),
                LocalDate.of(2025, 3, 5),
                List.of(p1, p3),
                c1
        );

        Order o2 = new Order(
                2L,
                "Delivered",
                LocalDate.of(2025, 3, 2),
                LocalDate.of(2025, 3, 6),
                List.of(p4, p5),
                c2
        );

        Order o3 = new Order(
                3L,
                "Pending",
                LocalDate.of(2025, 3, 3),
                LocalDate.of(2025, 3, 7),
                List.of(p6),
                c1
        );

        Order o4 = new Order(
                4L,
                "Delivered",
                LocalDate.of(2025, 3, 4),
                LocalDate.of(2025, 3, 8),
                List.of(p2, p3, p4),
                c3
        );

        Order o5 = new Order(
                5L,
                "Pending",
                LocalDate.of(2025, 3, 5),
                LocalDate.of(2025, 3, 9),
                List.of(p1, p6),
                c2
        );
        List<Order> orders = List.of(o1, o2, o3, o4, o5);


        // ESERCIZIO 1
        System.out.println("ESERCIZIO 1");

        Map<Customer, List<Order>> ordiniPerCliente = orders.stream()
                .collect(Collectors.groupingBy(Order::getCustomer));

        ordiniPerCliente.forEach((customer, listaOrdini) -> {
            System.out.println(customer);
            System.out.println(listaOrdini);
        });

        // ESERCIZIO 2
        System.out.println("ESERCIZIO 2");

        Map<Customer, Double> totalePerCliente = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getCustomer,
                        Collectors.summingDouble(Order::calculateTotal)
                ));

        totalePerCliente.forEach((customer, totale) ->
                System.out.println(customer.getName() + " -> " + totale)
        );
        // ESERCIZIO 3
        System.out.println("ESERCIZIO 3");

        Optional<Double> prezzoMassimo = products.stream()
                .map(Product::getPrice)
                .max(Double::compareTo);

        if (prezzoMassimo.isPresent()) {
            List<Product> prodottiPiuCostosi = products.stream()
                    .filter(p -> p.getPrice().equals(prezzoMassimo.get()))
                    .toList();

            prodottiPiuCostosi.forEach(System.out::println);
        }
        // ESERCIZIO 4

        System.out.println("ESERCIZIO 4");

        double mediaImporti = orders.stream()
                .mapToDouble(Order::calculateTotal)
                .average()
                .orElse(0.0);

        System.out.println("Media importi ordini: " + mediaImporti);
    }
}