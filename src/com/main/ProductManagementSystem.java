package com.main;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;

import com.pojo.Product;

public class ProductManagementSystem {
	
	private static List<Product> product = new ArrayList<Product>();
	
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean running = true;
        
        System.out.println("!!.......Product Management System...!!");  
        
        while (running) {
        	 displaymenu();
            int choice = scanner.nextInt();
            scanner.nextLine(); //  newline
            switch (choice) {
                case 1:
                    addProduct(scanner);
                    break;
                case 2:
                    removeProduct(scanner);
                    break;
                case 3:
                    displayProducts();
                    break;
                case 4:
                    searchProduct(scanner);
                    break;
                case 5:
                    sortProductsById();
                    break;
                case 6:
                    sortProductsByName();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }


	private static void displaymenu()
	{
		
		System.out.println("Enter your choice....");
		System.out.println("1. Add Product" );
		System.out.println("2. Remove Product");
		System.out.println("3. Display Product");
		System.out.println("4. Search Product");
		System.out.println("5. Sort Product By Id");
		System.out.println("6. Sort Product By Name");
		System.out.println("7. Exit");
		
		
	}
	
	private static void addProduct(Scanner scanner)
	{
		
		System.out.println("Enter Product Id");
		int id = scanner.nextInt();
		
		System.out.println("Enter Product Name");
		String name= scanner.next();
		
		product.add(new Product(id, name));
		
		System.out.println("Product Added Successfully");
	}
	
	private static void removeProduct(Scanner scanner)
	{
		
		System.out.println("Enter product Id to remove the product");
		int id = scanner.nextInt();
		
		Iterator itr = product.iterator();
		
		boolean found = false;
		
		while(itr.hasNext())
		{
			Product p= (Product) itr.next();
			
			if(p.getId()==id)
			{
				
				itr.remove();
				found =true;
				System.out.println("Product remove sucessfully");
				break;
			}
			
		}
		
		
		if(!found)
		{
			System.out.println("Product not found");
		}
		
		
	}
	
	private static void displayProducts()
	{
		if(product.isEmpty())
		{
			System.out.println("No Product");
		}
		else
		{
			for(Product p:product)
			{
				System.out.println(p);
			}
		}
	}
	
	private static void searchProduct(Scanner scanner)
	{
		System.out.println("ENter product name to search:");
		String name=scanner.next();
		
		Iterator itr = product.iterator();
		
		boolean found = false;
		
		while(itr.hasNext())
		{
			Product p= (Product) itr.next();
			
			if(p.getName().equals(name))
			{
				found = true;
				System.out.println(p);
				break;
			}
			
		}
		if(!found)
		{
			System.out.println("Product not found");
		}
		
	}
	
	private static void sortProductsById()
	{
		product.sort(Comparator.comparingInt(Product::getId));
		System.out.println("Products sort by Id");
		
		
	}
	
	private static void sortProductsByName()
	{
		
		product.sort(Comparator.comparing(Product::getName));
		System.out.println("Products sort by name");
		
	}
	
	
}
