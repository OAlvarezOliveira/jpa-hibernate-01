package com.accesodatos.app;

import com.accesodatos.modelo.Alumno;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class Eliminar {

	public static void main(String[] args) {
		long idEliminar = 5L;
		boolean confirmarBorrado = true;

		if (!confirmarBorrado) {
		    System.out.println("Borrado desactivado");
		    return;
		}
		
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("academiaPU");
		EntityManager em = emf.createEntityManager();


		try {

			em.getTransaction().begin();
			Alumno alumnoEliminar = em.find(Alumno.class, idEliminar);

			if (alumnoEliminar == null) {
				System.out.println("No existe un alumno con ese ID");

			} else {

				em.remove(alumnoEliminar);


			}
			em.getTransaction().commit();
			if (alumnoEliminar != null) {
				System.out.printf("Se ha eliminado el alumno con id: %d%n",idEliminar);

			} 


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
