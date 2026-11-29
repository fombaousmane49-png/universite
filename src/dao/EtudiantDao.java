package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.Etudiant;

public class EtudiantDao {

	public Etudiant ajouter(Etudiant e) throws SQLException {

		try (Connection cn = DBconnection.getConnection();
				PreparedStatement ps = cn.prepareStatement("INSERT INTO etudiant(id, nom, prenom, email) VALUES (?, ?, ?, ?)")) {

			ps.setInt(1, e.getId());
			ps.setString(2, e.getNom());
			ps.setString(3, e.getPrenom());
			ps.setString(4, e.getEmail());

			int aj = ps.executeUpdate();
			System.out.println("Ajout de " + aj);
		}
		return e;
	}

	public void getAll() throws SQLException {
		try (Connection cn = DBconnection.getConnection();
				PreparedStatement ps = cn.prepareStatement("SELECT * FROM etudiant")) {
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				int id = rs.getInt("id");
				String nom = rs.getString("nom");
				String prenom = rs.getString("prenom");
				String email = rs.getString("email");
				System.out.println("==Id==" + id + "==nom==" + nom + "==prenom==" + prenom + "==email==" + email);
			}
		}
	}

	public Etudiant getById(int id) throws SQLException {
	   try (Connection cn = DBconnection.getConnection();
	        PreparedStatement ps = cn.prepareStatement("SELECT * FROM etudiant WHERE id = ?")) {
		    ps.setInt(1, id);
	        try (ResultSet rs = ps.executeQuery()){
	        if(rs.next()) {
	        	return new Etudiant(
    			 rs.getInt("id"),
    			 rs.getString("nom"),
    			 rs.getString("prenom"),
    			 rs.getString("email")
    			 );
	        }
	   }
	   return null;	
    	
    }
}
}