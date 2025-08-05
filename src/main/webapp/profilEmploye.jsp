<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="com.hr.models.Employe, jakarta.servlet.http.HttpSession" %>

<%
    HttpSession sessionObj = request.getSession();
    Employe utilisateur = (Employe) sessionObj.getAttribute("user");

    if (utilisateur == null || !"Employé".equals(utilisateur.getRole())) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Profil Employé</title>
</head>
<body>
    <h2>Bienvenue, <%= utilisateur.getNom() %></h2>
    <p>Voici vos informations personnelles :</p>
    <ul>
        <li>Nom : <%= utilisateur.getNom() %></li>
        <li>Prénom : <%= utilisateur.getPrenom() %></li>
        <li>Email : <%= utilisateur.getEmail() %></li>
        <li>Téléphone : <%= utilisateur.getTelephone() %></li>
        <li>Adresse : <%= utilisateur.getAdresse() %></li>
    </ul>
    <a href="logout.jsp">Déconnexion</a>
</body>
</html>
