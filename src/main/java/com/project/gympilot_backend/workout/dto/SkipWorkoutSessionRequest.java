package com.project.gympilot_backend.workout.dto;

import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record SkipWorkoutSessionRequest(
        @Size(max = 500) String notes,
        @NotNull @Min(0) @Max(43200) Integer elapsedSeconds
) {
    public SkipWorkoutSessionRequest(String notes) {
        this(notes, null);
    }
}
