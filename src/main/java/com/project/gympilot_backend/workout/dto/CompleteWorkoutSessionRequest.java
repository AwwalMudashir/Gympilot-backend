package com.project.gympilot_backend.workout.dto;

import com.project.gympilot_backend.workout.model.DifficultyRating;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public record CompleteWorkoutSessionRequest(
        DifficultyRating difficultyRating,
        @Size(max = 500) String notes,
        @NotNull @Min(0) @Max(43200) Integer elapsedSeconds,
        List<@Valid ExerciseCompletionRequest> results
) {
    public CompleteWorkoutSessionRequest(
            DifficultyRating difficultyRating,
            String notes,
            List<ExerciseCompletionRequest> results
    ) {
        this(difficultyRating, notes, null, results);
    }
}
