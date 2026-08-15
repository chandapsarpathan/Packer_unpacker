/////////////////////////////////
///
///    unpacking code
/// 
/////////////////////////////////


import java.util.*;
import java.io.*;

class program733
{
    public static void main(String A[]) throws Exception
    {
        String PackFileName = null;
        Scanner sobj = new Scanner(System.in);
        File fpackobj = null;
        FileInputStream fiobj = null;
        FileOutputStream foobj = null;
        byte Header[] = new byte[100];
        String strheader = null;
        String Tokens[] = null;
        File newfile = null;
        byte Buffer[] = null;
        int iRet = 0;

        System.out.println("Enter the name of packed file:");
        PackFileName = sobj.nextLine();

        fpackobj = new File(PackFileName);

        if(fpackobj.exists())
        {
            fiobj = new FileInputStream(fpackobj);

            // Read header
            while((iRet=fiobj.read(Header,0,100)) != -1)
            {

                strheader = new String(Header);

                System.out.println("Header is : "+strheader);

                strheader = strheader.trim();
                strheader = strheader.replaceAll("\\s+", " ");

                Tokens = strheader.split(" ");

                System.out.println("File name:"+Tokens[0]);
                System.out.println(" File Size :"+Tokens[1]);

                newfile = new File(Tokens[0]);
                newfile.createNewFile();

                foobj = new FileOutputStream(newfile);

                Buffer = new byte[Integer.parseInt(Tokens[1])];

                // Read data
                fiobj.read(Buffer,0,Integer.parseInt(Tokens[1]));

                // write the data
                foobj.write(Buffer,0,Integer.parseInt(Tokens[1]));

                foobj.close();

            }
            fiobj.close();
            sobj.close();
        }
        else
        {
            System.out.println("There is no such pack file");
        }


    }
}