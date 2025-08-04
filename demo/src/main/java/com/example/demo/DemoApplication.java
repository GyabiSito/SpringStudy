package com.example.demo;

import com.example.demo.enterprise.web.MyWebController;
import com.example.demo.game.GameRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context= SpringApplication.run(DemoApplication.class, args);
//        MarioGame game=new MarioGame();
//        GameRunner runner=new GameRunner(game);
//        runner.run();
//
//        SuperContraGame game2=new SuperContraGame();
//        GameRunner runner2=new GameRunner(game2);
//        runner2.run();
//
//        PacmanGame game3=new PacmanGame();
//        GameRunner runner3=new GameRunner(game3);
//        runner3.run();

        GameRunner runner=context.getBean(GameRunner.class);
        runner.run();

        MyWebController controller= context.getBean(MyWebController.class);
        System.out.println(controller.returnValueFromBusinessService());
    }

}
