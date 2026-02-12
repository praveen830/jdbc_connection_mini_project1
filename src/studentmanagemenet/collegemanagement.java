package studentmanagemenet;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class collegemanagement {
	private static final String driver="com.mysql.cj.jdbc.Driver";
	private static final String url="jdbc:mysql://localhost:3306/studentmanagement";
	private static final String username="root";
	private static final String password="Root";
	private static Connection conn;
	private static PreparedStatement pmst;
	public static void main(String[] args) {
		
		int n;
		
		
		
		
			Scanner src = new Scanner(System.in);
			college();

			n = Integer.parseInt(src.next());
		
		switch (n) {
		case 1: 
			student();
			
			break;
		
		
		case 2: 
			faculty();
			
			
			break;
		case 3:
			System.exit(0);
		
		default:
			System.out.println("invalid details");
		}
		
	
		
}

	private static void faculty() {
		// TODO Auto-generated method stub
		Scanner src = new Scanner(System.in);
		
		int f ;
		do {
			
			facultydata();
		f=Integer.parseInt(src.next());
		if(f>0) {
		switch (f) {
		case 1:
			faculty1();
			
			break;
		case 2:
			faculty2();
			
			break;
		case 3:
			faculty3();
			
			break;
		case 4:
			faculty4();
			
			break;
		case 5:
			faculty5();
			
			break;
		default:
			System.out.println("invalid");
		}
		
		}
		}while(f>0);
		
		
		
		
		
		
		
		
	}

	private static void faculty5() {
		// TODO Auto-generated method stub
		Scanner src=new Scanner(System.in);
		try {
			Class.forName(driver);
			conn=DriverManager.getConnection(url, username, password);
			String sql="select * from facultytable ";
			pmst=conn.prepareStatement(sql);
			ResultSet r=pmst.executeQuery();
			
			while(r.next()) {
				System.out.println("id:"+r.getInt("id"));
				System.out.println("name:"+r.getString("name"));
				System.out.println("facultyidnum:"+r.getString("facultyidnum"));
				System.out.println("email:"+r.getString("email"));
				System.out.println("persnoaldetails:"+r.getString("persnoaldetails"));
				System.out.println("salary:"+r.getInt("salary"));
			}
			conn.close();
			pmst.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
		
		
	}

	private static void faculty4() {
		// TODO Auto-generated method stub
		
		Scanner src=new Scanner(System.in);
		try {
			Class.forName(driver);
			conn=DriverManager.getConnection(url, username, password);
			String sql="select * from facultytable where name=?";
			pmst=conn.prepareStatement(sql);
			System.out.println("enter your new name");
			pmst.setString(1, src.next());
			ResultSet r=pmst.executeQuery();
			
			while(r.next()) {
				System.out.println("id:"+r.getInt("id"));
				System.out.println("name:"+r.getString("name"));
				System.out.println("facultyidnum:"+r.getString("facultyidnum"));
				System.out.println("email:"+r.getString("email"));
				System.out.println("persnoaldetails:"+r.getString("persnoaldetails"));
				System.out.println("salary:"+r.getInt("salary"));
			}
			conn.close();
			pmst.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

	private static void faculty3() {
		Scanner src=new Scanner(System.in);
		try {
			Class.forName(driver);
			conn=DriverManager.getConnection(url, username, password);
			String sql="update  facultytable set name=?,facultyidnum=? where name=?";
			pmst=conn.prepareStatement(sql);
			System.out.println("enter your new name");
			pmst.setString(1, src.next());
			System.out.println("enter your new facultyid");
			pmst.setString(2, src.next());
			System.out.println("enter old name");
			pmst.setString(3, src.next());
			int i=pmst.executeUpdate();
			if(i>0) {
				System.out.println("data is updated");
			}else {
				System.out.println("data is not updated");
			}
			conn.close();
			pmst.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}

	private static void faculty2() {
		// TODO Auto-generated method stub
		Scanner src=new Scanner(System.in);
		try {
			Class.forName(driver);
			conn=DriverManager.getConnection(url, username, password);
			String sql="delete from facultytable where name=?";
			pmst=conn.prepareStatement(sql);
			System.out.println("enter your name");
			pmst.setString(1, src.next());
			int i=pmst.executeUpdate();
			if(i==0) {
				System.out.println("data is deleted");
			}else {
				System.out.println("data is not deleted");
			}
			conn.close();
			pmst.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	 private static void faculty1() {
		// TODO Auto-generated method stub
		 Scanner src=new Scanner(System.in);
		 try {
			 Class.forName(driver);
			 conn=DriverManager.getConnection(url, username, password);
			 String sql="insert into facultytable (name,facultyidnum,email,persnoaldetails,salary) values(?,?,?,?,?)"; 
			 pmst=conn.prepareStatement(sql);
			 System.out.println("enter the name");
			 pmst.setString(1, src.next());
			 System.out.println("enter the facultyid");
			 pmst.setString(2,src.next());
			 System.out.println("enter the email");
			 pmst.setString(3, src.next());
			 System.out.println("enter the persnoaldetails");
			 pmst.setString(4, src.next());
			 System.out.println("enter the salary");
			 pmst.setString(5, src.next());
			 int i=pmst.executeUpdate();
			 if(i>0) {
				 System.out.println("data insert");
			 }else {
				 System.out.println("data is not insert");
			 }
			 conn.close();
			 pmst.close();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
	}

	

	private static void facultydata() {
		// TODO Auto-generated method stub
		System.out.println("faculty details");
		System.out.println("\t1.insert");
		System.out.println("\t2.delete");
		System.out.println("\t3.update");
		System.out.println("\t4.entire faculty details by pin number");
		System.out.println("\t5.faculty all details");
	}

	private static void student() {
		// TODO Auto-generated method stub
		
		
		
		int s ;
		do {
			Scanner src = new Scanner(System.in);
			studentdata();
		s=Integer.parseInt(src.next());
		
		if(s>0) {
		switch (s) {
		
		case 1:
			
			student1();
			break;
		case 2:
			student2();
			break;
		case 3:
			
			student3();
			break;
		case 4:
			
			student4();
			break;
		case 5:
			
			student5();
			break;
		case 6:
			
			student6();
			break;
		default:
			System.out.println("invalid");
		}
		
	}
		}while(s>0);
		
		
		
	}	
		
		
	
		
		
	

	private static void student6() {
		// TODO Auto-generated method stub
					
		Scanner src = new Scanner(System.in);
		try {
			Class.forName(driver);
			conn=DriverManager.getConnection(url, username, password);
			String sql="select * from studenttable ";
			pmst=conn.prepareStatement(sql);
			ResultSet rs=pmst.executeQuery();
			while(rs.next()) {
				System.out.println("id:"+rs.getInt("id"));
				System.out.println("pinnumber:"+rs.getString("pinnumber"));
				System.out.println("email:"+rs.getString("email"));
				System.out.println("username:"+rs.getString("username"));
				System.out.println("personaladdress:"+rs.getString("personaladdress"));
				System.out.println("branch:"+rs.getString("branch"));
				System.out.println("section:"+rs.getString("section"));
			}
		
		} catch (Exception e) {
			e.printStackTrace();
			
			
			
			
		}	
			
		
		
		
	}

	private static void student5() {
		// TODO Auto-generated method stub
		// TODO Auto-generated method stub
				Scanner src = new Scanner(System.in);
				try {
					Class.forName(driver);
					conn=DriverManager.getConnection(url, username, password);
					String sql="select * from studenttable where pinnumber=?";
					pmst=conn.prepareStatement(sql);
					System.out.println("enter the pinnmuber");
					pmst.setString(1, src.next());
					ResultSet rs=pmst.executeQuery();
					while(rs.next()) {
						System.out.println("id:"+rs.getInt("id"));
						System.out.println("pinnumber:"+rs.getString("pinnumber"));
						System.out.println("email:"+rs.getString("email"));
						System.out.println("username:"+rs.getString("username"));
						System.out.println("personaladdress:"+rs.getString("personaladdress"));
						System.out.println("branch:"+rs.getString("branch"));
						System.out.println("section:"+rs.getString("section"));
					}
				
				} catch (Exception e) {
					e.printStackTrace();
					
					
					
					
				}
		
	}

	private static void student4() {
		Scanner src = new Scanner(System.in);
		try {
			Class.forName(driver);
			conn=DriverManager.getConnection(url, username, password);
			String sql="update studenttable set pinnumber=?,email=?,username=? where pinnumber=?";
			pmst=conn.prepareStatement(sql);
			System.out.println("enter the  new pinnumber");
			pmst.setString(1, src.next());
			System.out.println("enter new email");
			pmst.setString(2, src.next());
			System.out.println("enter the new username");
			pmst.setString(3, src.next());
			System.out.println("enter the old pinnumber");
			pmst.setString(4, src.next());
			int i=pmst.executeUpdate();
			if(i>0) {
				System.out.println("updated");
			}
			else {
				System.out.println(" not updated");
			}
			conn.close();
			pmst.close();
		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}
		
	}

	private static void student3() {
		Scanner src = new Scanner(System.in);
		try {
			Class.forName(driver);
			conn=DriverManager.getConnection(url, username, password);
			String sql="delete from studenttable where pinnumber=?";
			pmst=conn.prepareStatement(sql);
			System.out.println("enter the pinnumber");
			pmst.setString(1, src.next());
			int i=pmst.executeUpdate();
			if(i==1) {
				System.out.println("database deleted");
			}
			else {
				System.out.println("database is not deleted");
			}
			conn.close();
			pmst.close();
		} catch (Exception e) {
			e.printStackTrace();
			// TODO: handle exception
		}
	
	}
// TODO Auto-generated method stub
		
	

	private static void student2() {
		// TODO Auto-generated method stub
		Scanner src = new Scanner(System.in);
		try {
			Class.forName(driver);
			conn=DriverManager.getConnection(url, username, password);
			String sql="select * from studenttable where pinnumber=? and username=?";
			pmst=conn.prepareStatement(sql);
			System.out.println("enter the pinnmuber");
			pmst.setString(1, src.next());
			System.out.println("enter the username");
			pmst.setString(2, src.next());
			ResultSet rs=pmst.executeQuery();
			while(rs.next()) {
				System.out.println("id:"+rs.getInt("id"));
				System.out.println("pinnumber:"+rs.getString("pinnumber"));
				System.out.println("email:"+rs.getString("email"));
				System.out.println("username:"+rs.getString("username"));
				System.out.println("personaladdress:"+rs.getString("personaladdress"));
				System.out.println("branch:"+rs.getString("branch"));
				System.out.println("section:"+rs.getString("section"));
			}
		
		} catch (Exception e) {
			e.printStackTrace();
			
		}
		
	}

	private static void student1() {
		Scanner src = new Scanner(System.in);
		try {
			Class.forName(driver);
			 conn=DriverManager.getConnection(url, username, password);
			 String sql="insert into studenttable(pinnumber,username,email,personaladdress,branch,section)values(?,?,?,?,?,?)";
			 pmst=conn.prepareStatement(sql);
			 System.out.println("enter the pinnumber");
			 pmst.setString(1, src.next());
			 System.out.println("enter the username");
			 pmst.setString(2, src.next());
			 System.out.println("enter the email");
			 pmst.setString(3, src.next());
			 System.out.println("enter the personaladdress");
			 pmst.setString(4, src.next());
			 System.out.println("enter the branch");
			 pmst.setString(5, src.next());
			 System.out.println("enter the section");
			 pmst.setString(6, src.next());
			int i =pmst.executeUpdate();
			if(i>0) {
				System.out.println("data insert");
			}
			else {
				System.out.println("data is not insert");
			}
			conn.close();
			pmst.close();
		} 
		catch (Exception e)
		  {
			e.printStackTrace();
			// TODO: handle exception
		}
		
	}

	private static void studentdata() {
		// TODO Auto-generated method stub
		System.out.println("student details");
		System.out.println("\t1.student registration");
		System.out.println("\t2.studentlogin");
		System.out.println("\t3.forgot the pinnumber");
		System.out.println("\t4.update the data");
		System.out.println("\t5.fetch the  data with  pin number");
		System.out.println("\t6.fetch the data");
		
	}

	private static void college() {
		// TODO Auto-generated method stub
		System.out.println("enter the your identity");
		System.out.println("\t1.student details");
		System.out.println("\t2.faculty details");
		System.out.println("\t3.exit");
		
		
	}
	
}

