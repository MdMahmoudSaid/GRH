package com.hr.data;

import com.hr.models.Evaluation;
import java.util.ArrayList;
import java.util.List;

public class EvaluationRepository {
    private static List<Evaluation> evaluations = new ArrayList<>();

    public static List<Evaluation> getAllEvaluation() {
        return evaluations;
    }

    public static Evaluation getEvaluationById(String id) {
        return evaluations.stream().filter(e -> e.getId().equals(id)).findFirst().orElse(null);
    }

    public static void addEvaluation(Evaluation evaluation) {
        if (getEvaluationById(evaluation.getId()) == null) {
            evaluations.add(evaluation);
        }
    }

    public static boolean updateEvaluation(String id, Evaluation newEval) {
        for (Evaluation e : evaluations) {
            if (e.getId().equals(id)) {
                e.setNote(newEval.getNote());
                e.setCommentaire(newEval.getCommentaire());
                return true;
            }
        }
        return false;
    }

    public static boolean removeEvaluation(String id) {
        return evaluations.removeIf(e -> e.getId().equals(id));
    }
}
