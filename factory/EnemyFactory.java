package com.shadowcourier.factory;

import com.shadowcourier.entities.Enemy;

public class EnemyFactory {

    public Enemy createEnemy(
        float x,
        float y){

        return new Enemy(
            x,
            y
        );

    }

}
