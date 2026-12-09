package com.accesodatos.app;

import java.util.List;

import com.accesodatos.modelo.Alumno;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * S2. Búsqueda y listado de alumnos con JPA e Hibernate.
 *
 * Solo lectura: no hace falta transacción (begin/commit), las transacciones
 * son para las operaciones que modifican datos.
 */
public class Consultas {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("academiaPU");
		EntityManager em = emf.createEntityManager();

		try {
			// 1. Buscar por clave primaria con find().
			// Hibernate genera: select ... from Alumno where id=?
			// Si no existe, find() NO lanza excepción: devuelve null.
			// Por eso hay que comprobarlo antes de usar el objeto (si no, NullPointerException).
			Long id = 99L;
			Alumno alumno = em.find(Alumno.class, id);
			if (alumno == null) {
				System.out.println("No existe alumno con el id introducido: " + id);
			} else {
				System.out.println(alumno.getNombre());
			}

			// 2. Listar todos con JPQL.
			// "Alumno" es la CLASE (entidad), no la tabla, y "a" es un objeto: SELECT a, no SELECT *.
			// getResultList() convierte cada fila en un Alumno (lo que en JDBC era el while (rs.next())).
			List<Alumno> listaAlumnos = em.createQuery("SELECT a FROM Alumno a", Alumno.class)
					.getResultList();
			for (Alumno a : listaAlumnos) {
				System.out.printf("%d - %s%n", a.getId(), a.getNombre());
			}

			// 3. Filtrar con parámetro con nombre (:nombre), la versión JPA del ? de PreparedStatement.
			// a.nombre es el ATRIBUTO de la clase, no la columna.
			// getResultList() y no getSingleResult(): el nombre no es único.
			// (getSingleResult() lanza NoResultException si no hay ninguno
			//  y NonUniqueResultException si hay más de uno).
			List<Alumno> alumnosMiguel = em
					.createQuery("SELECT a FROM Alumno a WHERE a.nombre = :nombre", Alumno.class)
					.setParameter("nombre", "Miguel")
					.getResultList();
			for (Alumno a : alumnosMiguel) {
				System.out.printf("%d - %s%n", a.getId(), a.getNombre());
			}

			// 4. Ordenar: ORDER BY ... DESC (de la Z a la A). Sin DESC el orden es ascendente.
			List<Alumno> ordenados = em
					.createQuery("SELECT a FROM Alumno a ORDER BY a.nombre DESC", Alumno.class)
					.getResultList();
			for (Alumno a : ordenados) {
				System.out.printf("%d - %s%n", a.getId(), a.getNombre());
			}

			// 5. Buscar por parte del texto con LIKE. El % va en el VALOR del parámetro, no en la consulta.
			// "%a%" = contiene una a; "%a" = termina en a; "a%" = empieza por a.
			List<Alumno> contienenA = em
					.createQuery("SELECT a FROM Alumno a WHERE a.nombre LIKE :texto", Alumno.class)
					.setParameter("texto", "%a%")
					.getResultList();
			for (Alumno a : contienenA) {
				System.out.printf("%d - %s%n", a.getId(), a.getNombre());
			}

			// 6. Contar: la consulta devuelve un Long, no un Alumno.
			// getSingleResult() porque un recuento siempre devuelve exactamente un valor.
			// Ojo: el alias (a) tiene que estar declarado en el FROM.
			Long cantidad = em.createQuery("SELECT COUNT(a) FROM Alumno a", Long.class)
					.getSingleResult();
			System.out.println("Total de alumnos: " + cantidad);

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
