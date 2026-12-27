package com.aimodel;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;

import dev.langchain4j.agent.tool.Tool;

/**
 * ChatTools
 */
public class ChatTools {

    @Tool("Returns today's date in yyyy-MM-dd format") 
    public String today(){
        return LocalDate.now().toString();
    } 

    @Tool("Returns how many days remain from today until the given date, written as yyyy-MM-dd")
    public long daysUntil(String date) {
        return ChronoUnit.DAYS.between(LocalDate.now(), LocalDate.parse(date));
    }

    @Tool("Adds two numbers and returns the sum")
    public double add(double a, double b) {
        return a + b;
    }

    @Tool ("Return current time in HH:mm:ss format.")
    public String time(){
        return LocalTime.now().toString();
    }
    
}