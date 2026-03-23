    import java.io.FileOutputStream;  
    public class FileOutputStreamExample1
    {  
        public static void main(String args[])
        {    
               try
               {    
                 FileOutputStream fout=new FileOutputStream("C:\\Users\\mahit\\OneDrive\\Desktop\\Java Programming\\FileHandling\\testout.txt");    
                 fout.write(65);    
                 fout.close();    
                 System.out.println("Writing Completed");    
                }
                catch(Exception e)
                {
                    System.out.println(e);
                }    
          }    
    }