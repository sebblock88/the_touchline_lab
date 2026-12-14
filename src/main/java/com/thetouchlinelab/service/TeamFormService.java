package com.thetouchlinelab.service;

import com.thetouchlinelab.fpl.model.MatchResult;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class TeamFormService {

    private List<MatchResult> lastMatches(long teamId, List<MatchResult> results, int lastN) {
        return results.stream()
                .filter(r -> r.homeTeamId() == teamId || r.awayTeamId() == teamId)
                .sorted(Comparator.comparing(MatchResult::kickoff).reversed())
                .limit(lastN)
                .toList();
    }

    public int formPoints(long teamId, List<MatchResult> results, int lastN) {
        return lastMatches(teamId, results, lastN).stream()
                .mapToInt(r -> r.pointsFor(teamId))
                .sum();
    }

    public int formGoalsScored(long teamId, List<MatchResult> results, int lastN) {
        return lastMatches(teamId, results, lastN).stream()
                .mapToInt(r -> r.goalsScored(teamId))
                .sum();
    }

    public int formGoalsConceded(long teamId, List<MatchResult> results, int lastN) {
        return lastMatches(teamId, results, lastN).stream()
                .mapToInt(r -> r.goalsConceded(teamId))
                .sum();
    }
}


