package com.shadowcourier;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

import java.util.ArrayList;

public class Main extends ApplicationAdapter {

    SpriteBatch batch;
    BitmapFont font;

    Texture background;
    Texture player;
    Texture enemy;
    Texture bullet;
    Texture playButton;
    Texture gameOverTexture;

    boolean menu = true;
    boolean paused = false;
    boolean gameOver = false;

    int score = 0;

    float playerX = 100;
    float playerY = 250;

    float speed = 250;

    ArrayList<Float> enemyX = new ArrayList<>();
    ArrayList<Float> enemyY = new ArrayList<>();

    ArrayList<Float> bulletX = new ArrayList<>();
    ArrayList<Float> bulletY = new ArrayList<>();



    @Override
    public void create() {

        batch = new SpriteBatch();

        font = new BitmapFont();

        // УВЕЛИЧИЛ текст
        font.getData().setScale(3);


        background =
            new Texture(
                "background.png"
            );

        player =
            new Texture(
                "ninja.png"
            );

        enemy =
            new Texture(
                "enemy.png"
            );

        bullet =
            new Texture(
                "shuriken.png"
            );

        playButton =
            new Texture(
                "play_button.png"
            );

        gameOverTexture =
            new Texture(
                "gameover.png"
            );


        enemyX.add(500f);
        enemyY.add(200f);

        enemyX.add(650f);
        enemyY.add(300f);

        enemyX.add(750f);
        enemyY.add(100f);

    }



    @Override
    public void render() {

        Gdx.gl.glClearColor(
            0,
            0,
            0,
            1
        );

        Gdx.gl.glClear(
            GL20.GL_COLOR_BUFFER_BIT
        );



        batch.begin();


        batch.draw(

            background,

            0,

            0,

            Gdx.graphics.getWidth(),

            Gdx.graphics.getHeight()

        );




        // MENU


        if(menu){

            batch.draw(

                playButton,

                300,

                250,

                200,

                80

            );


            font.draw(

                batch,

                "PRESS ENTER",

                250,

                200

            );


            batch.end();


            if(
                Gdx.input.isKeyJustPressed(
                    Input.Keys.ENTER
                )
            ){

                menu=false;

            }

            return;

        }





        // GAME OVER


        if(gameOver){

            batch.draw(

                gameOverTexture,

                300,

                250,

                100,

                100

            );


            font.draw(

                batch,

                "GAME OVER",

                250,

                200

            );


            batch.end();

            return;

        }




        // pause


        if(

            Gdx.input
                .isKeyJustPressed(
                    Input.Keys.P
                )

        ){

            paused =
                !paused;

        }




        if(!paused){



            if(
                Gdx.input.isKeyPressed(
                    Input.Keys.RIGHT
                )
            )

                playerX +=
                    speed*
                        Gdx.graphics
                            .getDeltaTime();




            if(
                Gdx.input.isKeyPressed(
                    Input.Keys.LEFT
                )
            )

                playerX -=
                    speed*
                        Gdx.graphics
                            .getDeltaTime();




            if(
                Gdx.input.isKeyPressed(
                    Input.Keys.UP
                )
            )

                playerY +=
                    speed*
                        Gdx.graphics
                            .getDeltaTime();




            if(
                Gdx.input.isKeyPressed(
                    Input.Keys.DOWN
                )
            )

                playerY -=
                    speed*
                        Gdx.graphics
                            .getDeltaTime();





            // стрелять


            if(

                Gdx.input
                    .isKeyJustPressed(
                        Input.Keys.SPACE
                    )

            ){


                bulletX.add(
                    playerX+20
                );

                bulletY.add(
                    playerY+20
                );

            }




            // движение пуль



            for(

                int i=0;

                i<bulletX.size();

                i++

            ){

                bulletX.set(

                    i,

                    bulletX.get(i)

                        +

                        500*

                            Gdx.graphics
                                .getDeltaTime()

                );

            }




            float enemySpeed =
                80 +
                    score*5;




            // враги



            for(

                int i=0;

                i<enemyX.size();

                i++

            ){



                if(
                    enemyX.get(i)
                        >
                        playerX
                )

                    enemyX.set(

                        i,

                        enemyX.get(i)

                            -

                            enemySpeed*

                                Gdx.graphics
                                    .getDeltaTime()

                    );



                if(
                    enemyY.get(i)
                        >
                        playerY
                )

                    enemyY.set(

                        i,

                        enemyY.get(i)

                            -

                            enemySpeed*

                                Gdx.graphics
                                    .getDeltaTime()

                    );





                if(

                    Math.abs(

                        enemyX.get(i)

                            -

                            playerX

                    )

                        <30

                ){

                    gameOver=true;

                }


            }





            // попадание


            for(

                int b=0;

                b<bulletX.size();

                b++

            ){



                for(

                    int e=0;

                    e<enemyX.size();

                    e++

                ){



                    if(

                        Math.abs(

                            bulletX.get(b)

                                -

                                enemyX.get(e)

                        )

                            <30

                    ){



                        enemyX.remove(e);
                        enemyY.remove(e);

                        score++;



                        // новый враг


                        enemyX.add(

                            (float)

                                (500+

                                    Math.random()

                                        *300)

                        );


                        enemyY.add(

                            (float)

                                (50+

                                    Math.random()

                                        *400)

                        );



                        break;


                    }


                }


            }



        }




        // PLAYER


        batch.draw(

            player,

            playerX,

            playerY,

            50,

            50

        );




        // ENEMY


        for(

            int i=0;

            i<enemyX.size();

            i++

        ){

            batch.draw(

                enemy,

                enemyX.get(i),

                enemyY.get(i),

                50,

                50

            );

        }




        // BULLETS


        for(

            int i=0;

            i<bulletX.size();

            i++

        ){

            batch.draw(

                bullet,

                bulletX.get(i),

                bulletY.get(i),

                20,

                20

            );

        }




        // SCORE


        font.draw(

            batch,

            "Score: " + score,

            20,

            80

        );




        batch.end();



    }




    @Override
    public void dispose(){

        batch.dispose();

        font.dispose();

        background.dispose();

        player.dispose();

        enemy.dispose();

        bullet.dispose();

        playButton.dispose();

        gameOverTexture.dispose();

    }

}



