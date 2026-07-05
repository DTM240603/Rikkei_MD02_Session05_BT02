//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        int iterations = 1_000_000;
        // 1. Đo thời gian với String
        long startString = System.currentTimeMillis();
        String str = "Hello";
        for (int i = 0; i < iterations; i++) {
            str = str + " World";
        }
        long endString = System.currentTimeMillis();
        System.out.println("Thời gian thực hiện với String: " + (endString - startString) + " ms");

        // 2. Đo thời gian với StringBuilder
        long startBuilder = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder("Hello");
        for (int i = 0; i < iterations; i++) {
            sb.append(" World");
        }
        long endBuilder = System.currentTimeMillis();
        System.out.println("Thời gian thực hiện với StringBuilder: " + (endBuilder - startBuilder) + " ms");

        // 3. Đo thời gian với StringBuffer
        long startBuffer = System.currentTimeMillis();
        StringBuffer sbf = new StringBuffer("Hello");
        for (int i = 0; i < iterations; i++) {
            sbf.append(" World");
        }
        long endBuffer = System.currentTimeMillis();
        System.out.println("Thời gian thực hiện với StringBuffer: " + (endBuffer - startBuffer) + " ms");

        // Nhận xét
        System.out.println("\nNhận xét:");
        System.out.println("- String: Không hiệu quả cho phép nối chuỗi nhiều lần do tạo ra nhiều đối tượng mới.");
        System.out.println("- StringBuilder: Hiệu quả và nhanh chóng, thích hợp cho nhiều thao tác nối chuỗi trong một luồng.");
        System.out.println("- StringBuffer: Tương tự như StringBuilder nhưng an toàn với đa luồng, có thể chậm hơn một chút do đồng bộ hóa.");
    }
}