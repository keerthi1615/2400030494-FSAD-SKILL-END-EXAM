package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.*;

public class ClientDemo {

 public static void main(String[] args) {

  SessionFactory sf =
    new Configuration().configure().buildSessionFactory();

  Session s = sf.openSession();

  // Insert
  Transaction t = s.beginTransaction();
  s.save(new Transport("Bus","2026","Active"));
  s.save(new Transport("Train","2026","Delayed"));
  t.commit();

  // HQL
  Query q = s.createQuery(
    "FROM Transport t WHERE t.status=:status"
  );
  q.setParameter("status","Active");

  List list = q.list();
  list.forEach(System.out::println);

  s.close();
  sf.close();
 }
}