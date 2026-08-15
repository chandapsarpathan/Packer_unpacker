////////////////////////////////////////
//
//     File Packing And Unpacking GUI
//
////////////////////////////////////////

import java.io.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class PackingAndUnpacking extends JFrame implements ActionListener
{
    JLabel l1, l2, l3, l4, l5;

    JTextField t1, t2, t3, t4;

    JButton b1, b2, b3;
    JButton bpack, bunpack;

    JTextArea ta;

    PackingAndUnpacking()
    {
        setTitle("File Packing And Unpacking");

        setSize(700,600);

        setLayout(null);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);


        // Folder Name

        l1 = new JLabel("Folder Name :");
        l1.setBounds(50,50,120,30);
        add(l1);

        t1 = new JTextField();
        t1.setBounds(180,50,350,30);
        add(t1);

        b1 = new JButton("Browse");
        b1.setBounds(540,50,100,30);
        b1.addActionListener(this);
        add(b1);


        // Pack File Name

        l2 = new JLabel("Pack File :");
        l2.setBounds(50,100,120,30);
        add(l2);

        t2 = new JTextField();
        t2.setBounds(180,100,350,30);
        add(t2);


        // Pack Button

        bpack = new JButton("PACK");
        bpack.setBounds(280,150,120,40);
        bpack.addActionListener(this);
        add(bpack);


        // Packed File

        l3 = new JLabel("Packed File :");
        l3.setBounds(50,230,120,30);
        add(l3);

        t3 = new JTextField();
        t3.setBounds(180,230,350,30);
        add(t3);

        b2 = new JButton("Browse");
        b2.setBounds(540,230,100,30);
        b2.addActionListener(this);
        add(b2);


        // Output Folder

        l4 = new JLabel("Output Folder :");
        l4.setBounds(50,280,120,30);
        add(l4);

        t4 = new JTextField();
        t4.setBounds(180,280,350,30);
        add(t4);

        b3 = new JButton("Browse");
        b3.setBounds(540,280,100,30);
        b3.addActionListener(this);
        add(b3);


        // Unpack Button

        bunpack = new JButton("UNPACK");
        bunpack.setBounds(280,330,120,40);
        bunpack.addActionListener(this);
        add(bunpack);


        // Status

        l5 = new JLabel("Status :");
        l5.setBounds(50,400,100,30);
        add(l5);

        ta = new JTextArea();
        ta.setEditable(false);

        JScrollPane sp = new JScrollPane(ta);
        sp.setBounds(150,400,490,100);
        add(sp);


        setLocationRelativeTo(null);

        setVisible(true);
    }


    ////////////////////////////////////////
    //
    // Action Performed
    //
    ////////////////////////////////////////

    public void actionPerformed(ActionEvent ae)
    {
        try
        {
            // Browse Folder

            if(ae.getSource() == b1)
            {
                JFileChooser sobj = new JFileChooser();

                sobj.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

                int iRet = sobj.showOpenDialog(this);

                if(iRet == JFileChooser.APPROVE_OPTION)
                {
                    t1.setText(sobj.getSelectedFile().getAbsolutePath());
                }
            }


            // PACK

            if(ae.getSource() == bpack)
            {
                String FolderName = t1.getText();
                String PackFileName = t2.getText();

                if(FolderName.length() == 0)
                {
                    JOptionPane.showMessageDialog(this,"Please select folder");

                    return;
                }

                if(PackFileName.length() == 0)
                {
                    JOptionPane.showMessageDialog(this,"Please enter pack file name");

                    return;
                }

                Pack(FolderName,PackFileName);
            }


            // Browse Packed File

            if(ae.getSource() == b2)
            {
                JFileChooser sobj = new JFileChooser();

                int iRet = sobj.showOpenDialog(this);

                if(iRet == JFileChooser.APPROVE_OPTION)
                {
                    t3.setText(sobj.getSelectedFile().getAbsolutePath());
                }
            }


            // Browse Output Folder

            if(ae.getSource() == b3)
            {
                JFileChooser sobj = new JFileChooser();

                sobj.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

                int iRet = sobj.showOpenDialog(this);

                if(iRet == JFileChooser.APPROVE_OPTION)
                {
                    t4.setText(
                        sobj.getSelectedFile().getAbsolutePath()
                    );
                }
            }


            // UNPACK

            if(ae.getSource() == bunpack)
            {
                String PackFileName = t3.getText();
                String OutputFolder = t4.getText();

                if(PackFileName.length() == 0)
                {
                    JOptionPane.showMessageDialog(this,"Please select packed file");

                    return;
                }

                if(OutputFolder.length() == 0)
                {
                    JOptionPane.showMessageDialog(this,"Please select output folder");

                    return;
                }

                Unpack(PackFileName,OutputFolder);
            }
        }
        catch(Exception e)
        {
            JOptionPane.showMessageDialog(this,"Error : " + e.getMessage());
        }
    }


    ////////////////////////////////////////
    //
    // Packing Function
    //
    ////////////////////////////////////////

    public void Pack(String FolderName,String PackFileName) throws Exception
    {
        int iRet = 0;
        int Size = 0;
        int i = 0;
        int j = 0;

        FileOutputStream foobj = null;
        FileInputStream fiobj = null;

        byte Buffer[] = new byte[1024];
        byte bHeader[] = null;

        String header = "";


        File fobjfolder = new File(FolderName);


        if((fobjfolder.exists()) && (fobjfolder.isDirectory()))
        {
            ta.setText("");

            File fobjpack = new File(PackFileName);

            fobjpack.createNewFile();

            foobj = new FileOutputStream(fobjpack);


            File fArr[] = fobjfolder.listFiles();


            ta.append("Number of files : "+ fArr.length+ "\n\n");

            for(i = 0; i < fArr.length; i++)
            {
                // Check only files

                if(fArr[i].isFile())
                {
                    fiobj = new FileInputStream(fArr[i]);


                    header = "";


                    // File Name

                    header = header + fArr[i].getName();

                    header = header + " ";


                    // File Size

                    header = header + fArr[i].length();


                    // Make Header 100 bytes

                    Size = 100 - header.length();


                    for(j = 1; j <= Size; j++)
                    {
                        header = header + " ";
                    }


                    bHeader = header.getBytes();


                    // Write Header

                    foobj.write(bHeader);


                    // Write File Data

                    while((iRet = fiobj.read(Buffer)) != -1)
                    {
                        foobj.write(Buffer,0,iRet);
                    }

                    fiobj.close();


                    ta.append("Packed : "+ fArr[i].getName()+ "\n");

                    header = "";
                }
            }


            foobj.close();


            ta.append("\nPacking completed successfully.");


            JOptionPane.showMessageDialog(this,"Packing completed successfully");
        }
        else
        {
            JOptionPane.showMessageDialog(this,"There is no such folder");
        }
    }


    ////////////////////////////////////////
    //
    // Unpacking Function
    //
    ////////////////////////////////////////

    public void Unpack(String PackFileName,String OutputFolder) throws Exception
    {
        String strheader = null;
        String Tokens[] = null;

        File fpackobj = null;
        FileInputStream fiobj = null;
        FileOutputStream foobj = null;

        File newfile = null;

        byte Header[] = new byte[100];

        byte Buffer[] = null;

        int iRet = 0;

        fpackobj = new File(PackFileName);

        if(fpackobj.exists())
        {
            File fobjfolder = new File(OutputFolder);

            if(!fobjfolder.exists())
            {
                fobjfolder.mkdirs();
            }

            fiobj = new FileInputStream(fpackobj);


            ta.setText("Starting Unpacking...\n\n");

            // Read Header

            while((iRet = fiobj.read(Header,0,100)) == 100)
            {
                strheader = new String(Header);

                // Remove extra spaces

                strheader = strheader.trim();

                strheader = strheader.replaceAll("\\s+"," ");

                // Separate filename and size

                Tokens = strheader.split(" ");

                String FileName = Tokens[0];

                int FileSize = Integer.parseInt(Tokens[1]);

                ta.append("File Name : "+ FileName+ "\n");

                ta.append("File Size : "+ FileSize+ "\n\n");

                // Create file in output folder

                newfile = new File(fobjfolder,FileName);

                newfile.createNewFile();

                foobj = new FileOutputStream(newfile);

                // Buffer

                Buffer = new byte[1024];

                int TotalBytes = 0;

                // Read file data

                while(TotalBytes < FileSize)
                {
                    int Remaining = FileSize - TotalBytes;

                    int ToRead = Math.min( Buffer.length,Remaining );

                    iRet = fiobj.read(Buffer,0,ToRead);

                    if(iRet == -1)
                    {
                        break;
                    }

                    foobj.write( Buffer, 0, iRet );

                    TotalBytes = TotalBytes + iRet;
                }
                foobj.close();


                ta.append("Extracted : "+ FileName+ "\n");
            }


            fiobj.close();


            ta.append("\nUnpacking completed successfully.");


            JOptionPane.showMessageDialog(this,"Unpacking completed successfully");
        }
        else
        {
            JOptionPane.showMessageDialog(this,"There is no such packed file");
        }
    }


    ////////////////////////////////////////
    //
    // Main Function
    //
    ////////////////////////////////////////

    public static void main(String A[])
    {
        new PackingAndUnpacking();
    }
}
