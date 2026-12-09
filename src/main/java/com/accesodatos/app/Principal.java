package com.accesodatos.app;

import com.accesodatos.modelo.Alumno;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Principal {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("academiaPU");
		EntityManager em = emf.createEntityManager();
		try {
			em.getTransaction().begin();

			Alumno alumno1 = new Alumno("Laura");
			Alumno alumno2 = new Alumno("Miguel");
			Alumno alumno3 = new Alumno("Sara");
			
			em.persist(alumno1);
			em.persist(alumno2);
			em.persist(alumno3);
			
			em.getTransaction().commit();
			
			System.out.println("Alumno guardado correctamente.");
			System.out.println("ID generados: " + alumno1.getId());
			System.out.println("ID generados: " + alumno2.getId());
			System.out.println("ID generados: " + alumno3.getId());

		} catch (Exception e) {
			if (em.getTransaction().isActive()) {
				em.getTransaction().rollback();
			}
			e.printStackTrace();
		} finally {
			em.close();
			emf.close();
		}
	}
}
