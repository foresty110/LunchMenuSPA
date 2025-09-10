public class Menu {
    private String name;
    private String price;
    private String spicy;

    public Menu() {
    }

    public Menu(String name, String price, String spicy) {
        this.name = name;
        this.price = price;
        this.spicy = spicy;
    }

    public String getName() {
        return name;
    }

    public String getPrice() {
        return price;
    }

    public String getSpicy() {
        return spicy;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public void setSpicy(String spicy) {
        this.spicy = spicy;
    }

    public void myString(){
        System.out.println("name: " + name + " price: " + price + " spicy: " + spicy);
    }

}

