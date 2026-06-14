package models;
public class Product {
    private String name, brand, description, imagePath;
    private double price;
    public Product(String name, double price, String brand, String description, String imagePath) 
    {
        this.name = name; 
        this.price = price; 
        this.brand = brand;
        this.description = description; 
        this.imagePath = imagePath;
    }
    public String getName() 
        { 
            return name; 
        }
    public double getPrice() 
        { 
            return price; 
        }
    public String getBrand() 
        { 
            return brand; 
        }
    public String getDescription() 
        {
            return description; 
        }
    public String getImagePath() 
        { 
            return imagePath; 
        }
}