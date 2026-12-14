CREATE TABLE team (
    id          BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    fpl_id      INT  NOT NULL UNIQUE,   -- the FPL API's team id (1-20)
    api_id      INT UNIQUE,             -- the match API's id for the same team
    name        TEXT NOT NULL
);

CREATE TABLE match (
    id            BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    api_match_id  BIGINT NOT NULL UNIQUE,
    gameweek      INT,
    kickoff       TIMESTAMP NOT NULL,
    home_team_id  BIGINT NOT NULL REFERENCES team(id),
    away_team_id  BIGINT NOT NULL REFERENCES team(id),
    home_goals    INT,                  -- null until the match is played
    away_goals    INT,
    status        TEXT NOT NULL
);

CREATE TABLE match_lineup (
    match_id   BIGINT NOT NULL REFERENCES match(id),
    player_id  BIGINT NOT NULL REFERENCES player(id),
    team_id    BIGINT NOT NULL REFERENCES team(id),
    started    BOOLEAN NOT NULL,
    minutes    INT,
    PRIMARY KEY (match_id, player_id)
);