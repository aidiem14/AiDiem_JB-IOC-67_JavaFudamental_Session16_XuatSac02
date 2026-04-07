package XuatSac02;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        List<Order> list = new ArrayList<>();
        list.add(new Order(1, "Nguyễn Văn A", LocalDate.of(2025, 3, 10), LocalDate.of(2025, 3, 15)));
        list.add(new Order(2, "Trần Thị B", LocalDate.of(2025, 3, 12), null));
        list.add(new Order(3, "Lê Văn C", LocalDate.of(2025, 3, 15), LocalDate.of(2025, 3, 18)));
        list.add(new Order(4, "Phạm Thị D", LocalDate.of(2025, 3, 16), LocalDate.of(2025, 3, 20)));
        list.add(new Order(5, "Hoàng Văn E", LocalDate.of(2025, 3, 20), null));

        System.out.println("--- TOÀN BỘ ĐƠN HÀNG ---");
        printOrders(list);

        System.out.println("\n--- CÁC ĐƠN HÀNG ĐÃ GIAO ---");
        List<Order> delivered = list.stream()
                .filter(o -> o.getDeliveryDate().isPresent())
                .collect(Collectors.toList());
        printOrders(delivered);

        System.out.println("\n--- CÁC ĐƠN HÀNG CHƯA GIAO ---");
        List<Order> notDelivered = list.stream()
                .filter(o -> o.getDeliveryDate().isEmpty())
                .collect(Collectors.toList());
        printOrders(notDelivered);

        System.out.println("\n--- SỐ ĐƠN ĐÃ GIAO TỪ 17/03/2025 ĐẾN 23/03/2025 ---");
        LocalDate start = LocalDate.of(2025, 3, 17);
        LocalDate end = LocalDate.of(2025, 3, 23);

        long count = list.stream()
                .filter(o -> o.getDeliveryDate().isPresent())
                .filter(o -> {
                    LocalDate dDate = o.getDeliveryDate().get();
                    return !dDate.isBefore(start) && !dDate.isAfter(end);
                })
                .count();
        System.out.println("Số lượng: " + count + " đơn hàng");
    }

    public static void printOrders(List<Order> orders) {
        orders.forEach(o -> System.out.println(o.toDisplayString()));
    }
}
