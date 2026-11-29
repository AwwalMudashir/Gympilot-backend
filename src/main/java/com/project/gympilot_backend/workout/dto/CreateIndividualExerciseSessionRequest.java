package com.project.gympilot_backend.workout.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record CreateIndividualExerciseSessionRequest(
        @NotNull UUID exerciseId,
        @NotNull @Min(1) @Max(10) Integer plannedSets,
        @NotNull @Min(1) @Max(50) Integer targetRepetitions
) {
}
