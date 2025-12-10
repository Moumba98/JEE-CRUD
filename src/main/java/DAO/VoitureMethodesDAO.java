package DAO;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.sql.Connection;


import Model.Voiture;



public class VoitureMethodesDAO {

	private Connection connexion;
	
	
	public VoitureMethodesDAO( Connection connexion) {
		
		
		this.connexion= connexion;
	}
	
	
	public List<Voiture> afficherToutesLesVoitures()  {
		
		List<Voiture> listeVoitures = new ArrayList<>();
		
		String sql = "SELECT * FROM voiture";
		
		try (PreparedStatement ps = connexion.prepareStatement(sql);
	             ResultSet resultat = ps.executeQuery()) { 
				
				
				 
				 while(resultat.next()) {
							 
					 Voiture voiture = new Voiture();
					
	                
					 voiture.setImmatri(resultat.getString("immatri"));
					 voiture.setMarque(resultat.getString("marque"));
					 voiture.setModele(resultat.getString("modele"));
					 voiture.setEtat(resultat.getString("etat"));
				
	                 // ajouter l'objet Voiture à la liste
					 listeVoitures.add(voiture);
				 }
				 
	             
				 
			} catch (SQLException e) {
				
				e.printStackTrace(); 
			}
		return listeVoitures;
		
		
	}
	
	
	
	// ajouter une voiture
	
	public void ajouterVoiture (Voiture voiture)  {
		
		String sql = "INSERT INTO voiture (immatri, marque, modele, etat) VALUES (?, ?, ?, ?)";
		
		try(PreparedStatement ps = connexion.prepareStatement(sql)){
			
			ps.setString(1, voiture.getImmatri());
	        ps.setString(2, voiture.getMarque());
	        ps.setString(3, voiture.getModele());
	        ps.setString(4, voiture.getEtat());
			
	        ps.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	

	public Voiture recupererVoitureParImmatri(String immatri){
	    Voiture voiture = null;
	    
	    String sql = "SELECT immatri, marque, modele, etat FROM voiture WHERE immatri = ?";
	    
	    try (PreparedStatement ps = connexion.prepareStatement(sql)) {
	    	
	        ps.setString(1, immatri);
	        
	        try (ResultSet resultat = ps.executeQuery()) {
	        	
	            if (resultat.next()) {
	                voiture = new Voiture();
	                
	                
	                voiture.setImmatri(resultat.getString("immatri"));
	                voiture.setMarque(resultat.getString("marque"));
	                voiture.setModele(resultat.getString("modele"));
	                voiture.setEtat(resultat.getString("etat"));
	            }
	        }
	    } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	    return voiture; 
	}
	
	
	
	

	public void modifierVoiture(Voiture voiture)  {
	   
	    String sql = "UPDATE voiture SET marque = ?, modele = ?, etat = ? WHERE immatri = ?";
	    
	    try (PreparedStatement ps = connexion.prepareStatement(sql)) {
	        
	       
	        ps.setString(1, voiture.getMarque());
	        ps.setString(2, voiture.getModele());
	        ps.setString(3, voiture.getEtat());
	        ps.setString(4, voiture.getImmatri());
	        
	        ps.executeUpdate();
	    } 
    catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	
	public boolean supprimerVoiture(String immatri)  {
	    
	 
	    String sql = "DELETE FROM voiture WHERE immatri = ?";
	    
	    try (PreparedStatement ps = connexion.prepareStatement(sql)) {
	           
	        ps.setString(1, immatri);
	        
	       
	        int ligneEffacer = ps.executeUpdate();
	        
	       
	        return ligneEffacer > 0;
	        
	    } catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return false;
	}
	
	
	
	
}
