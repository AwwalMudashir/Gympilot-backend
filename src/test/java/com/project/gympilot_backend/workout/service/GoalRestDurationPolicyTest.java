package com.project.gympilot_backend.workout.service;

import static org.assertj.core.api.Assertions.assertThat;

import com.project.gympilot_backend.profile.model.FitnessGoal;
import org.junit.jupiter.api.Test;

class GoalRestDurationPolicyTest {

    @Test
    void assignsThirtySecondRecoveryForEveryFitnessGoal() {
        assertThat(FitnessGoal.values())
                .allSatisfy(goal -> assertThat(GoalRestDurationPolicy.secondsFor(goal)).isEqualTo(30));
    }
}
