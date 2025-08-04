package com.example.demo.game;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary // Por mas que hayan 2 components y explote, el primary evita que explote y agarre el pacman como instancia principal
public class PacmanGame implements GamingConsole {
    @Override
    public void up(){
        System.out.println("Pacman up");
    }
    @Override
    public void down(){
        System.out.println("Pacman down");
    }
    @Override
    public void left(){
        System.out.println("Pacman left");
    }
    @Override
    public void right(){
        System.out.println("Pacman right");
    }
}
