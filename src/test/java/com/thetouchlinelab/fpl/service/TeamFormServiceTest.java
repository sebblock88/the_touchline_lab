package com.thetouchlinelab.fpl.service;

import com.thetouchlinelab.fpl.model.MatchResult;
import com.thetouchlinelab.service.TeamFormService;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TeamFormServiceTest {

        private final TeamFormService service = new TeamFormService();

        @Test
        void formPoints_usesOnlyTheLastNMatchesForThatTeam() {
            List<MatchResult> results = List.of(
                    new MatchResult(1, 2, 2, 0, LocalDateTime.of(2026, 1, 1, 15, 0)),  // team 1 win (oldest)
                    new MatchResult(3, 1, 1, 1, LocalDateTime.of(2026, 1, 8, 15, 0)),  // team 1 draw
                    new MatchResult(4, 1, 1, 0, LocalDateTime.of(2026, 1, 15, 15, 0)), // team 1 loss (away)
                    new MatchResult(2, 3, 5, 0, LocalDateTime.of(2026, 1, 15, 15, 0))  // team 1 not involved
            );


            // last 2 matches for team 1 = the draw (1 point) + the loss (0 points)
            assertEquals(1, service.formPoints(1, results, 2));
        }

    @Test
    void formPoints_lastNLargerThanMatchesAvailable_returnsAvailableAmount() {
        List<MatchResult> results = List.of(
                new MatchResult(1, 2, 2, 0, LocalDateTime.of(2026, 1, 1, 15, 0)),  // team 1 win (oldest)
                new MatchResult(3, 1, 1, 1, LocalDateTime.of(2026, 1, 8, 15, 0)),  // team 1 draw
                new MatchResult(4, 1, 1, 0, LocalDateTime.of(2026, 1, 15, 15, 0)), // team 1 loss (away)
                new MatchResult(2, 3, 5, 0, LocalDateTime.of(2026, 1, 15, 15, 0))  // team 1 not involved
        );


        // Only 3 matches for team 1 in list so should just return the 3 matches - 1 win - 1 draw - 1 loss - total 4 points
        assertEquals(4, service.formPoints(1, results, 5));
    }

    @Test
    void formGoalsScored_returnsSumOfGoalsScored() {
        List<MatchResult> results = List.of(
                new MatchResult(1, 2, 2, 0, LocalDateTime.of(2026, 1, 1, 15, 0)),  // team 1 win (oldest)
                new MatchResult(3, 1, 1, 1, LocalDateTime.of(2026, 1, 8, 15, 0)),  // team 1 draw
                new MatchResult(4, 1, 1, 0, LocalDateTime.of(2026, 1, 15, 15, 0)), // team 1 loss (away)
                new MatchResult(2, 3, 5, 0, LocalDateTime.of(2026, 1, 15, 15, 0))  // team 1 not involved
        );


        // Team 2 goals = 2 matches - 5 goals scored
        assertEquals(5, service.formGoalsScored(2, results, 5));
    }

    @Test
    void formGoalsConceded_returnsSumOfGoalsScored() {
        List<MatchResult> results = List.of(
                new MatchResult(1, 2, 2, 0, LocalDateTime.of(2026, 1, 1, 15, 0)),  // team 1 win (oldest)
                new MatchResult(3, 1, 1, 1, LocalDateTime.of(2026, 1, 8, 15, 0)),  // team 1 draw
                new MatchResult(4, 1, 1, 0, LocalDateTime.of(2026, 1, 15, 15, 0)), // team 1 loss (away)
                new MatchResult(2, 3, 5, 0, LocalDateTime.of(2026, 1, 15, 15, 0))  // team 1 not involved
        );


        // Team 2 goals = 2 matches - 2 goals conceded
        assertEquals(2, service.formGoalsConceded(2, results, 5));
    }
}
