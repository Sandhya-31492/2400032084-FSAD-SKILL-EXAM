package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.Scanner;

public class ClientDemo {

public static void main(String[] args) {

Configuration cfg = new Configuration();
cfg.configure("hibernate.cfg.xml");

SessionFactory sf = cfg.buildSessionFactory();
Session session = sf.openSession();

Scanner sc = new Scanner(System.in);

System.out.println("1.Insert Department");
System.out.println("2.Delete Department");
int choice = sc.nextInt();

Transaction tx = session.beginTransaction();

if(choice==1)
{
Department d = new Department();

System.out.println("Enter Name:");
d.setName(sc.next());

System.out.println("Enter Description:");
d.setDescription(sc.next());

d.setDate(new Date());

System.out.println("Enter Status:");
d.setStatus(sc.next());

session.save(d);

System.out.println("Department Inserted Successfully");
}

else if(choice==2)
{
System.out.println("Enter Department ID to delete:");
int id=sc.nextInt();

Department d = session.get(Department.class,id);

if(d!=null)
{
session.delete(d);
System.out.println("Department Deleted Successfully");
}
else
{
System.out.println("Department Not Found");
}
}

tx.commit();

session.close();
sf.close();
}
}