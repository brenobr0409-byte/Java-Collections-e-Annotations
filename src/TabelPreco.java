import java.util.HashMap;

public class TabelPreco {

    public static void main(String[] args) {

        HashMap<String, Double> produtos = new HashMap<>();

        produtos.put("Samsung S 25 Ultra", 25.00);
        produtos.put("Iphone 17 Pro Max", 8.50);
        produtos.put("Xiaomi 17 Ultra", 5.00);

        produtos.put("Arroz", 30.00);

        System.out.println("Preço do arroz: R$ " + produtos.get("Arroz"));
    }
}
