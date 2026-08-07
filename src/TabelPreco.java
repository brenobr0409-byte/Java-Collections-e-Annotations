import java.util.HashMap;

public class TabelPreco {

    public static void main(String[] args) {

        HashMap<String, Double> produtos = new HashMap<>();

        produtos.put("Samsung S 25 Ultra", 5300.0);
        produtos.put("Iphone 17 Pro Max", 10000.0);
        produtos.put("Xiaomi 17 Ultra", 6000.0);

        produtos.put("Samsung S 25 Ultra", 4000.0);

        System.out.println("Preço do SmartPhone: R$ " + produtos.get("Samsung S 25 Ultra"));
    }
}
