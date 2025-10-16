// This class is used to store information about each item such as id, weight and price.

public class Data_Fields {

    // variables to hold item details
    private String item_id;
    private int weight;
    private float price;

    // constructor to initialize the data fields
    public Data_Fields(String item_id, int weight, float price) {
        this.item_id = item_id;
        this.weight = weight;
        this.price = price;
    }

    // method to get item id
    public String getItemId() {
        return item_id;
    }

    // method to get weight
    public int getWeight() {
        return weight;
    }

    // method to get price
    public float getPrice() {
        return price;
    }
}
