/**
 * Title: ICT373 Software Architectures
 * Author: Darynn Claire Ng
 * Date: 18/9/2024
 * File Name: PayingCustomer.java
 * 
 * Purpose: This class represents a paying customer in the Online Weekly Personalized Magazine Service application. 
 * Paying customers are users who directly pay for the magazine and have the ability to manage associate customers. 
 * The class extends the Customer class and includes functionality for managing payment methods, calculating monthly charges, 
 * and generating detailed email content for the customer and their associates.
 * 
 * Assumptions/Conditions:
 * - The class assumes that the Customer class is properly implemented and provides basic customer attributes such as name and email.
 * - Payment methods are managed as strings and may not reflect real-world secure payment practices.
 * - Associate customers are linked to the paying customer, and their subscription details are included in the monthly charge calculation.
 * - The getMonthlyCharge() method calculates the total monthly cost based on the supplements of the paying customer and their associates.
 * - The getMonthlyEmailText() method generates a formatted email content summarizing the total charge and details of the supplements for both the paying customer and their associates.
 * - The toString() method provides a formatted string representation of the paying customer, including their name, email, and payment method.
 */

import java.util.ArrayList;

/**
 * The {@code PayingCustomer} class represents a customer who makes payments for a magazine subscription.
 * It extends the {@code Customer} class and includes functionality for managing associated customers,
 * calculating monthly charges, and generating monthly email content.
 */

public class PayingCustomer extends Customer 
{
    /** The payment method used by the paying customer. */
    private PaymentMethod paymentMethod;
    
    /** A list of associate customers who are supported by this paying customer. */
    private ArrayList<AssociateCustomer> associateCustomers;

    /**
     * Constructs a {@code PayingCustomer} with the specified name, email, and payment method.
     * Initializes the list of associate customers as an empty {@code ArrayList}.
     *
     * @param name The name of the paying customer.
     * @param email The email address of the paying customer.
     * @param paymentMethod The {@code PaymentMethod} used by the paying customer.
     */
    
    public PayingCustomer(String name, String email, PaymentMethod paymentMethod) 
    {
        super(name, email);
        this.paymentMethod = paymentMethod;
        this.associateCustomers = new ArrayList<>();
    }

    /**
     * Adds an associate customer to the list of associate customers.
     *
     * @param customer The {@code AssociateCustomer} to be added.
     */
    
    public void addAssociateCustomer(AssociateCustomer customer) 
    {
        associateCustomers.add(customer);
    }

    /**
     * Removes an associate customer from the list of associate customers.
     *
     * @param customer The {@code AssociateCustomer} to be removed.
     */
    
    public void removeAssociateCustomer(AssociateCustomer customer) 
    {
        associateCustomers.remove(customer);
    }

    /**
     * Calculates the total monthly charge for this paying customer and their associated customers.
     * The charge includes the cost of all supplements for both the paying customer and their associates.
     *
     * @return The total monthly charge as a {@code double}.
     */
    
    public double getMonthlyCharge() 
    {
        double totalCost = 0;
        
        for (Supplement s : supplements) 
        {
            totalCost += s.getWeeklyCost() * 4;
        }
        
        for (AssociateCustomer ac : associateCustomers) 
        {
            for (Supplement s : ac.getSupplements()) 
            {
                totalCost += s.getWeeklyCost() * 4;
            }
        }
        return totalCost;
    }

    /**
     * Generates the monthly email content for this paying customer, including the total monthly charge
     * and the list of supplements for both the paying customer and their associate customers.
     *
     * @return The monthly email content as a {@code String}.
     */
    
    public String getMonthlyEmailText() 
    {
        StringBuilder emailText = new StringBuilder("\n\nDear " + name + ",\n");
        emailText.append("\nYour total monthly charge is $").append(getMonthlyCharge()).append(".\n");
        emailText.append("\nApplicable amount has been charged to your account.\n");
        emailText.append("\n------------------------------------\n");
        emailText.append("\nProof of Purchase:\n\n[Your Subscription]\n\n");

        // List supplements for paying customer
        for (Supplement s : supplements) 
        {
            emailText.append(s.getName()).append(" - $").append(s.getWeeklyCost() * 4).append("\n\n");
        }

        // List supplements for associate customers
        for (AssociateCustomer ac : associateCustomers) 
        {
            emailText.append("\n\n[Associate's Subscription]\n\n").append(ac.getName()).append("\n\n");
            for (Supplement s : ac.getSupplements()) 
            {	
                emailText.append(s.getName()).append(" - $").append(s.getWeeklyCost() * 4).append("\n\n");
            }
        }
        return emailText.toString();
    }
    
    /**
     * Returns a string representation of this paying customer, including their name, email, and payment method.
     *
     * @return A {@code String} representing the paying customer.
     */
    
    // Override
    public String toString() 
    {
        return "Paying Customer Name: " + name + "\n" +
               "Email: " + email + "\n" +
               paymentMethod.toString();
    }
}