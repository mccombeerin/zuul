/**
 * Class of different items found in rooms, each item has a name, description and weight.
 *
 * @author Erin Mccombe
 * @version March 20, 2026
 */
public class Item
{
    private String description;
    private double weight;
    private String name;

    /**
     * Create new item with a description and weight
     * 
     * @param itemDescription is the description of the item
     * @param itemWeight is the weight of the item
     * @param itemName is the name of the item
     */
    public Item(String itemDescription, double itemWeight, String itemName)
    {
        description = itemDescription;
        weight = itemWeight;
        name = itemName;
    }

    /**
     * Returns description of the item
     *
     * @return a string description of the item
     */
    public String getDescription()
    {
        return name + " with description: " + description + " with a weight of " + weight;
    }
    
    /**
     * Return name of item
     *
     * @return a string name of item
     */
    public String getName()
    {
        return name;
    }
}