import java.util.*;
class Swigg 
{
	static Scanner sc = new Scanner (System.in);
	private static HashMap<String,String> users= new HashMap<>();
	public static void main(String[] args) throws Exception 
	{
		System.out.println("Install Swigg First");
		System.out.println(" Installing...............");
		Thread.sleep(3000);
		System.out.println("Installtion is Successful Completed");
		
		System.out.println("1.signin");
		System.out.println("2.Login");
		
		
		System.out.print("Enter the login/signup:");
		int in_up=sc.nextInt();
	    switch(in_up){
			
			case 1 -> {
				signup();
			}
			case 2 -> {
				login();
			}
			
			default ->{
				System.out.println("Invalid in-up");
			}
			}
			Thread.sleep(3000);
			System.out.println("..................This are the restaurants List...........");
			System.out.println("\t\t 1. Elanthernal Restaurant \t\t");
			System.out.println("\t\t 2. Harshini Restaurant \t\t");
			System.out.println("\t\t 3. Kokila Restaurant \t\t");
			
			System.out.println("Processing...............");
			Thread.sleep(2000);
			
			System.out.print("\t choice the restaurant :\t");
			int choice_res= sc.nextInt();
			
			switch (choice_res)
			{
			case 1 -> 
			{
				System.out.println("\t\t\t Welcome to elanthernal Restaurant \t\t\t");
				
				System.out.println("\t\t\t Select the Food Time \t\t\t");
				Thread.sleep(1000);
				
				System.out.println("1.Breakfast Menu");
				System.out.println("2.Lunch Menu");
				System.out.println("3.Dinner Menu");
				
				System.out.print("Select the Menu");
				int menu_ER= sc.nextInt();
				
				switch(menu_ER)
				{
					case 1 ->
					{
						System.out.println("****************the Breakfast Menu are ****************");
						
						System.out.println("\t\t 1. Idle\t\t");
						System.out.println("\t\t 2. dosa\t\t");
						System.out.println("\t\t 3. Poori\t\t");
						
						System.out.print("Select the food :");
						int food_br=sc.nextInt();
						
						switch(food_br){
							case 1->
							{
								System.out.println("idle");
								double price=10;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
								
							}
							case 2->{
								System.out.println("dosa");
								double price=60;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
							}
							case 3->{
								System.out.println("poori");
								double price=50;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
							}
							default ->{
								System.out.println("Invalid Menu");
							}
						}
						
						
					}
					
					case 2->{
						System.out.println("****************the Lunch Menu are ****************");
						
						System.out.println("\t\t 1. Chicken Briyani\t\t");
						System.out.println("\t\t 2. Mutton Briyani\t\t");
						System.out.println("\t\t 3. Full Meals\t\t");
						
						System.out.print("Select the food :");
						int food_br=sc.nextInt();
						
						switch(food_br){
							case 1->
							{
								System.out.println("Chicken briyani");
								double price=140;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
								
							}
							case 2->{
								System.out.println("Mutton briyani");
								double price=280;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
							}
							case 3->{
								System.out.println("full meals");
								double price=250;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
							}
							default ->{
								System.out.println("Invalid Menu");
							}
						}
						
					}
					
					case 3 ->{
						System.out.println("****************the Dinner Menu are ****************");
						
						System.out.println("\t\t 1. chapathi\t\t");
						System.out.println("\t\t 2. dosa\t\t");
						System.out.println("\t\t 3. parota\t\t");
						
						System.out.print("Select the food :");
						int food_br=sc.nextInt();
						
						switch(food_br){
							case 1->
							{
								System.out.println("chapathi");
								double price=10;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
								
							}
							case 2->{
								System.out.println("dosa");
								double price=60;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
							}
							case 3->{
								System.out.println("Parota");
								double price=50;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
							}
							default ->{
								System.out.println("Invalid Menu");
							}
						}
						
					}
					
					default -> {
						System.out.println("Invalid menu choice");
					} 		
				}
			}
			
			case 2 -> {
				System.out.println("\t\t\t Welcome to Harshini Restaurant \t\t\t");
				
				
				System.out.println("\t\t\t Select the Food Time \t\t\t");
				Thread.sleep(1000);
				
				System.out.println("1.Breakfast Menu");
				System.out.println("2.Lunch Menu");
				System.out.println("3.Dinner Menu");
				
				System.out.print("Select the Menu");
				int menu_ER= sc.nextInt();
				
				switch(menu_ER)
				{
					case 1 ->
					{
						System.out.println("****************the Breakfast Menu are ****************");
						
						System.out.println("\t\t 1. Idle\t\t");
						System.out.println("\t\t 2. dosa\t\t");
						System.out.println("\t\t 3. Poori\t\t");
						
						System.out.print("Select the food :");
						int food_br=sc.nextInt();
						
						switch(food_br){
							case 1->
							{
								System.out.println("idle");
								double price=10;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
								
							}
							case 2->{
								System.out.println("dosa");
								double price=60;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
							}
							case 3->{
								System.out.println("poori");
								double price=50;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
							}
							default ->{
								System.out.println("Invalid Menu");
							}
						}
						
						
					}
					
					case 2->{
						System.out.println("****************the Lunch Menu are ****************");
						
						System.out.println("\t\t 1. Chicken Briyani\t\t");
						System.out.println("\t\t 2. Mutton Briyani\t\t");
						System.out.println("\t\t 3. Full Meals\t\t");
						
						System.out.print("Select the food :");
						int food_br=sc.nextInt();
						
						switch(food_br){
							case 1->
							{
								System.out.println("Chicken briyani");
								double price=140;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
								
							}
							case 2->{
								System.out.println("Mutton briyani");
								double price=280;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
							}
							case 3->{
								System.out.println("full meals");
								double price=250;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
							}
							default ->{
								System.out.println("Invalid Menu");
							}
						}
						
					}
					
					case 3 ->{
						System.out.println("****************the Dinner Menu are ****************");
						
						System.out.println("\t\t 1. chapathi\t\t");
						System.out.println("\t\t 2. dosa\t\t");
						System.out.println("\t\t 3. parota\t\t");
						
						System.out.print("Select the food :");
						int food_br=sc.nextInt();
						
						switch(food_br){
							case 1->
							{
								System.out.println("chapathi");
								double price=10;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
								
							}
							case 2->{
								System.out.println("dosa");
								double price=60;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
							}
							case 3->{
								System.out.println("Parota");
								double price=50;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
							}
							default ->{
								System.out.println("Invalid Menu");
							}
						}
						
					}
					
					default -> {
						System.out.println("Invalid menu choice");
					} 		
				}
			}
			
			case 3 -> {
				System.out.println("\t\t\t Welcome to Kokila Restaurant \t\t\t");
				
				
				System.out.println("\t\t\t Select the Food Time \t\t\t");
				Thread.sleep(1000);
				
				System.out.println("1.Breakfast Menu");
				System.out.println("2.Lunch Menu");
				System.out.println("3.Dinner Menu");
				
				System.out.print("Select the Menu");
				int menu_ER= sc.nextInt();
				
				switch(menu_ER)
				{
					case 1 ->
					{
						System.out.println("****************the Breakfast Menu are ****************");
						
						System.out.println("\t\t 1. Idle\t\t");
						System.out.println("\t\t 2. dosa\t\t");
						System.out.println("\t\t 3. Poori\t\t");
						
						System.out.print("Select the food :");
						int food_br=sc.nextInt();
						
						switch(food_br){
							case 1->
							{
								System.out.println("idle");
								double price=10;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
								
							}
							case 2->{
								System.out.println("dosa");
								double price=60;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
							}
							case 3->{
								System.out.println("poori");
								double price=50;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
							}
							default ->{
								System.out.println("Invalid Menu");
							}
						}
						
						
					}
					
					case 2->{
						System.out.println("****************the Lunch Menu are ****************");
						
						System.out.println("\t\t 1. Chicken Briyani\t\t");
						System.out.println("\t\t 2. Mutton Briyani\t\t");
						System.out.println("\t\t 3. Full Meals\t\t");
						
						System.out.print("Select the food :");
						int food_br=sc.nextInt();
						
						switch(food_br){
							case 1->
							{
								System.out.println("Chicken briyani");
								double price=140;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
								
							}
							case 2->{
								System.out.println("Mutton briyani");
								double price=280;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
							}
							case 3->{
								System.out.println("full meals");
								double price=250;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
							}
							default ->{
								System.out.println("Invalid Menu");
							}
						}
						
					}
					
					case 3 ->{
						System.out.println("****************the Dinner Menu are ****************");
						
						System.out.println("\t\t 1. chapathi\t\t");
						System.out.println("\t\t 2. dosa\t\t");
						System.out.println("\t\t 3. parota\t\t");
						
						System.out.print("Select the food :");
						int food_br=sc.nextInt();
						
						switch(food_br){
							case 1->
							{
								System.out.println("chapathi");
								double price=10;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
								
							}
							case 2->{
								System.out.println("dosa");
								double price=60;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
							}
							case 3->{
								System.out.println("Parota");
								double price=50;
								System.out.print("Enter the Quantity :");
								double quantity=  sc.nextDouble();
								double Total_amount= price * quantity;
								System.out.println("Total amount :" + Total_amount);
								Payment(Total_amount);
							}
							default ->{
								System.out.println("Invalid Menu");
							}
						}
						
					}
					
					default -> {
						System.out.println("Invalid menu choice");
					} 		
				}
			}
			
			default ->{
				System.out.println("Invalid choice of Restaurant");
			}
			
	    }
	}
		private static void signup()
		{
			System.out.println("enter the username :");
		    String username = sc.next();
			
			System.out.println ("enter the password:");
			String password = sc.next();
			
			if(users.containsKey(username))
			{
				System.out.println("Username and password are already sigup please login");
			}
			
			else 
			{
				users.put(username, password);
				System.out.println("Welcome the Swigg.........");
			}
		}
		
		private static void login(){
			System.out.print("enter the username :");
			String username = sc.next();
			
			
			
			if (!users.containsKey(username))
			{
				System.out.println("username is not found! first sigup the swigg");
				
			} else {
			System.out.print("enter the password:");
			String password = sc.next();
			
			if(users.get(username).equals(password))
			{
				System.out.println(" login succesfully!... Welcome swigg");
			}
			else 
				{
				System.out.println(" Wrong password....... Check the password");
			}
			
		}
		}
		private static void Payment(double Total_amount) throws Exception
		{
			 
			 System.out.println("1.order");
			 System.out.println("2.Cancle");
			 
			 System.out.print(" Conform the order /cancle the Order:");
			 int order=sc.nextInt();
			 
			 if(order==1)
				 {
				System.out.println("Your order is conformed . Proceed to the Payement mode ");
				
				System.out.println("Processing........");
				Thread.sleep(3000);
				
				System.out.println("1.Gpay");
				System.out.println("2.phonePe");
				int payement_mode=sc.nextInt();
				switch(payement_mode){
					case 1-> {
						System.out.println("Redirecting to the Gpay.............");
						System.out.println("Enter the total amount: " + Total_amount);
						
						System.out.print("Confirm the amount :");
						int amount=sc.nextInt();
						System.out.println("Processing.........");
						if(Total_amount==amount){
							
							int random_otp=(int)(Math.random()*5678+3456);
							System.out.println("enter the Otp:"+random_otp);
							System.out.print("enter the otp here:");
							int user_otp=sc.nextInt();
							
							System.out.println("Verifying the Otp............");
							Thread.sleep(2000);
							if(random_otp==user_otp){
								
							System.out.println("\tPayment is recevied.Your order delived in few Mintues\t");
						}
						else{
							System.out.println("\t\tWrong  Otp\t");
						}
					}
					
				}
				case 2 ->{
					System.out.println("Redirecting to the PhonePe.............");
						System.out.println("Enter the total amount: " + Total_amount);
						
						System.out.println("Confirm the amount");
						int amount=sc.nextInt();
						System.out.println("Processing.........");
						if(Total_amount==amount)
						{
							
							int random_otp=(int)(Math.random()*5678+3456);
							System.out.println("enter the Otp:"+random_otp);
							System.out.print("enter the otp here:");
							int user_otp=sc.nextInt();
							
							System.out.println("Verifying the Otp............");
							Thread.sleep(2000);
							if(random_otp==user_otp){
								
							System.out.println("\tPayment is recevied.Your order delived in few Mintues\t");
						}
						else{
							System.out.println("\t\tWrong  Otp\t");
						}
					}
					
				
				
				}
				}
			 }
			 else if (order == 2)
			 {
				 System.out.println("Your order is Cancled.");
			 }
			 else {
				System.out.println(" something went wrong / your choose the correct option");
			 }
			 
			 
				
		}

}
