import java.io.*;
import java.util.*;

class program682
{
    public static void main(String A[]) throws Exception
    {
       String FolderName = "Demo";

       File fobj = new File(FolderName);

       if(fobj.exists() && fobj.isDirectory())
       {
            System.out.println("Folder is present");

            File fArr[] = fobj.listFiles();

            System.out.println("number of files in the folder are :"+fArr.length);

       }
       else
       {
            System.out.println("There is no such folder");
       }
       
    }
}