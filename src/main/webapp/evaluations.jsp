<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.hr.models.Evaluation" %>
<%@ page import="java.text.SimpleDateFormat" %>

<%
    SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
    String userId = (String) session.getAttribute("user-id");
    String userRole = (String) session.getAttribute("user-role");

    List<Evaluation> evaluations = (List<Evaluation>) request.getAttribute("evaluations");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestion des Evaluations</title>
</head>
<body>
    <h2>Liste des évaluations</h2>
    <table>
        <tr>
            <th>ID Evaluation</th>
            <th>ID Employé</th>
            <th>Note</th>
            <th>Commentaire</th>
            <th>Date</th>
            <th>Actions</th>
        </tr>
        <% 
            if (evaluations != null && !evaluations.isEmpty()) {
                for (Evaluation e : evaluations) {
                    if ("Employé".equals(userRole) && !e.getEmployeId().equals(userId)) {
                        continue; // Un employé ne peut voir que ses propres évaluations
                    }
        %>
        <tr>
            <td><%= e.getId() %></td>
            <td><%= e.getEmployeId() %></td>
            <td><%= e.getNote() %></td>
            <td><%= e.getCommentaire() %></td>
            <td><%= (e.getDateEvaluation() != null) ? dateFormat.format(e.getDateEvaluation()) : "Non défini" %></td>
            <td>
                <% if ("Responsable".equals(userRole)) { %>
                    <a href="modifierEvaluation.jsp?id=<%= e.getId() %>">Modifier</a>
                    <button onclick="supprimerEvaluation('<%= e.getId() %>')">Supprimer</button>
                <% } %>
            </td>
        </tr>
        <% 
                }
            } else {
        %>
        <tr>
            <td colspan="6">Aucune évaluation trouvée.</td>
        </tr>
        <% } %>
    </table>
</body>
</html>
