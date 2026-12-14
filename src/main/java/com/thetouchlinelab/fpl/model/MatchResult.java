package com.thetouchlinelab.fpl.model;


import java.time.LocalDateTime;

public record MatchResult(long homeTeamId, long awayTeamId,
                          int homeGoals, int awayGoals, LocalDateTime kickoff) {

    public int goalsScored(long teamId) {
        requirePlayed(teamId);
        return teamId == homeTeamId ? homeGoals : awayGoals;
    }

    public int goalsConceded(long teamId) {
        requirePlayed(teamId);
        return teamId == homeTeamId ? awayGoals : homeGoals;
    }

    public int pointsFor(long teamId) {
        int scored   = goalsScored(teamId);
        int conceded = goalsConceded(teamId);

        if (scored > conceded) return 3;
        if (scored == conceded) return 1;
        return 0;
    }

    private void requirePlayed(long teamId) {
        if (teamId != homeTeamId && teamId != awayTeamId) {
            throw new IllegalArgumentException("Team" + teamId + " did not play in this match");
        }
    }
}
