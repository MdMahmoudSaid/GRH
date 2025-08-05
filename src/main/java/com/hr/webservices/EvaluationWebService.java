package com.hr.webservices;

import com.hr.data.EvaluationRepository;
import com.hr.data.EmployeRepository;
import com.hr.models.Evaluation;
import com.hr.models.Employe;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;
import java.util.UUID;
import java.util.Date;


@Path("/evaluations")
public class EvaluationWebService {

    /** ✅ 1️⃣ Récupérer toutes les évaluations en fonction du rôle (GET /evaluations) */
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getEvaluations(@Context HttpHeaders headers) {
        String userId = headers.getHeaderString("user-id");

        if (userId == null) {
            return Response.status(Response.Status.UNAUTHORIZED)
                    .entity("Accès refusé : utilisateur non connecté")
                    .build();
        }

        Employe utilisateur = EmployeRepository.getEmployeById(userId);
        if (utilisateur == null) {
            return Response.status(Response.Status.NOT_FOUND).entity("Utilisateur non trouvé").build();
        }

        List<Evaluation> evaluations;
        if ("Administrateur".equals(utilisateur.getRole())) {
            evaluations = EvaluationRepository.getAllEvaluation();
        } else if ("Responsable".equals(utilisateur.getRole())) {
            evaluations = EvaluationRepository.getAllEvaluation().stream()
                    .filter(e -> utilisateur.getId().equals(e.getResponsableId()))
                    .toList();
        } else {
            evaluations = EvaluationRepository.getAllEvaluation().stream()
                    .filter(e -> utilisateur.getId().equals(e.getEmployeId()))
                    .toList();
        }

        return Response.ok(evaluations).build();
    }

    /** ✅ 2️⃣ Ajouter une évaluation (POST /evaluations) */
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.TEXT_PLAIN)
    public Response ajouterEvaluation(Evaluation evaluation, @Context HttpHeaders headers) {
        String userId = headers.getHeaderString("user-id");

        if (userId == null || userId.isEmpty()) {
            return Response.status(Response.Status.UNAUTHORIZED)
                    .entity("Erreur : Aucun utilisateur connecté.")
                    .build();
        }

        Employe responsable = EmployeRepository.getEmployeById(userId);
        if (responsable == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Erreur : Utilisateur introuvable.")
                    .build();
        }

        if (!"Responsable".equals(responsable.getRole())) {
            return Response.status(Response.Status.FORBIDDEN)
                    .entity("Seuls les Responsables peuvent ajouter une évaluation.")
                    .build();
        }

        Employe employe = EmployeRepository.getEmployeById(evaluation.getEmployeId());
        if (employe == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Erreur : L'employé à évaluer n'existe pas.")
                    .build();
        }

        if (!employe.getDepartement().equals(responsable.getDepartement())) {
            return Response.status(Response.Status.FORBIDDEN)
                    .entity("Vous ne pouvez évaluer que les employés de votre département.")
                    .build();
        }

        // ✅ Générer un ID unique pour l'évaluation
        evaluation.setId(UUID.randomUUID().toString());

        // ✅ Ajouter automatiquement la date actuelle
        evaluation.setDateEvaluation(new Date());

        // ✅ Associer l'ID du responsable à l'évaluation
        evaluation.setResponsableId(userId);

        EvaluationRepository.addEvaluation(evaluation);

        return Response.status(Response.Status.CREATED)
                .entity("Évaluation ajoutée avec succès !")
                .build();
    }


    /** ✅ 3️⃣ Modifier une évaluation (PUT /evaluations/{id}) */
    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.TEXT_PLAIN)
    public Response modifierEvaluation(@Context HttpHeaders headers, @PathParam("id") String id, Evaluation evaluation) {
        String userId = headers.getHeaderString("user-id");

        if (userId == null) {
            return Response.status(Response.Status.UNAUTHORIZED)
                    .entity("Accès refusé : utilisateur non connecté")
                    .build();
        }

        Employe responsable = EmployeRepository.getEmployeById(userId);
        if (responsable == null || !"Responsable".equals(responsable.getRole())) {
            return Response.status(Response.Status.FORBIDDEN)
                    .entity("Seuls les Responsables peuvent modifier une évaluation.")
                    .build();
        }

        Evaluation evalExistant = EvaluationRepository.getEvaluationById(id);
        if (evalExistant == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Évaluation non trouvée.")
                    .build();
        }

        if (!evalExistant.getResponsableId().equals(userId)) {
            return Response.status(Response.Status.FORBIDDEN)
                    .entity("Vous ne pouvez modifier que vos propres évaluations.")
                    .build();
        }

        evalExistant.setNote(evaluation.getNote());
        evalExistant.setCommentaire(evaluation.getCommentaire());
        return Response.ok("Évaluation mise à jour avec succès.").build();
    }

    /** ✅ 4️⃣ Supprimer une évaluation (DELETE /evaluations/{id}) */
    @DELETE
    @Path("/{id}")
    @Produces(MediaType.TEXT_PLAIN)
    public Response supprimerEvaluation(@Context HttpHeaders headers, @PathParam("id") String id) {
        String userId = headers.getHeaderString("user-id");

        if (userId == null) {
            return Response.status(Response.Status.UNAUTHORIZED)
                    .entity("Accès refusé : utilisateur non connecté")
                    .build();
        }

        Employe responsable = EmployeRepository.getEmployeById(userId);
        if (responsable == null || !"Responsable".equals(responsable.getRole())) {
            return Response.status(Response.Status.FORBIDDEN)
                    .entity("Seuls les Responsables peuvent supprimer une évaluation.")
                    .build();
        }

        Evaluation evalExistant = EvaluationRepository.getEvaluationById(id);
        if (evalExistant == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Évaluation non trouvée.")
                    .build();
        }

        if (!evalExistant.getResponsableId().equals(userId)) {
            return Response.status(Response.Status.FORBIDDEN)
                    .entity("Vous ne pouvez supprimer que vos propres évaluations.")
                    .build();
        }

        EvaluationRepository.removeEvaluation(id);
        return Response.ok("Évaluation supprimée avec succès.").build();
    }
}
