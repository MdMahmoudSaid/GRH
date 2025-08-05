<%@ page contentType="text/html; charset=UTF-8" %>
<%@ page import="com.hr.models.Employe, jakarta.servlet.http.HttpSession" %>

<%
    HttpSession sessionObj = request.getSession();
    Employe utilisateur = (Employe) sessionObj.getAttribute("user");

    if (utilisateur == null || !"Responsable".equals(utilisateur.getRole())) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Dashboard Responsable</title>
</head>
<body>
    <h2>Bienvenue, <%= utilisateur.getNom() %> (Responsable)</h2>
    <p>Vous pouvez gérer les employés de votre département ici.</p>
    <a href="logout.jsp">Déconnexion</a>
</body>
</html>
