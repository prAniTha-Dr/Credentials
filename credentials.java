package project;

import java.util.Random;
import java.util.Scanner;
public class SkitCredentials {
	    private String firstname;
	    private String lastname;
	    private String department;
	    private String password;

	    public void employeeDetails() {
	        Scanner sc = new Scanner(System.in);
	        
	        System.out.println("Enter the firstname: ");
	        firstname = sc.nextLine();
	        
	        System.out.println("Enter the lastname: ");
	        lastname = sc.nextLine();
	        
	        System.out.println("Enter your department:");
	        System.out.println("1. Technical");
	        System.out.println("2. Admin");
	        System.out.println("3. Human Resources");
	        System.out.println("4. Legal");
	        int choice = sc.nextInt();
	        sc.nextLine(); 

	        switch(choice) {
	            case 1: department = "technical"; break;
	            case 2: department = "admin"; break;
	            case 3: department = "hr"; break;
	            case 4: department = "legal"; break;
	            default: 
	                System.out.println("Invalid choice, assigning General.");
	                department = "general";
	        }
	    }
	    public char[] GeneratePassword() {
	    	String capitalLetters ="ABCDEFGHIJKLMNOPQRSTUVWXYZ";
	    	String smallLetters ="abcdefghijklmnopqrstuvwxyz";
	    	String numbers = "0123456789";
	    	String splchar = "!@#$%^&*()_+:><?";
	    	
	    	String values  = capitalLetters + smallLetters + numbers + splchar;
	    	
	    	Random rand = new Random();
	    	char[] password =new char[8];
	    	
	    	 for(int i = 0; i < 8; i++) {
	         password[i] = values.charAt(rand.nextInt(values.length()));
	         }
	         
	  
	         return password;
	     }    	
	        
	    

	    public String generateEmail() {
	        return firstname.toLowerCase() + lastname.toLowerCase() + "@" + department + ".skit.ac.in";
	    }
	    public static void main(String[] args) {
	        SkitCredentials emp = new SkitCredentials();
	        
	        emp.employeeDetails();
	        emp.GeneratePassword();
	        
	        System.out.println("Email -> " + emp.generateEmail());
	        System.out.println("Password -> " + emp.GeneratePassword());
	    }
	}
	

