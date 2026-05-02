package com.klef.fsad.exam;
import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.*;
public class ClientDemo{
public static void main(String[] args){
Configuration cfg=new Configuration();
cfg.configure("hibernate.cfg.xml");
cfg.addAnnotatedClass(Inventory.class);
SessionFactory sf=cfg.buildSessionFactory();
Session session=sf.openSession();
Scanner sc=new Scanner(System.in);
System.out.println("1. Insert Record");
System.out.println("2. Delete Record");
System.out.print("Enter Choice: ");
int choice=sc.nextInt();
Transaction tx=session.beginTransaction();
if(choice==1){
Inventory inv=new Inventory();
sc.nextLine();
System.out.print("Enter Name: ");
inv.setName(sc.nextLine());
System.out.print("Enter Description: ");
inv.setDescription(sc.nextLine());
inv.setDate(new Date());
System.out.print("Enter Status: ");
inv.setStatus(sc.nextLine());
System.out.print("Enter Price: ");
inv.setPrice(sc.nextDouble());
System.out.print("Enter Quantity: ");
inv.setQuantity(sc.nextInt());
session.save(inv);
System.out.println("Record Inserted Successfully");
}else if(choice==2){
System.out.print("Enter ID to Delete: ");
int id=sc.nextInt();
Inventory inv=session.get(Inventory.class,id);
if(inv!=null){session.delete(inv);System.out.println("Record Deleted Successfully");}
else{System.out.println("Record Not Found");}
}
tx.commit();
session.close();
sf.close();
}
}