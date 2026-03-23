 import java.util.*;
 import java.io.FileOutputStream;
class EmployeeFileManagement
{
    public static void main(String args[])
    {
      
      try
      {
       int emp_Id;
       String emp_Name;
       float basic, hra, ta, da, pf ,esi, gross, net;
       
        Scanner sc= new Scanner(System.in);
       
        System.out.print("Enter employee's ID:");
        emp_Id=sc.nextInt();
        System.out.print("Enter employee's Name:");
        emp_Name=sc.next();
        System.out.print("Enter employee's Basic Salary:");
        basic=sc.nextFloat();
     

         hra=basic*40/100;
         ta=basic*30/100;
         da=basic*40/100;
         pf=basic*12.5f/100;
         esi=basic*2/100;
         gross=basic+hra+ta+da;
         net=gross-pf-esi;
       
   
      FileOutputStream fout=new FileOutputStream("C:\\Users\\mahit\\OneDrive\\Desktop\\Java Programming\\FileHandling\\EmployeesDetails.txt");   
    

         String line;
         line="The Employee ID:"+emp_Id+"\n";
         byte data1[]= line.getBytes();
         fout.write(data1);

         line="The Employee Name:"+emp_Name+"\n";
         byte data2[]= line.getBytes();
         fout.write(data2);

         line="The Employee Basic: "+basic+"\n";
         byte data3[]= line.getBytes();
         fout.write(data3);

         line="The Employee HRA:"+hra+"\n";
          byte data4[]= line.getBytes();
         fout.write(data4);

  
         line="The Employee TA:"+ta+"\n";
         byte data5[]= line.getBytes();
         fout.write(data5);

         line="The Employee  DA: "+da+"\n";
         byte data6[]= line.getBytes();
         fout.write(data6);


          line="The Employee  PF: "+pf+"\n";
         byte data7[]= line.getBytes();
         fout.write(data7);

         line="The Employee  ESI : "+esi+"\n";
         byte data8[]= line.getBytes();
         fout.write(data8);

         line="The Employee Gross Salary : "+gross+"\n";
         byte data9[]= line.getBytes();
         fout.write(data9);

         line="The Employee Net Salary :"+net+"\n";
         byte data10[]= line.getBytes();
         fout.write(data10);
  
       }
       catch(Exception e)
       {
          System.out.println("Exception:"+e);
       }

         System.out.println("Writing Completed !!!!");

       }
}
