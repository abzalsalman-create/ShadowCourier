package com.shadowcourier;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;
import com.badlogic.gdx.math.MathUtils;
import com.badlogic.gdx.math.Rectangle;
import com.badlogic.gdx.math.Vector2;

import java.util.ArrayList;
import java.util.Iterator;

public class Main extends ApplicationAdapter {

    SpriteBatch batch;

    Texture player;
    Texture enemy;
    Texture bossTexture;
    Texture bullet;
    Texture background;

    BitmapFont font;

    float playerX = 200;
    float playerY = 200;

    int playerHP = 100;
    int score = 0;

    boolean paused = false;
    boolean gameOver = false;
    boolean bossSpawned = false;

    int bossHP = 100;

    long lastDamage = 0;

    ArrayList<Vector2> enemies =
        new ArrayList<>();

    ArrayList<Integer> enemyHP =
        new ArrayList<>();

    ArrayList<Vector2> bullets =
        new ArrayList<>();


    Vector2 boss =
        new Vector2(
            650,
            300
        );



    @Override
    public void create(){


        batch =
            new SpriteBatch();


        player =
            new Texture(
                "ninja.png");


        enemy =
            new Texture(
                "enemy.png");


        bossTexture =
            new Texture(
                "boss.png");


        bullet =
            new Texture(
                "bullet.png");


        background =
            new Texture(
                "background.png");



        font =
            new BitmapFont();

        font.getData()
            .setScale(2);



        for(int i=0;
            i<3;
            i++){


            enemies.add(

                new Vector2(

                    MathUtils.random(
                        700),

                    MathUtils.random(
                        400)
                )
            );


            enemyHP.add(
                30);
        }


    }




    @Override
    public void render(){


        Gdx.gl.glClear(
            GL20.GL_COLOR_BUFFER_BIT);



        // ПАУЗА

        if(
            Gdx.input.isKeyJustPressed(
                Input.Keys.P)
        ){

            paused =
                !paused;

        }




        if(
            !paused
                &&
                !gameOver
        ){



            if(
                Gdx.input.isKeyPressed(
                    Input.Keys.W)
            )

                playerY+=4;



            if(
                Gdx.input.isKeyPressed(
                    Input.Keys.S)
            )

                playerY-=4;



            if(
                Gdx.input.isKeyPressed(
                    Input.Keys.A)
            )

                playerX-=4;



            if(
                Gdx.input.isKeyPressed(
                    Input.Keys.D)
            )

                playerX+=4;




            if(
                Gdx.input.isKeyJustPressed(
                    Input.Keys.SPACE)
            ){


                bullets.add(

                    new Vector2(

                        playerX+20,

                        playerY+20
                    )
                );

            }




            Iterator<Vector2>
                bulletMove =
                bullets.iterator();



            while(
                bulletMove.hasNext()
            ){


                Vector2 b =
                    bulletMove.next();


                b.x +=10;



                if(
                    b.x>900
                ){

                    bulletMove
                        .remove();

                }


            }






            for(
                int i=0;
                i<enemies.size();
                i++
            ){


                Vector2 e =
                    enemies.get(
                        i);



                float speed =
                    0.5f;



                if(
                    e.x<playerX)

                    e.x+=speed;



                if(
                    e.x>playerX)

                    e.x-=speed;



                if(
                    e.y<playerY)

                    e.y+=speed;



                if(
                    e.y>playerY)

                    e.y-=speed;




                Rectangle enemyRect =
                    new Rectangle(

                        e.x,

                        e.y,

                        50,

                        50
                    );




                Rectangle playerRect =
                    new Rectangle(

                        playerX,

                        playerY,

                        50,

                        50
                    );




                if(
                    enemyRect.overlaps(
                        playerRect)
                ){


                    if(
                        System.currentTimeMillis()
                            -lastDamage

                            >1000
                    ){

                        playerHP-=1;

                        lastDamage=
                            System.currentTimeMillis();

                    }

                }





                Iterator<Vector2>
                    bulletIterator=

                    bullets.iterator();



                while(

                    bulletIterator
                        .hasNext()
                ){


                    Vector2 b =
                        bulletIterator.next();



                    Rectangle bulletRect =
                        new Rectangle(

                            b.x,

                            b.y,

                            20,

                            20
                        );



                    if(

                        enemyRect
                            .overlaps(
                                bulletRect
                            )
                    ){


                        bulletIterator
                            .remove();



                        enemyHP.set(

                            i,

                            enemyHP.get(
                                i
                            )-10
                        );



                        if(
                            enemyHP.get(
                                i
                            )<=0
                        ){


                            enemies.remove(
                                i);


                            enemyHP.remove(
                                i);



                            enemies.add(

                                new Vector2(

                                    MathUtils.random(
                                        700),

                                    MathUtils.random(
                                        400)
                                )
                            );



                            enemyHP.add(
                                30);



                            score++;

                        }


                        break;

                    }


                }



            }





            if(
                score>=10
            ){

                bossSpawned=
                    true;

            }




            if(
                bossSpawned
            ){


                if(
                    boss.x<playerX)

                    boss.x+=1;



                if(
                    boss.x>playerX)

                    boss.x-=1;





                Rectangle bossRect =
                    new Rectangle(

                        boss.x,

                        boss.y,

                        90,

                        90
                    );




                Iterator<Vector2>
                    bossBullets=

                    bullets.iterator();



                while(

                    bossBullets
                        .hasNext()
                ){


                    Vector2 b =
                        bossBullets.next();



                    Rectangle bulletRect =
                        new Rectangle(

                            b.x,

                            b.y,

                            20,

                            20
                        );



                    if(
                        bossRect
                            .overlaps(
                                bulletRect
                            )
                    ){


                        bossBullets
                            .remove();


                        bossHP-=10;



                        if(
                            bossHP<=0
                        ){

                            score+=10;


                            bossSpawned=
                                false;

                        }


                    }



                }


            }




            if(
                playerHP<=0
            ){

                gameOver=
                    true;

            }


        }





        batch.begin();



        batch.draw(

            background,

            0,

            0,

            800,

            480
        );




        batch.draw(

            player,

            playerX,

            playerY,

            50,

            50
        );





        for(
            int i=0;
            i<enemies.size();
            i++
        ){


            Vector2 e =
                enemies.get(
                    i);


            batch.draw(

                enemy,

                e.x,

                e.y,

                50,

                50
            );



            font.draw(

                batch,

                "HP:"
                    +
                    enemyHP.get(
                        i),

                e.x,

                e.y+60
            );


        }





        if(
            bossSpawned
        ){

            batch.draw(

                bossTexture,

                boss.x,

                boss.y,

                90,

                90
            );



            font.draw(

                batch,

                "Boss:"
                    +
                    bossHP,

                boss.x,

                boss.y+100
            );

        }





        for(
            Vector2 b:
            bullets
        ){


            batch.draw(

                bullet,

                b.x,

                b.y,

                20,

                20
            );


        }





        font.draw(

            batch,

            "Score:"
                +
                score,

            20,

            460
        );




        font.draw(

            batch,

            "HP:"
                +
                playerHP,

            20,

            420
        );




        if(
            paused
        ){

            font.draw(

                batch,

                "PAUSED",

                320,

                240
            );

        }




        if(
            gameOver
        ){

            font.draw(

                batch,

                "GAME OVER",

                260,

                240
            );

        }



        batch.end();


    }





    @Override
    public void dispose(){


        batch.dispose();

        player.dispose();

        enemy.dispose();

        bossTexture.dispose();

        bullet.dispose();

        background.dispose();

        font.dispose();

    }


}
