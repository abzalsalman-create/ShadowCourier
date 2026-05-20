package com.shadowcourier.observers;

public class ScoreObserver
    implements Observer{

    @Override
    public void update(
        int score){

        System.out.println(
            "Score: "
                +score
        );

    }

}
