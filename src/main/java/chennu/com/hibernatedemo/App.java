package chennu.com.hibernatedemo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        //Employee e=new Employee();
        //e.setId(460);
        //e.setName("Shruthi");
        //e.setDept("CSE");.
    	
        Configuration con=new Configuration().configure().addAnnotatedClass(Employee.class);
        SessionFactory sf=con.buildSessionFactory();
        Session session=sf.openSession();
        Employee e=session.find(Employee.class,460);
        System.out.println(e);
        session.close();
    }
}
