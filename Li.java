import java.sql.*;
import java.util.Scanner;
//import java.util.*;
public class Li 
{
    public static void read()
    {
    String url="jdbc:mysql://localhost:3306/Balaji";
    String userName="root";
    String passWord="balaji";
    String query="select*from book";

    try
    {
    Class.forName("com.mysql.jdbc.Driver");
    Connection con=DriverManager.getConnection(url, userName, passWord);
    Statement st=con.createStatement();
    ResultSet rs=st.executeQuery(query);

    System.out.println("\nAvailable Books:-");
    while(rs.next())
    {
    System.err.println("S.No : "+rs.getInt(1)+"\nBook : "+
    rs.getString(2)+"\nAuthor : "+rs.getString(3)+
    "\nEdition : "+rs.getString(4)+"\n--------------------\n");
    }

    }
    catch(Exception e)
    {
        System.out.println(e);
    }
}
 public static void readSpecific()
    {
    String url="jdbc:mysql://localhost:3306/Balaji";
    String userName="root";
    String passWord="balaji";

    String name;

    Scanner sc=new Scanner(System.in);
    System.out.print("\nEnter the Book name to view Details : ");
    name=sc.nextLine();

    String query="select*from book where name=(?)";

    try
    {
    Class.forName("com.mysql.jdbc.Driver");
    Connection con=DriverManager.getConnection(url, userName, passWord);
    PreparedStatement pst=con.prepareStatement(query);
    pst.setString(1, name);
    ResultSet rs=pst.executeQuery();

    System.out.println("\nSelected Books:-");
    
    while(rs.next())
    {
    System.err.println("S.No : "+rs.getInt(1)+"\nBook : "+
    rs.getString(2)+"\nAuthor : "+rs.getString(3)+
    "\nEdition : "+rs.getString(4)+"\n--------------------\n");
    }

    }
    catch(Exception e)
    {
        System.out.println(e);
    }
    //sc.close();
}


    public static void insert()
    {
    String url="jdbc:mysql://localhost:3306/Balaji";
    String userName="root";
    String passWord="balaji";
    String query="insert into book(name,author,edition) values(?,?,?);";

    String name;
    String author;
    int edition;

    Scanner sc=new Scanner(System.in);
    System.out.print("\nEnter the Book Name : ");
    name=sc.nextLine();
    System.out.print("Enter the Author Name : ");
    author=sc.nextLine();
    System.out.print("Enter the Book Edition : ");
    edition=sc.nextInt();

    
    try
    {
    Class.forName("com.mysql.jdbc.Driver");
    Connection con=DriverManager.getConnection(url, userName, passWord);
    PreparedStatement pst=con.prepareStatement(query);
    pst.setString(1, name);
    pst.setString(2, author);
    pst.setInt(3, edition);

    int rows=pst.executeUpdate();
    System.out.println("No.OF Rows Affected : "+rows);
    con.close();

    }
    catch(Exception e)
    {
        System.out.println(e);
    }
    ///sc.close();
}


public static void update()
    {
    String url="jdbc:mysql://localhost:3306/Balaji";
    String userName="root";
    String passWord="balaji";
    String query="update book set name=?,author=?,edition=? where edition=?;";

    String name;
    String author;
    int edition;
    int edition1;

    Scanner sc=new Scanner(System.in);
    System.out.print("\nEnter the Book Name to Update : ");
    name=sc.nextLine();
    System.out.print("Enter the Author Name to Update : ");
    author=sc.nextLine();
    System.out.print("Enter the Book Edition to Update : ");
    edition=sc.nextInt();
    System.out.print("Enter the Book Edition to select old book : ");
    edition1=sc.nextInt();

    
    try
    {
    Class.forName("com.mysql.jdbc.Driver");
    Connection con=DriverManager.getConnection(url, userName, passWord);
    PreparedStatement pst=con.prepareStatement(query);
    pst.setString(1, name);
    pst.setString(2, author);
    pst.setInt(3, edition);
    pst.setInt(4, edition1);

    int rows=pst.executeUpdate();

    System.out.println("No.OF Rows Affected : "+rows);
    con.close();

    }
    catch(Exception e)
    {
        System.out.println(e);
    }
    //sc.close();
}



public static void delete()
    {
    String url="jdbc:mysql://localhost:3306/Balaji";
    String userName="root";
    String passWord="balaji";
    String query="delete from book where name=? and edition=?;";

    String name;
    int edition;

    Scanner sc=new Scanner(System.in);
    System.out.print("\nEnter the Book Name to delete : ");
    name=sc.nextLine();
    System.out.print("Enter the Book Edition to delete : ");
    edition=sc.nextInt();

    
    try
    {
    Class.forName("com.mysql.jdbc.Driver");
    Connection con=DriverManager.getConnection(url, userName, passWord);
    PreparedStatement pst=con.prepareStatement(query);
    pst.setString(1, name);
    pst.setInt(2, edition);


    int rows=pst.executeUpdate();

    System.out.println("No.OF Rows Affected : "+rows);
    con.close();

    }
    catch(Exception e)
    {
        System.out.println(e);
    }
    //sc.close();
}
public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        int user=0;
while(user!=6)
    {
        System.out.println("\t\t\tWELCOME TO LIBRARY\nChoose The option\n1 = View Available Books\n2 = View Specific Book Details\n3 = Insert the New Book\n4 = Update already exists Book details\n5 = Delete the Old Book\n6 = To EXIT FROM THE LIBRARY");
        System.out.print("Enter your Choose : ");
        user=sc.nextInt();
        switch (user)
        {
            case 1:
        read();
        break;
            case 2:
        readSpecific();
        break;
            case 3:
        insert();
        break;
            case 4:
        update();
        break;
            case 5:
        delete();
        break;
        case 6:
        System.out.println("Thanks......");
        break;
        default:
        System.out.println("ERROR!!!.....Enter The Correct Choose.....!!!");
        }
    }
    sc.close();
}
}