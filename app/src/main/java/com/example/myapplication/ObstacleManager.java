package com.example.myapplication;


import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.SurfaceHolder;
import android.widget.ImageView;

import java.util.ArrayList;




public class ObstacleManager {
    //higher index = lower on screen = higher y value
    private ArrayList<Obstacle> obstacles;
    private int playerGap;
    private int obstacleGap;
    private int obstacleHeight;
    private int color;

    private long startTime;
    private long initTime;

    private int score = 0;

    public ObstacleManager(int playerGap, int obstacleGap, int obstacleHeight, int color) {
        this.playerGap = playerGap;
        this.obstacleGap = obstacleGap;
        this.obstacleHeight = obstacleHeight;
        this.color = color;

        startTime = initTime =  System.currentTimeMillis();

        obstacles = new ArrayList<>();

        populateObstacles();
    }

    public int getScore() {
        return score;
    }

    public boolean playerCollide(RectPlayer player) {
        for(Obstacle ob : obstacles) {
            if(ob.playerCollide(player))
                return true;

        }
        return false;
    }

    private void populateObstacles() {
        int currY = -5*Constants.SCREEN_HEIGHT/4;
        while(currY < 0) {
            int xStart = (int)(Math.random()*(Constants.SCREEN_WIDTH - playerGap));
            obstacles.add(new Obstacle(obstacleHeight, color, xStart, currY, playerGap));
            // currY += obstacleHeight + obstacleGap;
            currY += (obstacleHeight*3) + obstacleGap;
        }
    }

    public void update() {
        if(startTime < Constants.INIT_TIME)
            startTime = Constants.INIT_TIME;
        int elapsedTime = (int)(System.currentTimeMillis() - startTime);
        startTime = System.currentTimeMillis();
        //float speed = (float)(Math.sqrt(1 + (startTime - initTime)/5000.0))*Constants.SCREEN_HEIGHT/(5000.0f);
        float speed = (float)(Math.sqrt(1 + (startTime - initTime)/5000.0))*Constants.SCREEN_HEIGHT/(15000.0f);
        int playerY = 3 * Constants.SCREEN_HEIGHT / 4;
        for(Obstacle ob : obstacles) {
            ob.incrementY(speed * elapsedTime);
            if(!ob.scored && ob.rectangle.bottom > playerY) {
                ob.scored = true;
                score++;
            }
        }
        if(obstacles.get(obstacles.size() - 1).getRectangle().top >= Constants.SCREEN_HEIGHT) {
            int xStart = (int)(Math.random()*(Constants.SCREEN_WIDTH - playerGap));
            obstacles.add(0, new Obstacle(obstacleHeight, color, xStart, obstacles.get(0).getRectangle().top - obstacleHeight - obstacleGap, playerGap));
            obstacles.remove(obstacles.size() - 1);
        }
    }

    public void draw(Canvas canvas) {
        for(Obstacle ob : obstacles)
            ob.draw(canvas);
        Paint paint = new Paint();
        paint.setTextSize(65);
        paint.setColor(Color.RED);

        canvas.drawText("score:" + score, 50, 50 + paint.descent() - paint.ascent(), paint);
    }
}

