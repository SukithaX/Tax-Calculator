import java.util.*;
class taxcal{
    static Scanner input = new Scanner(System.in); 
    static String choice; 
    
    public static void main(String args[]){
        while(true) {
		
			
            clearConsole();
		System.out.printf("%80s %n","   __  _______  ________ _______");
	    System.out.printf("%81s %n","  |  \\/       \\|        |       \\");
	    System.out.printf("%81s %n","   \\$|   $$$$$$|  $$$$$$\\$$$$$$$$");
	    System.out.printf("%78s %n","  |  |  $$     | $$__     | $$");
	    System.out.printf("%78s %n","  | $|  $$     | $$  \\    | $$");
	    System.out.printf("%78s %n","  | $|  $$   __| $$$$$    | $$");
	    System.out.printf("%78s %n","  | $|  $$__/  | $$_____  | $$");
	    System.out.printf("%78s %n","  | $$\\$$     $| $$     \\ | $$");
	    System.out.printf("%78s %n","   \\$$ \\$$$$$$  \\$$$$$$$$  \\$$");
	    System.out.println();
	    System.out.println();
	    System.out.println("  _________            __    __    ______               _         ______   _    _   _                      _________     _____    ______");
	    System.out.println(" |___   ___|    /\\     \\ \\  / /   / _____|      /\\     | |       /  ____| | |  | | | |             /\\     |___   ___|  / ____ \\  |  __  \\");
	    System.out.println("     | |       /  \\     \\ \\/ /   | |           /  \\    | |      |  |      | |  | | | |            /  \\        | |     | |    | | | |__ ) |");
	    System.out.println("     | |      / /\\ \\     > <     | |          / /\\ \\   | |      |  |      | |  | | | |           / /\\ \\       | |     | |    | | |   _  /");
	    System.out.println("     | |     / ____ \\   / . \\    | |_____    / ____ \\  | |____  |  |____  | |__| | | |______    / ____ \\      | |     | |____| | |  | \\ \\ ");
	    System.out.println("     |_|    /_/    \\_\\ /_/ \\_\\    \\______|  /_/    \\_\\ |______|  \\______|  \\____/  |________|  /_/    \\_\\     |_|      \\______/  |_ |  \\_\\");
	    System.out.println();
	    System.out.println();
	    System.out.println("=============================================================================================================================================");
	    System.out.println();

            
 
            
            System.out.print("Enter an Option to Continue > ");
            int num = input.nextInt();
            System.out.println();
            
            switch(num){
                case 1: 
                    withholdingtax();
                    break;
                case 2:
                    payabletax();
                    break;
                case 3:
                    incometax();
                    break;
                case 4:
                    sscl();
                    break;
                case 5:
                    leasing();
                    break;
                case 6: 
                    System.out.println("Exiting Programme");
                    return;
                default:
                    System.out.println("Invalid option");
                    pause();
            }
        }
    }
    
    public final static void clearConsole() {
        try {
            final String os = System.getProperty("os.name");
            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (final Exception e) {
            e.printStackTrace();
            
        }
    }
    
    public static void pause(){
        System.out.println("Press Enter to Continue...");
        input.nextLine();
        input.nextLine(); 
    }
    
    public static void displayMainMenu(){ 
        System.out.println();
        System.out.println("[01] WITHHOLDING TAX");
        System.out.println();
        System.out.println("[02] PAYABLE TAX");
        System.out.println();
        System.out.println("[03] INCOME TAX");
        System.out.println();
        System.out.println("[04] SOCIAL SECURITY CONTRIBUTION LEVY (SSCL) TAX");
        System.out.println();
        System.out.println("[05] LEASING PAYMENT");
        System.out.println();
        System.out.println("[06] EXIT");
        System.out.println();
        System.out.println("---------------------------------");
        System.out.println();
    }
    
    public static void withholdingtax(){
        String choice;
        
        do{
            clearConsole();
            wthmenu();
            
            System.out.print("Select Option : ");
            int wht = input.nextInt();
            
            switch(wht){
                case 1: 
                    renttax();
                    break;
                case 2:
                    bankintresttax();
                    break;
                case 3:
                    dividendtax(); 
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid option");
                    pause();
            }
            System.out.print("Do you want to continue With Withholding Tax? (Y/N) > ");
            choice = input.next();
            input.nextLine(); 
            
        } while(choice.equalsIgnoreCase("Y")); 
    }

    public static void wthmenu(){
		  System.out.println("\n===========================================");
        System.out.println("          	WITH HOLDING TAX		");
        System.out.println("===========================================");
        System.out.println();
        System.out.println("[01] RENT TAX");
        System.out.println();
        System.out.println("[02] BANK INTEREST TAX"); 
        System.out.println();
        System.out.println("[03] DIVIDEND TAX");
        System.out.println();
        System.out.println("[04] EXIT");
        System.out.println();
    }
    
    public static void renttax(){
        String choice;
        
        do{
            clearConsole();
            System.out.println("RENT TAX CALCULATION");
            System.out.println("====================");
            
            System.out.print("Enter your Rent :        ");
            int rent = input.nextInt();
            
            if (rent > 0){
                if (rent > 100000){
                    int renttax = rent * 10 / 100;
                    System.out.println("Your Rent Tax  :        " + renttax);
                } else {
                    System.out.println("You Don't have to pay rent tax");
                }
            } else {
                System.out.println("Invalid Information");
            }
            
            System.out.print("Do you want to calculate Rent Tax again? (Y/N) > ");
            choice = input.next();
            input.nextLine(); 
            
        } while(choice.equalsIgnoreCase("Y")); 
    }
    
    public static void bankintresttax(){
        String choice;
        do{
            clearConsole();
            System.out.println("BANK INTEREST TAX CALCULATION");
            System.out.println("============================");
            
            System.out.print("Enter your Bank Interest :        ");
            int banki = input.nextInt();
            double bi = (double)banki * 5 / 100;
            
            System.out.println("Your Interest Tax is " + bi); 
            
            System.out.print("Do you want to calculate Bank Interest Tax again? (Y/N) > ");
            choice = input.next();
            input.nextLine(); 
            
        } while(choice.equalsIgnoreCase("Y")); 
    }
    
    public static void dividendtax(){ 
        String choice;
        do{
            clearConsole();
            System.out.println("DIVIDEND TAX CALCULATION");
            System.out.println("========================");
            
            System.out.print("Enter your yearly Dividend : ");
            int divi = input.nextInt();
            
            if (divi > 100000){
                double di = (double)divi * 14 / 100;
                System.out.println("Your Dividend Tax is: " + di);
            } else {
                System.out.println("You don't have to pay dividend tax");
            }
            
            System.out.print("Do you want to calculate Dividend Tax again? (Y/N) > ");
            choice = input.next();
            input.nextLine(); 
            
        } while(choice.equalsIgnoreCase("Y")); 
    }
    
    public static void payabletax(){
        String choice;
        do{
            clearConsole();
		System.out.println("\n===========================================");
        System.out.println("         	 	PAYABLE TAX					");
        System.out.println("===========================================");
            
            input.nextLine(); 
            System.out.print("Input Employee name      - ");
            String ename = input.nextLine();
            
            System.out.print("Input Employee Salary      - ");
            double esalary = input.nextDouble();
            
            double taxR = esalary <= 141667 ? 0.06 :
                         esalary <= 183333 ? 0.12 :
                         esalary <= 225000 ? 0.18 :
                         esalary <= 266667 ? 0.24 :
                         esalary <= 308333 ? 0.30 :
                         esalary <= 1000000 ? 0.36 : 0.36;

            double itax = esalary * taxR;
            System.out.println();
            System.out.println("You have to pay income Tax per month - " + itax);
            
            if(esalary <= 100000){
                System.out.println("You don't have to pay tax");
            }
            
            System.out.print("Do you want to calculate another Payable Tax? (Y/N) > ");
            choice = input.next();
            input.nextLine(); 
            
        } while(choice.equalsIgnoreCase("Y")); 
    }
    
    public static void incometax(){
        String choice;
        do{
            clearConsole();
            System.out.println("\n===========================================");
        System.out.println("         	 	INCOME TAX					");
        System.out.println("===========================================");
            
            input.nextLine();
            System.out.print("Input Employee name      - ");
            String ename = input.nextLine();
            
            System.out.print("Input Employee Salary      - ");
            double esalary = input.nextDouble();
            
            double taxR = esalary <= 1700000 ? 0.06 :
                         esalary <= 2200000 ? 0.12 :
                         esalary <= 2700000 ? 0.18 :
                         esalary <= 3200000 ? 0.24 :
                         esalary <= 3700000 ? 0.30 : 0.36;

            double itax = esalary * taxR;
            System.out.println();
            System.out.println("You have to pay income Tax per month - " + itax);
            
            if(esalary <= 100000){
                System.out.println("You don't have to pay tax");
            }
            
            System.out.print("Do you want to calculate another Income Tax? (Y/N) > ");
            choice = input.next();
            input.nextLine(); 
            
        } while(choice.equalsIgnoreCase("Y")); 
    }
    
    public static void sscl(){
        String choice;
        do{
            clearConsole();
            System.out.println("\n===========================================");
        System.out.println("         	 		SSCL TAX					");
        System.out.println("===========================================");
            
            System.out.println("Input the value of the Service or the Good : ");
            double price = input.nextDouble();
            System.out.println();
            
            double st = price * 2.5 / 100;
            double nst = price * 102.5 / 100;
            
            double vattax = nst * 15 / 100;
            
            double sscltax = vattax + st;
            System.out.println("The SSCL Tax You have to pay : " + sscltax);
            
            System.out.print("Do you want to calculate another SSCL Tax? (Y/N) > ");
            choice = input.next();
            input.nextLine(); 
            
        } while(choice.equalsIgnoreCase("Y"));
    }
    
    public static void leasing(){
        String choice;
        do{
            clearConsole();
            leasingmenu();
            
            System.out.print("Select an option: ");
            int leaseop = input.nextInt();
            
            switch(leaseop){
                case 1:
                    calculate();
                    break;
                case 2:
                    category();
                    break;
                case 3:
                    findamount();
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Invalid option");
                    pause();
            }
            
            System.out.print("Do you want to continue with Leasing Payment? (Y/N) > ");
            choice = input.next();
            input.nextLine(); 
            
        } while(choice.equalsIgnoreCase("Y"));
    }
    
    public static void leasingmenu() {
        System.out.println("\n===========================================");
        System.out.println("          LEASING PAYMENT HOME PAGE");
        System.out.println("===========================================");
        System.out.println();
        System.out.println("1. Calculate Monthly Installment");
        System.out.println();
        System.out.println("2. Search Leasing Category");
        System.out.println();
        System.out.println("3. Find the Leasing Amount");
        System.out.println();
        System.out.println("4. Exit");
        System.out.println("===========================================");
    }
    
    public static void calculate(){
        String choice;
        
        do{
            clearConsole();
            System.out.println("MONTHLY INSTALLMENT CALCULATION");
            System.out.println("===============================");
            
            System.out.print("Enter Lease Amount: ");
            double lAmount = input.nextDouble();
            
            System.out.print("Enter Annual Interest rate (%): ");
            double lRate = input.nextDouble();
            
            System.out.print("Enter Number of Years (1-5): ");
            int ly = input.nextInt();
            
            if(ly >= 1 && ly <= 5){
                double monthlyrate = lRate / 100 / 12;
                int mon = ly * 12;
                double fcal = lAmount * monthlyrate / (1 - 1 / Math.pow(1 + monthlyrate, mon));
                System.out.printf("The Monthly Installment is: %.2f%n", fcal);
            } else {
                System.out.println("Invalid Years. Must be between 1 and 5.");
            }
            
            System.out.print("Do you want to calculate another Monthly Installment? (Y/N) > ");
            choice = input.next();
            input.nextLine(); 
            
        } while(choice.equalsIgnoreCase("Y"));
    }
    
    public static void category(){
        String choice;
        do{
            clearConsole();
            System.out.println("LEASING CATEGORY SEARCH");
            System.out.println("======================");
            
            System.out.print("Enter Lease Amount: ");
            double amount = input.nextDouble();
            
            System.out.print("Enter Interest Rate (%): ");
            double rate = input.nextDouble();
            
            System.out.println("\nLeasing Plans:");
            System.out.println("---------------------------------");
            
            for (int years = 3; years <= 5; years++) {
                double monthlyrate = rate / 100 / 12;
                int mon = years * 12;
                double fcal = amount * monthlyrate / (1 - 1 / Math.pow(1 + monthlyrate, mon));
                System.out.printf("%d years plan: Monthly Payment = %.2f%n", years, fcal);
            }
            
            System.out.print("Do you want to search another Leasing Category? (Y/N) > ");
            choice = input.next();
            input.nextLine(); 
            
        } while(choice.equalsIgnoreCase("Y"));
    }
    
    public static void findamount(){
        String choice;
        
        do{
            clearConsole();
            System.out.println("FIND LEASING AMOUNT");
            System.out.println("===================");
            
            System.out.print("Enter Monthly Payment: ");
            double monthlypay = input.nextDouble();
            
            System.out.print("Enter Annual Rate (%): ");
            double rate = input.nextDouble();
            
            System.out.print("Enter Number of Years (1-5): ");
            int years = input.nextInt();
            
            if(years >= 1 && years <= 5){
                double monthlyRate = rate / 100 / 12;
                int months = years * 12;
                double amount = monthlypay * (1 - 1 / Math.pow(1 + monthlyRate, months)) / monthlyRate;
                System.out.printf("Leasing amount you can afford: %.2f%n", amount);
            } else {
                System.out.println("Invalid Years. Must be between 1 and 5.");
            }
            
            System.out.print("Do you want to find another Leasing Amount? (Y/N) > ");
            choice = input.next();
            input.nextLine();
            
        } while(choice.equalsIgnoreCase("Y"));
    }
}
