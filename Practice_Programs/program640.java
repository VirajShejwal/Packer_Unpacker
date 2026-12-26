import java.io.*;
import java.util.*;


class program640
{
    public static void main (String A[]) throws Exception
    {
        FileWriter fobj = new FileWriter("Python.txt");

        fobj.write("Jay Ganesh"); //Issue
        fobj.close();       //Issue Resolved
    }
}