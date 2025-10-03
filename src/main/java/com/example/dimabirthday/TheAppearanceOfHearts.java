package com.example.dimabirthday;

import java.util.Random;

public class TheAppearanceOfHearts {
    public static String orderHearts(){
        Random random = new Random();
        String heart = "404";
        int randomHeart = random.nextInt(100);
        System.out.println(randomHeart);

        if (randomHeart <= 45 ) {
            if (randomHeart <= 25) {
                if (randomHeart <= 10) {
                    if (randomHeart <= 1) {
                        heart = "blackHeart";
                    }
                }
                else {
                    heart = "pinkHeart";
                }
            }
            else{
                heart = "lightPinkHeart";
            }
        }
        else {
            heart = "redHeart";
        }
        return heart;
    }
}
