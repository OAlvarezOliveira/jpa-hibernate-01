package com.accesodatos.app;

import com.accesodatos.modelo.Alumno;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Eliminar {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("academiaPU");
		EntityManager em = emf.createEntityManager();
		long id = 2;

		try {

			em.getTransaction().begin();
			Alumno alumnoEliminar = em.find(Alumno.class, id);

			if (alumnoEliminar == null) {
				System.out.println("No existe un alumno con ese ID");

			} else {

				em.remove(alumnoEliminar);
				System.out.printf("Se ha eliminado el alumno con id: %d%n",id);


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
