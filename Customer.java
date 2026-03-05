/**
 * Title: ICT373 Software Architectures
 * Author: Darynn Claire Ng
 * Date: 18/9/2024
 * File Name: Customer.java
 * 
 * Purpose: This class represents a customer in the Online Weekly Personalized Magazine Service application. 
 * It provides functionality for managing customer details, including their name, email, and subscription to supplements. 
 * The class allows customers to subscribe to or unsubscribe from supplements and generates email content based on their 
 * subscriptions.
 * 
 * Assumptions/Conditions:
 * - The class assumes that the supplements are managed separately and have methods for retrieving their details.
 * - Customers are able to have multiple supplements, and this class manages the list of subscribed supplements.
 * - The getEmailText() method generates a formatted string representing the supplements the customer is subscribed to. 
 *   If no supplements are subscribed, it indicates this clearly.
 * - The toString() method provides a basic representation of the customer with their name and email.
 */

import java.util.ArrayList;

/**
 * The {@code Customer} class represents a customer in the magazine service system.
 * It contains information about the customer's name, email, and their subscribed supplements.
 * The class provides methods to manage supplements and generate email texts for the customer.
 */

public class Customer 
{
    /** The name of the customer. */
    protected String name;
    
    /** The email address of the customer. */
    protected String email;
    
    /** A list of supplements subscribed by the customer. */
    protected ArrayList<Supplement> supplements;

    /**
     * Constructs a {@code Customer} with the specified name and email.
     * Initializes the supplements list as an empty {@code ArrayList}.
     *
     * @param name  The name of the customer.
     * @param email The email address of the customer.
     */
    
    public Customer(String name, String email) 
    {
        this.name = name;
        this.email = email;
        this.supplements = new ArrayList<>();
    }

    /**
     * Subscribes the customer to a given supplement.
     * Adds the specified {@code Supplement} to the customer's list of subscribed supplements.
     *
     * @param supplement The supplement to be added to the subscription list.
     */
    
    public void subscribeSupplement(Supplement supplement) 
    {
        supplements.add(supplement);
    }

    /**
     * Unsubscribes the customer from a given supplement.
     * Removes the specified {@code Supplement} from the customer's list of subscribed supplements.
     *
     * @param supplement The supplement to be removed from the subscription list.
     */
    
    public void unsubscribeSupplement(Supplement supplement) 
    {
        supplements.remove(supplement);
    }

    /**
     * Generates the email text to be sent to the customer.
     * Includes the customer's name and a list of subscribed supplements with their costs.
     * If no supplements are subscribed, the email text will state "No supplements subscribed."
     *
     * @return A {@code String} containing the email text.
     */
    
    public String getEmailText() 
    {
        StringBuilder emailText = new StringBuilder("\nDear " + name + ",\nYour magazine is ready. \n\nSupplements:\n");
        
        for (Supplement s : supplements) 
        {
            emailText.append(s.getName()).append(" - $").append(s.getWeeklyCost()).append("\n");
        }
        
        if (supplements.isEmpty()) 
        {
            emailText.append("No supplements subscribed.\n");
        }
        
        return emailText.toString();
    }

    /**
     * Returns the name of the customer.
     *
     * @return The name of the customer.
     */
    
    public String getName() 
    {
        return name;
    }

    /**
     * Returns the email address of the customer.
     *
     * @return The email address of the customer.
     */
    
    public String getEmail() 
    {
        return email;
    }

    /**
     * Returns the list of supplements subscribed by the customer.
     *
     * @return An {@code ArrayList} of {@code Supplement} objects.
     */
    
    public ArrayList<Supplement> getSupplements() 
    {
        return supplements;
    }

    /**
     * Returns a string representation of the customer.
     * The format of the returned string is as follows:
     * <pre>
     * Customer Name: [name]
     * Email: [email]
     * </pre>
     *
     * @return A string containing the name and email of the customer.
     */
    
    // Override
    public String toString() 
    {
        return "Customer Name: " + this.name + "\n" +
               "Email: " + this.email;
    }
}
