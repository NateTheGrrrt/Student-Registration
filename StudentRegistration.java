//Nathan Talbot CIS406 Student Registration Lab//
package studentRegistration;

import java.util.Scanner;

public class StudentRegistration {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		        System.out.println("Student Registration Form");
		        
		                System.out.print("Enter first name: ");;
		                        String firstName = input.nextLine();
		                        
		                                System.out.print("Enter last name: ");;
		                                        String lastName = input.nextLine();
		                                        
		                                                System.out.print("Enter year of birth: ");;
		                                                        String birthYear = input.nextLine();
		                                                        
		                                                                String fullName = firstName + " " + lastName;
		                                                                        String password = firstName + "*" + birthYear;
		                                                                        
		                                                                                System.out.println("\nWelcome " + fullName + "!");
		                                                                                        System.out.println("Your registration is complete.");
		                                                                                                System.out.println("Full Name: " + fullName);
		                                                                                                        System.out.println("Password: " + password);
		                                                                                                        
		                                                                                                                input.close();
		 
	}

}
