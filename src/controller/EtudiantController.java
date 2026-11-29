package controller;

import java.sql.SQLException;
import java.util.List;

import dao.EtudiantDao;
import model.Etudiant;
import view.EtudiantView;

public class EtudiantController {

	private EtudiantDao ed;
	private EtudiantView ev;

	public EtudiantController(EtudiantDao ed, EtudiantView ev) {
		this.ed = ed;
		this.ev = ev;
	}

	int choix;

	public void debut() throws SQLException {
		int choix;
		do {
		choix = ev.menu();
		switch(choix) {
		case 1:
			ajouterEtudiant();
			break;
		case 2:
			trouverEtudiant();
			break;
		case 3:
			afficherEtudiant();
			break;
		default :
			System.out.println("Pas de choix coherent");
		}
		}while(choix != 0);
}

	private void afficherEtudiant() throws SQLException {
		ed.getAll();
	}

	private void trouverEtudiant() throws SQLException {
		int id = ev.donnerId();
		Etudiant e = ed.getById(id);
		System.out.println(e.toString());
	}

	private void ajouterEtudiant() throws SQLException {
		Etudiant e = ev.saisir();
		ed.ajouter(e);
		System.out.println("Etudiant ajouté");
	}
}
