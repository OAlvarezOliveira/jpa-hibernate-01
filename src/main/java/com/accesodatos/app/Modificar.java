package com.accesodatos.app;

import com.accesodatos.modelo.Alumno;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Modificar {
	
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("academiaPU");
		EntityManager em = emf.createEntityManager();
		long id = 99;
		
		try {
			
			
			em.getTransaction().begin();
			Alumno alumno = em.find(Alumno.class, id);
			
			if(alumno == null){
				System.out.println("No existe un alumno con ese ID");
			}else {
				alumno.setNombre("Sara López");
			}
			em.getTransaction().commit();

			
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
