import java.util.*;

import java.util.*;
class Account {
	//instance variables
	protected float bal,with,dep;
	protected int accno,areaCode;
	//method to get balence
	public void enterBal() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter balance:");
		bal=sc.nextInt();
	}
}

class Deposit extends Account{
	Scanner sc=new Scanner(System.in);
	//text menu
	public void Text() {
		System.out.println("*****FUN MODE WORLD BANK****");
		System.out.println("Welcome! Please enter your details below:");
		System.out.println("Enter 1 for if you are a manager\n 2 if you are customer");
		System.out.println();
		
	}
	//menu for customer
	public void menuCustomer() {
		System.out.println("Customer Main Menu\n\n Choose One Option To Be Procced");
		System.out.println("1.Add Acccount\n 2.Access Existing Account \n3.Print Account Data\n4.Exit Program");
		System.out.println("Enter your choice:");
		System.out.println();
	}
	//menu to perform operations
	public void menu2() {
		System.out.println("Account Menu\n\n Choose one Option to be proceed");
		System.out.println("1.Check Bank balence\n 2.Withdraw Funds\n3.Deposit Funds \n4.Exit Program");
		
	}
	//menu for manager
	public void menuManager() {
		System.out.println("Manager Main Menu \n\n Choose one option to be proceed");
		System.out.println("1.Delete account\n 2.View Account Data\n3.Exit Program");
		System.out.println("Enter your choice");
		System.out.println();
	}
	
	
}


class Withdraw extends Account {
    // instance variables of user
    protected int dob, pin, mainPin;
    protected String name, fullName, surname;
    Scanner sc = new Scanner(System.in);

    // method to get details
    public void accDetails() {
        System.out.println("Account Holder Details:");
        
        // first name
        System.out.print("First Name: ");
        name = sc.nextLine();
        
        // last name
        System.out.print("Last Name: ");
        surname = sc.nextLine();
        
        // full name
        fullName = name + " " + surname;
        
        // account no
        System.out.print("Account No (5 digits): ");
        accno = sc.nextInt();
        
        // dob
        System.out.print("Enter DOB (DDMMYYYY): ");
        dob = sc.nextInt();
        
        // mainpin = DOB for testing
        mainPin = dob;
        
        // area code
        System.out.print("Area Code: ");
        areaCode = sc.nextInt();
        System.out.println("\nAccount created successfully!\n\n");
    }

    // method to display data
    public void displayData() {
        System.out.println("\n--- Account Holder Details ---");
        System.out.println("Name: " + fullName);
        System.out.println("Account Number: " + accno);
        System.out.println("Date of Birth: " + dob);
        System.out.println("Area Code: " + areaCode);
        System.out.println("Balance: " + bal);
    }

    // method to check balance
    public void checkBal() {
        System.out.println("Your account balance is " + bal);
    }

    // method to withdraw money
    public void withdraw() {
        System.out.print("Enter amount to be withdrawn: ");
        with = sc.nextInt();

        if (with > bal) {
            System.out.println("Insufficient balance! Your balance is " + bal);
        } else if (with > 50000) {
            System.out.println("Error: Prior Notice not submitted (limit 50,000).");
        } else {
            bal = bal - with;
            System.out.println("Rupees " + with + " withdrawn. New Balance = " + bal);
        }
    }

    // method to deposit money
    public void deposit() {
        System.out.print("Enter amount to be deposited: ");
        dep = sc.nextInt();
        bal = bal + dep;
        System.out.println("Deposit successful. New Balance = " + bal);
    }

    // method to enter pin
    public boolean enterPin() {
        System.out.print("Enter your pin: ");
        pin = sc.nextInt();
        if (pin == mainPin) {
            System.out.println("Welcome Back...");
            return true;
        } else {
            System.out.println("Incorrect PIN.");
            return false;
        }
    }

    // method to search account number
    public boolean search(int x) {
        return accno == x;
    }
}



class Bank {

    public static void main(String[] args) {
        Deposit d = new Deposit();
        Withdraw w[] = new Withdraw[100]; // Array of Withdraw objects (accounts)
        Scanner sc = new Scanner(System.in);

        int ch1, ch2, ch3, ch4, n = 0, i = 0, j, k, flag = 0, mpin, del, an, disp;
        char ans1, ans2;

        do {
            d.Text(); // Show welcome menu (Manager / Customer)
            ch3 = sc.nextInt();

            // ------------------- Manager Section -------------------
            if (ch3 == 1) {
                do {
                    System.out.println("Enter your pin:");
                    mpin = sc.nextInt();

                    if (mpin == 123) {
                        System.out.println("Welcome Back Manager");
                        System.out.println();
                        break;
                    } else {
                        System.out.println("Incorrect PIN. Try again");
                        System.out.println();
                    }

                } while (mpin != 123);

                d.menuManager(); // Show manager menu
                ch4 = sc.nextInt();

                switch (ch4) {
                    case 1: // Delete account
                        if (n == 0) {
                            System.out.println("Add Account Holder data First");
                        } else {
                            System.out.println("Enter account number of client to be deleted:");
                            del = sc.nextInt();
                            for (j = 0; j <= n - 1; j++) {
                                if (w[j].search(del)) {
                                    flag = 1;
                                    // Shift array elements left after deletion
                                    for (k = j; k <= n - 2; k++) {
                                        w[k] = w[k + 1];
                                    }
                                    n--;
                                    break;
                                }
                            }
                        }

                        if (flag == 1) {
                            System.out.println("Account Holder data has been deleted");
                            flag = 0;
                        } else
                            System.out.println("Account Holder data does not exist");
                        break;

                    case 2: // Display account
                        System.out.println("Enter account number whose data is to be displayed:");
                        disp = sc.nextInt();
                        for (j = 0; j <= n - 1; j++) {
                            if (w[j].search(disp)) {
                                w[j].displayData(); // FIXED: use w[j], not w[i]
                                flag = 1;
                                break;
                            }
                        }
                        if (flag == 0) {
                            System.out.println("Account Holder data does not exist");
                        }
                        flag = 0;
                        break;

                    case 3: // Exit
                        System.out.println("Thank you! Have a Good day!");
                        break;

                    default:
                        System.out.println("Invalid choice. Try again.");
                }
            }

            // ------------------- Customer Section -------------------
            else if (ch3 == 2) {
                do {
                    d.menuCustomer(); // Show customer menu
                    ch1 = sc.nextInt();

                    switch (ch1) {
                        case 1: // Create new account
                            n++;
                            w[i] = new Withdraw();
                            w[i].accDetails();
                            i++;
                            break;

                        case 2: // Banking operations
                            System.out.println("Enter account number:");
                            an = sc.nextInt();
                            flag = 0;

                            for (j = 0; j <= n - 1; j++) {
                            	if (w[j].search(an)) {
                            	    flag = 1;
                            	    if (w[j].enterPin()) {   // assume enterPin() returns true if correct
                            	        do {
                            	            d.menu2(); // Banking menu
                            	            System.out.println("\nEnter your choice:");
                            	            ch2 = sc.nextInt();

                            	            switch (ch2) {
                            	                case 1:
                            	                    w[j].checkBal();
                            	                    break;
                            	                case 2:
                            	                    w[j].withdraw();
                            	                    break;
                            	                case 3:
                            	                    w[j].deposit();
                            	                    break;
                            	                case 4:
                            	                    System.out.println("Thank You! Have A Good Day!");
                            	                    break;
                            	                default:
                            	                    System.out.println("Incorrect option. Try again.");
                            	            }
                            	        } while (ch2 != 4);
                            	    } else {
                            	        System.out.println("Incorrect PIN. Returning to main menu.");
                            	    }
                            	    break;
                            	}
                            }
                            if (flag == 0) {
                                System.out.println("Account does not exist");
                                System.out.println();
                            }
                            break;

                        case 3: // Display account data
                            System.out.println("Enter account number whose data is to be displayed:");
                            disp = sc.nextInt();
                            flag = 0;
                            for (j = 0; j <= n - 1; j++) {
                                if (w[j].search(disp)) {
                                    w[j].displayData();
                                    flag = 1;
                                    break;
                                }
                            }
                            if (flag == 0)
                                System.out.println("Account Holder Data Does Not Exist.");
                            break;

                        case 4: // Exit
                            System.out.println("Thank You! Have A Good Day!");
                            break;

                        default:
                            System.out.println("Incorrect option. Try Again.");
                            break;
                    }

                } while (ch1 != 4);
            }

            // ------------------- Invalid Choice -------------------
            else {
                System.out.println("Incorrect Option. The Program Has Been Terminated.");
            }

            // Ask if user wants to continue
            System.out.println("Would you like to perform another operation? (Y/N)");
            ans2 = sc.next().charAt(0);

            if (ans2 != 'y' && ans2 != 'Y') {
                System.out.println("Thank You For Using The System! Have A Great Day!");
            }

        } while (ans2 == 'y' || ans2 == 'Y');
    }
}
