import java.util.*;						
class EmployeesDetails						
{						
	public static void main(String args[])					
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
         System.out.println("_______________________________output_______________________");						
         System.out.println("The Employee's   ID             :              "+emp_Id);						
         System.out.println("The Employee's   Name             :              "+emp_Name);						
         System.out.println("The Employee's   BAsic            :              "+basic);						
         System.out.println("The Employee's   HRA             :              "+hra);						
         System.out.println("The Employee's   TA             :              "+ta);						
         System.out.println("The Employee's   DA             :              "+da);						
         System.out.println("The Employee's   PF             :              "+pf);						
         System.out.println("The Employee's   ESI             :              "+esi);						
        System.out.println("The Employee's   Gross             :              "+gross);						
         System.out.println("The Employee's   NET             :              "+net);						
	}					
						
}						
