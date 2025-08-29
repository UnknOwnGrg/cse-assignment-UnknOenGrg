import java.util.HashMap;
import java.util.Map;

public class InventoryManager {
    private Map<String, Integer> stock = new HashMap<>();

    /**
     * Adds the specified quantity of an item to the inventory.
     * @param itemName The name of the item.
     * @param quantity The quantity to add.
     * (potential defect: no check for negative)
     */
    public void addItem(String itemName, int quantity) {
    if (quantity <= 0) {
        throw new IllegalArgumentException("Quantity must be positive.");
    }

    if (stock.containsKey(itemName)) {
        stock.put(itemName, stock.get(itemName) + quantity);
    } else {
        stock.put(itemName, quantity);
    }
}

    /**
     * Removes the specified quantity of an item from the inventory.
     * @param itemName The name of the item.
     * @param quantity The quantity to remove.
     * (potential defect: no exception for non-existent item or insufficient stock)
     */

    public void removeItem(String itemName, int quantity) {
    if (quantity <= 0) {
        throw new IllegalArgumentException("Quantity should be positive.");
    }

    if (!stock.containsKey(itemName)) {
        throw new IllegalArgumentException("Item does not exists.");
    }

    int currentStock = stock.get(itemName);
    if (currentStock < quantity) {
        throw new IllegalArgumentException("Insufficient stock to remove.");
    }

    stock.put(itemName, currentStock - quantity);
}


    /**
     * Gets the current quantity of an item.
     * @param itemName The name of the item.
     * @return The quantity, or 0 if not found.
     *(potential defect: should perhaps throw exception if not found)
     */
    public int getQuantity(String itemName) {
        return stock.getOrDefault(itemName, 0);
    }
}