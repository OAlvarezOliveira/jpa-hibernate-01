package com.accesodatos.app;

import java.util.List;

import com.accesodatos.modelo.Alumno;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Consultas {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("academiaPU");
		EntityManager em = emf.createEntityManager();

		try {

		Long cantidad = em.createQuery("SELECT COUNT(a) FROM Alumno a", Long.class).getSingleResult();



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
