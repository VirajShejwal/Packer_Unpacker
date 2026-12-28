import java.io.*;
import java.util.*;


class program661
{
    public static void main(String A[])
    {
        String str = "  abc   de  fgh   ";
        System.out.println(str);    //_ _abc_ _ _de_ _fgh_ _ _   
        
        str = str.trim();
        System.out.println(str);    //abc_ _ _de_ _fgh
        
        str = str.replaceAll("  ", " ");    //abc_ _de_fgh
        System.out.println(str);

    }
}