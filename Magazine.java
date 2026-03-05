/**
 * Title: ICT373 Software Architectures
 * Author: Darynn Claire Ng
 * Date: 18/9/2024
 * File Name: Magazine.java
 * 
 * Purpose: This class represents a magazine in the Online Weekly Personalized Magazine Service application. 
 * It manages the list of customers subscribed to the magazine and the supplements available. 
 * The class provides functionality to add and remove customers, generate weekly and monthly emails, and 
 * manage the supplements associated with the magazine.
 * 
 * Assumptions/Conditions:
 * - The class assumes that the Customer and Supplement classes are implemented correctly and provide necessary 
 *   methods and attributes.
 * - The generateWeeklyEmails() method generates email content for all customers based on their current subscriptions.
 * - The generateMonthlyEmails() method generates email content specifically for paying customers, including their 
 *   total charges.
 * - The addSupplement() method adds supplements to the magazine's list, and `getSupplements()` retrieves them.
 */

import java.util.ArrayList;

/**
 * The {@code Magazine} class represents a magazine that has a weekly cost and can have multiple supplements.
 * It maintains a list of customers and provides methods to manage those customers and generate emails.
 */

public class Magazine 
{
    /** The weekly cost of the magazine. */
    private double weeklyCost;
    
    /** A list of supplements available for the magazine. */
    private ArrayList<Supplement> supplements;
    
    /** A list of customers who are subscribed to the magazine. */
    protected ArrayList<Customer> customers;

    /**
     * Constructs a {@code Magazine} with the specified weekly cost.
     * Initializes the list of supplements and customers as empty {@code ArrayList} objects.
     *
     * @param weeklyCost The weekly cost of the magazine.
     */
    
    public Magazine(double weeklyCost) 
    {
        this.weeklyCost = weeklyCost;
        this.supplements = new ArrayList<>();
        this.customers = new ArrayList<>();
    }

    /**
     * Adds a customer to the magazine's list of customers.
     *
     * @param customer The {@code Customer} to be added.
     */
    
    public void addCustomer(Customer customer) 
    {
        customers.add(customer);
    }

    /**
     * Removes a customer from the magazine's list of customers.
     *
     * @param customer The {@code Customer} to be removed.
     */
    
    public void removeCustomer(Customer customer) 
    {
        customers.remove(customer);
    }

    /**
     * Generates and prints weekly emails for all customers.
     * Calls the {@code getEmailText()} method on each customer to obtain the email content.
     */
    
    public void generateWeeklyEmails() 
    {
        for (Customer c : customers) 
        {
            System.out.println(c.getEmailText());
        }
    }

    /**
     * Generates and prints monthly emails for all paying customers.
     * Calls the {@code getMonthlyEmailText()} method on each {@code PayingCustomer} to obtain the email content.
     */
    
    public void generateMonthlyEmails() 
    {
        for (Customer c : customers) 
        {
            if (c instanceof PayingCustomer) 
            {
                System.out.println(((PayingCustomer)c).getMonthlyEmailText());
            }
        }
    }

    /**
     * Adds a supplement to the magazine's list of supplements.
     *
     * @param supplement The {@code Supplement} to be added.
     */
    
    public void addSupplement(Supplement supplement) 
    {
        supplements.add(supplement);
    }

    /**
     * Returns the list of supplements available for the magazine.
     *
     * @return An {@code ArrayList} of {@code Supplement} objects.
     */
    
    public ArrayList<Supplement> getSupplements() 
    {
        return supplements;
    }
}