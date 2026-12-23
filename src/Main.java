public class Main{
    public static void main(String[] args) {
        Product[] product = new Product[5];
        product[0] = new Product();
        product[0].setName("Iphone");
        product[0].setCategory("Smartphones");
        product[0].setPrice(500000);
        product[1] = new Product("AirPods", "Audio", 80000);
        product[2] = new Product();
        product[2].setName("Guitar");
        product[2].setCategory("Music");
        product[2].setPrice(65000);
        product[3] = new Product("Piano", "Music", 320000);
        product[4] = new Product("Keyboard", "Gaming", 25000);
        System.out.println("===== PRODUCT MANAGMENT SYSTEM =====");
        System.out.println();
        for (int i = 0; i < product.length; i++){
            System.out.println(product[i]);
        }
    }

}