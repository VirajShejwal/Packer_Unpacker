import java.io.*;
import java.util.*;

class program678
{
    public static void main(String A[]) throws Exception
    {
        File SrcFile = null, DestFile = null;
        FileInputStream fiobj = null;
        FileOutputStream foobj = null;
        
        Scanner scanner = null;
        String SrcFileName = null , DestFileName = null;

        scanner = new Scanner(System.in);

        System.out.println("Enter the name of source file :");
        SrcFileName = scanner.nextLine();

        System.out.println("Enter the name of destination file :");
        DestFileName = scanner.nextLine();
        
        SrcFile = new File(SrcFileName);
        DestFile = new File(DestFileName);

        if(!SrcFile.exists())
        {
            System.out.println("Unable to proceed as sourcce file is missing");
        }
        DestFile.createNewFile();    
    }
}