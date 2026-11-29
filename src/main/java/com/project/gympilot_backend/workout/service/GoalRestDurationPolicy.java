package com.project.gympilot_backend.workout.service;

import com.project.gympilot_backend.profile.model.FitnessGoal;
import java.util.Objects;

final class GoalRestDurationPolicy {
    static final int RECOVERY_SECONDS = 30;

    private GoalRestDurationPolicy() {
    }

    static int secondsFor(FitnessGoal goal) {
        Objects.requireNonNull(goal, "Fitness goal is required to determine rest duration");

        return RECOVERY_SECONDS;
    }
}
