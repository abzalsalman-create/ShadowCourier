package com.shadowcourier.managers;

import com.shadowcourier.observers.*;

import java.util.ArrayList;

public class GameManager {

    public int score=0;

    ArrayList<Observer>
        observers=
        new ArrayList<>();



    public void addObserver(
        Observer o){

        observers.add(o);

    }



    public void addScore(){

        score++;

        for(
            Observer o:
            observers
        ){

            o.update(
                score
            );

        }

    }

}
