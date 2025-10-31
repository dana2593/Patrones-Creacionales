package refactoring_guru.facade.example;

import refactoring_guru.facade.example.VideoConversionFacade;

import java.io.File;

public class Demo {
    public static void main(String[] args) {
        System.out.println("Autor: Dana Boada");
        VideoConversionFacade converter = new VideoConversionFacade();
        File mp4Video = converter.convertVideo("youtubevideo.ogg", "mp4");
        // ...
    }
}