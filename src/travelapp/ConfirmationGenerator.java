package travelapp;

import java.util.Random;

public final class ConfirmationGenerator {

    private static Random random = new Random();

    public static int generate(){

        return 100000 + random.nextInt(900000);
    }
}