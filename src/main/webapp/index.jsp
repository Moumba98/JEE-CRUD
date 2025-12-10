<%@page import="java.util.List"%>
<%@page import="Model.Voiture"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>


<%
    
    List<Voiture> voitures = (List<Voiture>) request.getAttribute("listeVoitures");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Liste Statique Simple</title>
</head>
<body>

    <h1>Liste des Voitures </h1>
    
    <p>
        <a href="ajouterVoiture.jsp">Ajouter</a>
    </p>

    <%-- 2. Vérification et affichage --%>
    <% 
        if (voitures != null && !voitures.isEmpty()) { 
    %>
        <table border="1">
            <tr>
                <th>Immatri</th>
                <th>Marque</th>
                <th>Modèle</th>
                <th>État</th>
                <th>Action</th>
            </tr>
            
            <%-- 3. Boucle pour afficher chaque ligne --%>
            <% 
                for (Voiture v : voitures) { 
            %>
            <tr>
                <%-- Utilisation de l'Expression Scriptlet (<%= %>) pour afficher la valeur --%>
                <td><%= v.getImmatri() %></td>
                <td><%= v.getMarque() %></td>
                <td><%= v.getModele() %></td>
                <td><%= v.getEtat() %></td>
                
                <td>
                   <a href="modifier?immat=<%= v.getImmatri() %>">M</a>
                   <a href="supprimer?immat=<%= v.getImmatri() %>">S</a>
                </td>
            </tr>
            <% 
                } 
            %>
        </table>
    <% 
        } else { 
    %>
        <p>Aucune donnée à afficher.</p>
    <%
        } 
    %>

</body>
</html>