//Dawson Prewett

import java.io.*;
import java.util.Scanner;

public class FruitTreeTester {
	LinkedBST<Fruit> bst = new LinkedBST<Fruit>();
	public static Scanner keyboard = new Scanner(System.in);
	public static void main(String[] args) 
	{
		System.out.println("Welcome to the fruit tree!");
		System.out.println("Enter the filename: ");
        String filename = keyboard.nextLine();
        System.out.println("Populating the tree file");
        LinkedBST<Fruit> bst = new LinkedBST<Fruit>();
		
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) { //Reads and parses the file.
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("\t"); 
                if (parts.length == 2) {
                    try {
                        String type = parts[0].trim();
                        double weight = Double.parseDouble(parts[1].trim());
                        Fruit fruit = new Fruit(type, weight);
                        bst.add(fruit);
                    } 
                    catch (Exception e) 
                    {
                        return;
                    }
                } 
                else 
                {
                    System.out.println("Invalid line format: " + line);
                }
            }
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }
		
        
        
        System.out.println();
        System.out.println("Printing the PreOrder traversal"); //Prints out binary search tree in PreOrder Traversal
        bst.PrintPreorder();
        
        System.out.println();
        System.out.println("Printing the InOrder Traversal");
        bst.PrintInOrder();
        
        System.out.println();
        System.out.println("Printing the Post-Order Traversal");
        bst.PrintPostOrder();
        
        Fruit toRemove = new Fruit("Apple", 0.4859853412170728); //Removes specific apple following the parameters.
        System.out.println("\nRemoving: " + toRemove);
        bst.remove(toRemove);
        
        System.out.println("\nIn-Order Traversal After Deletion:");
        bst.PrintInOrder();
    
			
	    
		
	}

	    
	    
	    
	    
	    
	    
	    
	    
	    
}

