/**
 * Title: ICT373 Software Architectures
 * Author: Darynn Claire Ng
 * Date: 18/9/2024
 * File Name: AssociateCustomer.java
 * 
 * Purpose: This class represents an associate customer in the Online Weekly Personalized Magazine Service application. 
 * Associate customers are users who do not pay for the magazine directly but are subscribed by a paying customer. 
 * The class extends the Customer class and provides functionality for managing associate customer details and 
 * displaying their information.
 * 
 * Assumptions/Conditions:
 * - The class assumes that the parent Customer class is properly implemented and provides basic customer attributes 
 *   such as name and email.
 * - Associate customers are expected to be managed by a paying customer, and their subscription details are linked 
 *   to the paying customer.
 * - The toString() method is used to provide a formatted string representation of the associate customer's details.
 */


/**
 * The {@code AssociateCustomer} class represents a customer who is associated with a paying customer.
 * It extends the {@code Customer} class and inherits its attributes and methods.
 * This class provides functionality to display the details of an associate customer.
 */

public class AssociateCustomer extends Customer 
{
    /**
     * Constructs an {@code AssociateCustomer} with the specified name and email.
     * This constructor initializes the {@code AssociateCustomer} with the given details by calling the
     * {@code Customer} class constructor.
     *
     * @param name  The name of the associate customer.
     * @param email The email address of the associate customer.
     */
	
    public AssociateCustomer(String name, String email) 
    {
        super(name, email);
    }

    /**
     * Returns a string representation of the associate customer, including their name and email address.
     * The format of the returned string is as follows:
     * <pre>
     * Customer Name: [name]
     * Email: [email]
     * </pre>
     *
     * @return A string containing the name and email of the associate customer.
     */
    
    public String toString() 
    {
        return "Customer Name: " + getName() + "\n" +
               "Email: " + getEmail();
    }
}