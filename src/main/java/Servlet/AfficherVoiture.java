package Servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

import DAO.ConnectionDAO;
import DAO.VoitureMethodesDAO;
import Model.Voiture;

/**
 * Servlet implementation class AfficherVoiture
 */

@WebServlet("/index")
public class AfficherVoiture extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public AfficherVoiture() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		//response.getWriter().append("Served at: ").append(request.getContextPath());
		// Étape 3 : Transférer la requête vers la page JSP pour l'affichage
		
		Connection conn= null;

		
		try {
			
			 conn = ConnectionDAO.getConnexion();
			
			VoitureMethodesDAO dao = new VoitureMethodesDAO (conn);
			
			List<Voiture> listeVoiture = dao.afficherToutesLesVoitures();
			
			request.setAttribute("listeVoitures", listeVoiture);
			
			request.getRequestDispatcher("/index.jsp").forward(request, response);		
			
		} catch (SQLException e) {
            // Gérer les erreurs de base de données (Connexion, SQL)
            // Dans un cas réel, on redirigerait vers une page d'erreur
            e.printStackTrace();
            
            request.setAttribute("erreurBD", "Erreur lors de la récupération des données : " + e.getMessage());
            request.getRequestDispatcher("/erreur.jsp").forward(request, response);
            
        }  
				
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
