/**
 * Title: ICT373 Software Architectures
 * Author: Darynn Claire Ng
 * Date: 18/9/2024
 * File Name: PaymentMethod.java
 * 
 * Purpose: This class represents a payment method used by paying customers in the Online Weekly Personalized Magazine Service application. 
 * It stores payment details such as credit card information or bank account details. 
 * The class provides a formatted string representation of the payment method used.
 * 
 * Assumptions/Conditions:
 * - The class assumes that either a credit card or a bank account is provided, but not both simultaneously.
 * - The toString() method provides a string representation of the payment method, indicating which type is used.
 */

/**
 * The {@code PaymentMethod} class represents a payment method used for transactions.
 * It can store either a credit card number or a bank account number.
 */

public class PaymentMethod 
{
    /** The credit card number for payment. */
    private String creditCard;
    
    /** The bank account number for payment. */
    private String bankAccount;

    /**
     * Constructs a {@code PaymentMethod} with the specified credit card number and bank account number.
     *
     * @param creditCard The credit card number for payment, or {@code null} if not applicable.
     * @param bankAccount The bank account number for payment, or {@code null} if not applicable.
     */
    
    public PaymentMethod(String creditCard, String bankAccount) 
    {
        this.creditCard = creditCard;
        this.bankAccount = bankAccount;
    }

    /**
     * Returns a string representation of this payment method.
     * The string will include either the credit card number or the bank account number, depending on which one is set.
     * If neither is set, it indicates that no payment method is available.
     *
     * @return A {@code String} representing the payment method.
     */
    
    // Override
    public String toString() 
    {
        if (creditCard != null) 
        {
            return "Payment Method: Credit\nCredit Card No.: " + creditCard;
        } else if (bankAccount != null) {
            return "Payment Method: Bank\nBank Account No.: " + bankAccount;
        } else {
            return "Payment Method: No payment method";
        }
    }
}