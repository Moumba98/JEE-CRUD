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
 * Servlet implementation class AjouterVoitureServlet
 */
@WebServlet("/ajouterVoiture")
public class AjouterVoitureServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AjouterVoitureServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		request.getRequestDispatcher("/ajouterVoiture.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String immatri = request.getParameter("immatri");
        String marque  = request.getParameter("marque");
        String modele  = request.getParameter("modele");
        String etat    = request.getParameter("etat");
        
        
        Voiture nouvelleVoiture = new Voiture();
        nouvelleVoiture.setImmatri(immatri);
        nouvelleVoiture.setMarque(marque);
        nouvelleVoiture.setModele(modele);
        nouvelleVoiture.setEtat(etat);
        
        
        Connection conn = null;
        
        try {
        	
        	conn = ConnectionDAO.getConnexion();   	
        	VoitureMethodesDAO dao = new VoitureMethodesDAO(conn);
        	dao.ajouterVoiture(nouvelleVoiture); 
        	
        	response.sendRedirect(request.getContextPath() + "/index");
        	
        	
        }catch (SQLException e) {
            // Gérer les erreurs (clé primaire dupliquée, erreur de connexion, etc.)
            e.printStackTrace();
            request.setAttribute("messageErreur", "Erreur SQL lors de l'ajout : " + e.getMessage());
            request.getRequestDispatcher("/ajouterVoiture.jsp").forward(request, response);
        }
		// TODO Auto-generated method stub
		//doGet(request, response);
	}

}
