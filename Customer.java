import java.util.*;
class Product{
    String custName;
    int CustId;
    String product1Id;
    String product1Name;
    double product1gst_Per, product1gst_Amt;
    double product1Discount_Per, product1Discount_Amt;
    double product1Quantity;
    double product1UnitPrice;
    double product1Total;
    String product2Id;
    String product2Name;
    double product2gst_Per, product2gst_Amt;
    double product2Discount_Per, product2Discount_Amt;
    double product2Quantity;
    double product2UnitPrice;
    double product2Total;
    double finalBillAmount, amt1, amt2;
    void input(){
        
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter customer ID");
        CustId=sc.nextInt();
    

        System.out.println("Enter Customer Name ");
        custName=sc.next();
       
        
        System.out.println("Enter Product1 Details ");
        System.out.println("__________**************___________ ");
        
        // PRODUCT 1 ENTRIES
        System.out.println("Product1 Name :");
        product1Name=sc.next();
        System.out.println("Enter Product1 quantity here :");
        product1Quantity=sc.nextDouble();
        System.out.println("Enter Product1 unit price here :");
        product1UnitPrice=sc.nextDouble();
        System.out.println("Enter product1 GST% ");
        product1gst_Per=sc.nextInt();
        System.out.println("Enter product1 Discount % ");
        product1Discount_Per=sc.nextInt();
        System.out.println("Enter Product2 Details ");
        System.out.println("__________**************___________ ");
        
        // PRODUCT 2 ENTRIES
        System.out.println("Product2 Name :");
        product2Name=sc.next();
        System.out.println("Enter Product2 quantity here :");
        product2Quantity=sc.nextDouble();
        System.out.println("Enter Product2 unit price here :");
        product2UnitPrice=sc.nextDouble();
        System.out.println("Enter product2 GST% ");
        product2gst_Per=sc.nextInt();
        System.out.println("Enter product2 Discount % ");
        product2Discount_Per=sc.nextInt();
    }  
        
    
        void calculation(){
            
           amt1= product1Quantity*product1UnitPrice;
           product1Discount_Amt= (amt1*product1Discount_Per)/100;
           product1gst_Amt=(amt1-product1Discount_Amt)*product1gst_Per/100; 
           product1Total= (amt1-product1Discount_Amt)+product1gst_Amt;
           amt2= product2Quantity*product2UnitPrice;
           product2Discount_Amt= (amt1*product2Discount_Per)/100;
           product2gst_Amt=(amt2-product2Discount_Amt)*product2gst_Per/100; 
           product2Total= (amt2-product2Discount_Amt)+product2gst_Amt;
           
            
            
        }
       
    
       void output(){
           System.out.println("Customer name is "+custName);
           System.out.println("ID is "+CustId);
           System.out.println("######## PRODUCT 1 DETAILS ##########");
           System.out.println("Product 1 name is "+product1Name);
           System.out.println("product 1 Price is "+product1UnitPrice);
           System.out.println("product 1 GST% is "+product1gst_Per);
           System.out.println("product 1  GST Amt is "+product1gst_Amt);
           System.out.println("product 1 Discunt% is "+product1Discount_Per);
           System.out.println("The product 1 Total:"+product1Total);
         System.out.println("######## PRODUCT 2 DETAILS ##########");
           System.out.println("Product 2 name is "+product2Name);
           System.out.println("product 2 Price is "+product2UnitPrice);
           System.out.println("product 2 GST% is "+product2gst_Per);
           System.out.println("product 2  GST Amt is "+product2gst_Amt);
           System.out.println("product 2 Discunt% is "+product2Discount_Per);
           System.out.println("product 2 Discount Amt is "+product2gst_Amt);
             System.out.println("The product 2 Total:"+product2Total); 
           System.out.println("\n Total Net pay is "+(product1Total+product2Total));
       }
        
        
        
    }
    

class Customer {
    public static void main(String args[])
    
    {
        Product product =new Product();
        product.input();
        product.calculation();
        product.output();
    }
    
}