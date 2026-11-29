package view;
import dao.EtudiantDao;
import model.Etudiant;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class EtudiantView {

	Scanner cl = new Scanner(System.in);
	public int menu() throws SQLException {
		System.out.println("1-Ajouter un etudiant");
		System.out.println("2-Trouver un etudiant");
		System.out.println("3-Afficher");
		System.out.println("Faites le choix !");
		int choix = cl.nextInt();
		return choix;
	}
	public Etudiant saisir() {
		System.out.println("Id: ");
		int id = cl.nextInt();
		System.out.println("Nom: ");
		String nom = cl.next();
		System.out.println("Prenom: ");
		String prenom = cl.next();
		System.out.println("email: ");
		String email = cl.next();
		return new Etudiant(id,nom,prenom,email);
	}
	public int donnerId() {
		System.out.println("Donnez l'id");
		int id = cl.nextInt();
		return id;
	}
	public void afficher(List<Etudiant>etudiants) {
		for(Etudiant e : etudiants) {
			System.out.println(e);
		}
	}
}

