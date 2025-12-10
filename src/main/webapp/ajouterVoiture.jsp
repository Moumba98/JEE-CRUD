<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Ajouter une Voiture</title>
</head>
<body>

    <h1>Ajouter une Nouvelle Voiture</h1>
    
    <%-- Le formulaire envoie les données à la Servlet mappée sur "/ajouterVoiture" --%>
    <form action="ajouterVoiture" method="POST">
    
        <label for="immatri">Immatriculation (Clé Primaire) :</label><br>
        <input type="text" id="immatri" name="immatri" required><br><br>
        
        <label for="marque">Marque :</label><br>
        <input type="text" id="marque" name="marque" required><br><br>
        
        <label for="modele">Modèle :</label><br>
        <input type="text" id="modele" name="modele" required><br><br>
        
        <label for="etat">État :</label><br>
       <input type="text" id="etat" name="etat" required><br><br>
        
        <input type="submit" value="Ajouter la Voiture">
    </form>
    
    <p><a href="index">Retour à la liste</a></p>

</body>
</html>