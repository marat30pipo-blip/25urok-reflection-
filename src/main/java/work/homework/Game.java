package work.homework;

import work.annotations.DefaultValue;
import work.annotations.GameState;
import work.annotations.ToString;


import java.io.Serializable;

@GameState
public class Game implements Serializable {
    private Double xPosition;
    private Double yPosition;
    private Integer level;

    @Transient  // это поле не попадет в JSON
    private Integer power;

    @DefaultValue(value = "Gamer 2")
    public String gamerName;

    @PrintNullValueAs("не указано значение")
    private String gameMode;

    @PrintByGetter  // значение будет получено через геттер
    private String specialField;

    public Game() {
    }

    public Game(Double xPosition, Double yPosition, Integer level, Integer power) {
        this.xPosition = xPosition;
        this.yPosition = yPosition;
        this.level = level;
        this.power = power;
    }

    public Double getxPosition() {
        return xPosition;
    }

    public void setxPosition(Double xPosition) {
        this.xPosition = xPosition;
    }

    public Double getyPosition() {
        return yPosition;
    }

    public void setyPosition(Double yPosition) {
        this.yPosition = yPosition;
    }

    public Integer getLevel() {
        return level;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }

    public Integer getPower() {
        return power;
    }

    public void setPower(Integer power) {
        this.power = power;
    }

    public String getGamerName() {
        return gamerName;
    }

    public void setGamerName(String gamerName) {
        this.gamerName = gamerName;
    }

    public String getGameMode() {
        return gameMode;
    }

    public void setGameMode(String gameMode) {
        this.gameMode = gameMode;
    }

    public String getSpecialField() {
        return "через геттер " + specialField;
    }

    public void setSpecialField(String secretKey) {
        this.specialField = secretKey;
    }

    private Double getRadiusVector() {
        return Math.sqrt(xPosition * xPosition + yPosition * yPosition);
    }

    @Override
    @ToString
    public String toString() {
        return "";
    }
}