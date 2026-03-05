/**
 * Title: ICT373 Software Architectures
 * Author: Darynn Claire Ng
 * Date: 18/9/2024
 * File Name: Client.java
 * 
 * Purpose: This class is the main entry point for the Online Weekly Personalized Magazine Service application. 
 * It provides a command-line interface for users to interact with the application, allowing them to 
 * construct magazines, manage customers, generate emails, and handle other functionalities related to 
 * the magazine service.
 * 
 * Assumptions/Conditions: 
 * - The application assumes that a valid magazine and at least one supplement are created before adding 
 *   customers.
 * - Users must follow the provided menu options to interact with the system. Invalid inputs leads to the menu 
 *   being closed by the program.
 */

import java.util.regex.Pattern;
import java.util.Scanner;

/**
 * The {@code Client} class provides a command-line interface for managing an online weekly personalized magazine service.
 * It allows users to construct magazines with supplements, manage customer details, and print emails for customers.
 * The class includes options for creating magazines, adding/removing customers, and generating weekly and monthly emails.
 */

public class Client 
{
    private static Scanner scanner = new Scanner(System.in);
    private static Magazine magazine;
    
    /**
     * Displays the details of the student including name, student number,
     * mode of enrollment, tutor name, tutorial attendance day, and time.
     */
    
    public void displayStudentDetails() {
        System.out.println("Student Name: Darynn Claire Ng");
        System.out.println("Student Number: 35302037");
        System.out.println("Mode of Enrollment: Full Time");
        System.out.println("Tutor's Name: Mr. Loo Poh Kok");
        System.out.println("Tutorial Attendance: Wednesday 2.15 pm to 5.15 pm");
    }
    
    /**
     * The main method displays a menu for user interaction and processes the selected option.
     * The options include constructing a magazine, managing customers, and printing emails.
     * The program continues running until the user chooses to exit.
     *
     * @param args Command-line arguments (not used).
     */
    
    public static void main(String[] args) 
    {
    	// Display my student details
        Client manager = new Client();
        System.out.println();
        manager.displayStudentDetails();
        
        boolean exit = false;

        while (!exit) 
        {
        	System.out.println("\n----------------------------------------------------------");
            System.out.println("\t\n       Online Weekly Personalized Magazine Service\n");
            System.out.println("----------------------------------------------------------");
            System.out.println("\na. Construct magazine with supplements");
            System.out.println("b. Construct array of 5 - 6 different customers");
            System.out.println("c. Print weekly emails for all customers (4 weeks)");
            System.out.println("d. Print end-of-month emails for paying customers");
            System.out.println("e. Add a new customer");
            System.out.println("f. Remove an existing customer");
            System.out.println("g. Exit");
            System.out.print("\nSelect an option: ");

            char choice = scanner.next().charAt(0);
            scanner.nextLine();

            switch (choice) 
            {
                case 'a':
                    constructMagazineWithSupplements();
                    break;
                case 'b':
                    constructCustomers();
                    break;
                case 'c':
                    printWeeklyEmails();
                    break;
                case 'd':
                    printMonthlyEmails();
                    break;
                case 'e':
                    addNewCustomer();
                    break;
                case 'f':
                    removeCustomer();
                    break;
                case 'g':
                    exit = true;
                    System.out.println("\nMenu has been closed.");
                    break;
                default:
                    System.out.println("\nInvalid option, please try again.");
                    System.out.println("\nAvailable options: a, b, c, d, e, f, g.");
            }
        }
    }

    /**
     * Constructs a magazine with predefined supplements.
     * The magazine is initialized with a base cost and four supplements: Sports, Technology, Health, and Fashion.
     */
    
    private static void constructMagazineWithSupplements() 
    {
        System.out.println("\nCreating magazine with supplements...");

        magazine = new Magazine(5.00);
        magazine.addSupplement(new Supplement("Sports", 2.50));
        magazine.addSupplement(new Supplement("Technology", 3.00));
        magazine.addSupplement(new Supplement("Health", 2.00));
        magazine.addSupplement(new Supplement("Fashion", 2.75));

        System.out.println("\nMagazine created with 4 supplements.");
        System.out.println("\n\n[NEW!] 4 Supplements:");
        System.out.println("\n-  1. Sports");
        System.out.println("\n-  2. Technology");
        System.out.println("\n-  3. Health");
        System.out.println("\n-  4. Fashion\n");
    }
    
    /**
     * Constructs a list of customers with their details and subscription information.
     * Includes both paying and associate customers. 
     * Associate customers can be added under paying customers.
     */
    
    private static void constructCustomers() 
    {
        if (magazine == null) 
        {
            System.out.println("\nPlease construct magazine by selecting option a.");
            return;
        }

        System.out.println("\nCreating customers...");

        PaymentMethod pm1 = new PaymentMethod("1111-2222-3333-4444", null);
        PayingCustomer pc1 = new PayingCustomer("Alice", "alice@example.com", pm1);
        pc1.subscribeSupplement(magazine.getSupplements().get(0)); // Sports
        pc1.subscribeSupplement(magazine.getSupplements().get(1)); // Technology

        PayingCustomer pc2 = new PayingCustomer("Bob", "bob@example.com", new PaymentMethod("5555-6666-7777-8888", null));
        pc2.subscribeSupplement(magazine.getSupplements().get(2)); // Health

        AssociateCustomer ac1 = new AssociateCustomer("Charlie", "charlie@example.com");
        ac1.subscribeSupplement(magazine.getSupplements().get(3)); // Fashion

        AssociateCustomer ac2 = new AssociateCustomer("David", "david@example.com");
        AssociateCustomer ac3 = new AssociateCustomer("Eva", "eva@example.com");

        pc2.addAssociateCustomer(ac1); // Bob pays for Charlie
        pc2.addAssociateCustomer(ac2); // Bob pays for David

        magazine.addCustomer(pc1);
        magazine.addCustomer(pc2);
        magazine.addCustomer(ac1);
        magazine.addCustomer(ac2);
        magazine.addCustomer(ac3);

        System.out.println("\n5 - 6 customers created.");
        printAllCustomers(); // Print all customer details after creating them
    }
    
    /**
     * Prints weekly emails for all customers over a period of 4 weeks.
     * Generates and displays emails for each week.
     */
    
    private static void printWeeklyEmails() 
    {
        if (magazine == null || magazine.customers.isEmpty()) 
        {
            System.out.println("\nNo customers available.\n\nPlease construct magazine and add customers.");
            return;
        }

        System.out.println("\nPrinting weekly emails for 4 weeks...\n");
        for (int week = 1; week <= 4; week++) 
        {
        	System.out.println("\n-----------------------------");
            System.out.println("\n\nWeek " + week + " Emails:");
            magazine.generateWeeklyEmails();
        }
    }
    
    /**
     * Prints end-of-month emails for paying customers.
     * Generates and displays monthly emails based on customer subscriptions.
     */
    
    private static void printMonthlyEmails() 
    {
        if (magazine == null || magazine.customers.isEmpty()) 
        {
            System.out.println("\nNo paying customers available.\n\nPlease construct magazine and add paying customers.");
            return;
        }

        System.out.println("\nPrinting end-of-month emails for paying customers...");
        magazine.generateMonthlyEmails();
    }
    
    /**
    * Adds a new customer to the magazine service.
     * Prompts the user for customer details and type (paying or associate) and adds the customer accordingly.
     * Ensures that the name does not contain symbols, numbers, or special characters.
    */
    private static void addNewCustomer() 
    {
    if (magazine == null) {
        System.out.println("\nNo magazines constructed.\n\nUnable to add customers.\n\nPlease construct magazine by selecting option a.");
        return;
    }

    System.out.print("\nEnter customer type (paying / associate): ");
    String type = scanner.nextLine();

    String name;
    while (true) {
        System.out.print("\nEnter name: ");
        name = scanner.nextLine();
        
        // Validate that the name only contains letters and spaces
        if (!isValidName(name)) {
            System.out.println("\nName should not contain symbols, numbers, and special characters. \n\nPlease re-enter the name.");
        } else {
            break; // valid name, exit the loop
        }
    }

    System.out.print("\nEnter email: ");
    String email = scanner.nextLine();

    if (type.equalsIgnoreCase("paying")) 
    {
        System.out.print("\nEnter payment method (credit / bank): ");
        String paymentType = scanner.nextLine();

        PaymentMethod paymentMethod;
        if (paymentType.equalsIgnoreCase("credit")) {
            System.out.print("\nEnter credit card number: ");
            String cardNumber = scanner.nextLine();
            paymentMethod = new PaymentMethod(cardNumber, null);
        } else {
            System.out.print("\nEnter bank account number: ");
            String bankAccount = scanner.nextLine();
            paymentMethod = new PaymentMethod(null, bankAccount);
        }

        PayingCustomer payingCustomer = new PayingCustomer(name, email, paymentMethod);
        magazine.addCustomer(payingCustomer);
        } 
        else if (type.equalsIgnoreCase("associate")) 
        {
        AssociateCustomer associateCustomer = new AssociateCustomer(name, email);
        magazine.addCustomer(associateCustomer);
        } 
        else 
        {
        System.out.println("\nInvalid customer type.");
        return;
    }

    // Print all customer details after adding a new customer
    printAllCustomers();
}
    
    /**
     * Prints a list of all customers currently registered with the magazine.
     */
    
    private static void printAllCustomers() 
    {
        if (magazine.customers.isEmpty()) 
        {
            System.out.println("\nNo customers available.");
            return;
        }

        System.out.println("\n\nList of Customers:");
        int index = 1;
        for (Customer customer : magazine.customers) 
        {
        	System.out.println();
            System.out.println(index + ". " + customer);
            index++;
            System.out.println();
        }
    }

    /**
    * Removes a customer from the magazine service.
    * Prompts the user for the name of the customer to remove and performs the removal if the customer exists.
    * Ensures that the name does not contain symbols, numbers, or special characters.
    */
    private static void removeCustomer() 
    {
    if (magazine == null || magazine.customers.isEmpty()) 
    {
        System.out.println("\nNo customers available for removal.\n\nPlease add customers by selecting option e.");
        return;
    }

    String name;
    while (true) {
        System.out.print("\nEnter the name of the customer to remove: ");
        name = scanner.nextLine();
        
        // Validate that the name only contains letters and spaces
        if (!isValidName(name)) {
            System.out.println("\nName should not contain symbols, numbers, and special characters. \n\nPlease re-enter the name.");
        } else {
            break; // valid name, exit the loop
        }
    }

    Customer customerToRemove = null;
    for (Customer c : magazine.customers) 
    {
        if (c.name.equalsIgnoreCase(name)) 
        {
            customerToRemove = c;
            break;
        }
    }

    if (customerToRemove != null) 
    {
        magazine.removeCustomer(customerToRemove);
        System.out.println("\nCustomer " + name + " removed.");
    } 
    else 
    {
        System.out.println("\nCustomer not found.");
    }

    // Print all customer details after removing a customer
    printAllCustomers();
}

    /**
    * Validates if a name contains only letters and spaces.
    * Returns true if the name is valid, false otherwise.
    *
    * @param name The name to validate.
    * @return true if the name contains only letters and spaces, false otherwise.
    */
    private static boolean isValidName(String name) 
    {
    return Pattern.matches("^[a-zA-Z\\s]+$", name);
    }
}