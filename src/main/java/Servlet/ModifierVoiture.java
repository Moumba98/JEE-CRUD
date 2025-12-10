package Servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

import DAO.ConnectionDAO;
import DAO.VoitureMethodesDAO;
import Model.Voiture;

/**
 * Servlet implementation class ModifierVoiture
 */
@WebServlet("/modifier")
public class ModifierVoiture extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public ModifierVoiture() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		
		String immatri = request.getParameter("immat");
		 
		 Connection conn = null;
		 
		 try {
			conn = ConnectionDAO.getConnexion();
			
			VoitureMethodesDAO dao = new VoitureMethodesDAO(conn);
			
			Voiture voitureAModifier = dao.recupererVoitureParImmatri(immatri);
			
			
			request.setAttribute("voiture", voitureAModifier);
			
			request.getRequestDispatcher("/modifier.jsp").forward(request, response);
			
			response.sendRedirect(request.getContextPath() + "/index?error=load");
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}         

	        		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//doGet(request, response);
		
		String immatri = request.getParameter("immatri"); 
	    String marque  = request.getParameter("marque");
	    String modele  = request.getParameter("modele");
	    String etat    = request.getParameter("etat");
	    
	    Voiture voitureModifiee = new Voiture();
	    voitureModifiee.setImmatri(immatri);
	    voitureModifiee.setMarque(marque);
	    voitureModifiee.setModele(modele);
	    voitureModifiee.setEtat(etat);
	    
	   
	    Connection conn = null;
	    
	    try {
			conn = ConnectionDAO.getConnexion();
			VoitureMethodesDAO dao = new VoitureMethodesDAO(conn);
			
			dao.modifierVoiture(voitureModifiee);
			
			// 4. Redirection PRG vers la liste pour afficher le résultat
	        response.sendRedirect(request.getContextPath() + "/index");
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
			
		   
		}
       
	  
	}

}
