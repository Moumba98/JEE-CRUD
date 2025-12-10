<%@page import="Model.Voiture"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%-- 1. Récupération de l'objet Voiture stocké par la Servlet --%>
<%
    // La Servlet doit avoir fait : request.setAttribute("voiture", voitureAModifier);
    Voiture voiture = (Voiture) request.getAttribute("voiture");
    
    // Récupérer le message d'erreur si le POST précédent a échoué (clé: messageErreur)
    String erreur = (String) request.getAttribute("messageErreur");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Modifier une Voiture</title>
</head>
<body>

    <h1>Modification d'une Voiture</h1>
    
    <%-- Affichage du message d'erreur s'il est présent --%>
    <% if (erreur != null) { %>
        <p style="color: red;">🛑 Erreur : <%= erreur %></p>
    <% } %>

    <%-- 2. Affichage du formulaire UNIQUEMENT si l'objet Voiture a été trouvé --%>
    <% if (voiture != null) { %>
        
        <%-- L'action pointe vers la Servlet de modification pour le traitement du POST --%>
        <form action="modifier" method="POST">
        
            <h3>Immatriculation : <%= voiture.getImmatri() %></h3>
            
            <%-- IMAMTRI : Caché. C'est la clé primaire, essentielle pour la clause WHERE de l'UPDATE --%>
            <input type="hidden" name="immatri" value="<%= voiture.getImmatri() %>">
            
            <label for="marque">Marque :</label><br>
            <input type="text" id="marque" name="marque" 
                   value="<%= voiture.getMarque() %>" required><br><br>
            
            <label for="modele">Modèle :</label><br>
            <input type="text" id="modele" name="modele" 
                   value="<%= voiture.getModele() %>" required><br><br>
            
            <label for="metat">Etat :</label><br>
            <input type="text" id="etat" name="etat" 
                   value="<%= voiture.getEtat() %>" required><br><br>
           
            
            <input type="submit" value="Enregistrer les Modifications">
        </form>
        
    <% } else { %>
        <p>⚠️ Impossible de charger les données. La voiture spécifiée n'existe pas ou un problème de connexion est survenu.</p>
    <% } %>

    <p><a href="index">Retour à la liste</a></p>

</body>
</html>