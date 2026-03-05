/**
 * Title: ICT373 Software Architectures
 * Author: Darynn Claire Ng
 * Date: 18/9/2024
 * File Name: Supplement.java
 * 
 * Purpose: This class represents a supplement available in the Online Weekly Personalized Magazine Service application. 
 * It stores details about the supplement, including its name and weekly cost. 
 * The class provides methods to access and modify these details, as well as a formatted string representation of the supplement.
 * 
 * Assumptions/Conditions:
 * - The class assumes that the supplement has a name and a weekly cost associated with it.
 * - The toString() method provides a formatted string that includes the supplement's name and its weekly cost.
 * - The class is designed to work in conjunction with the Customer and Magazine classes, which manage subscriptions.
 */

/**
 * The {@code Supplement} class represents a supplement that can be included in a magazine.
 * Each supplement has a name and a weekly cost associated with it.
 */

public class Supplement  
{
    /** The name of the supplement. */
    private String name;
    
    /** The weekly cost of the supplement. */
    private double weeklyCost;

    /**
     * Constructs a {@code Supplement} with the specified name and weekly cost.
     *
     * @param name The name of the supplement.
     * @param weeklyCost The cost of the supplement per week.
     */
    
    public Supplement(String name, double weeklyCost) 
    {
        this.name = name;
        this.weeklyCost = weeklyCost;
    }

    /**
     * Returns the name of this supplement.
     *
     * @return The name of the supplement.
     */
    
    public String getName() 
    {
        return name;
    }

    /**
     * Sets the name of this supplement.
     *
     * @param name The new name for the supplement.
     */
    
    public void setName(String name) 
    {
        this.name = name;
    }

    /**
     * Returns the weekly cost of this supplement.
     *
     * @return The weekly cost of the supplement.
     */
    
    public double getWeeklyCost() 
    {
        return weeklyCost;
    }

    /**
     * Sets the weekly cost of this supplement.
     *
     * @param weeklyCost The new weekly cost for the supplement.
     */
    
    public void setWeeklyCost(double weeklyCost) 
    {
        this.weeklyCost = weeklyCost;
    }

    /**
     * Returns a string representation of this supplement.
     * The string includes the name of the supplement and its weekly cost.
     *
     * @return A {@code String} representing the supplement.
     */
    
    // Override
    public String toString() 
    {
        return "Supplement: " + name + ", Weekly Cost: $" + weeklyCost;
    }
}