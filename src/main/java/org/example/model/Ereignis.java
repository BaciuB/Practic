package org.example.model;

public class Ereignis {
    int id;
    int tributId;
    EventTyp typ;
    int points;
    int day;

    public Ereignis() {}

    public Ereignis(int id, int tributId, EventTyp typ, int points, int day) {
        this.id = id;
        this.tributId = tributId;
        this.typ = typ;
        this.points = points;
        this.day = day;
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getTributId() {
        return tributId;
    }
    public void setTributId(int tributId) {
        this.tributId = tributId;
    }
    public EventTyp getTyp() {
        return typ;
    }
    public void setTyp(EventTyp typ) {
        this.typ = typ;
    }
    public int getPoints() {
        return points;
    }
    public void setPoints(int points) {
        this.points = points;
    }
    public int getDay() {
        return day;
    }
    public void setDay(int day) {
        this.day = day;
    }

    @Override
    public String toString() {
        return "Ereignis [id=" + id + ", tributId=" + tributId + ", typ=" + typ + ", points=" + points + ", day=" + day + "]";
    }

    
}
