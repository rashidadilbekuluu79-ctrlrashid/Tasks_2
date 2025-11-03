import java.util.concurrent.Callable;

public class Main{
    static void main(String[] args) {

        Sheep sheep = new Sheep(88.9,3,"J","Овса");
        Cow cow = new Cow(250.8,5,"J","Карова");
        Horse horse = new Horse(248.5,6,"M","Лошать","black");

        Cow[] cows = {cow,cow,cow,cow,cow};
        Sheep[] sheeps = {sheep,sheep,sheep};
        Horse[] horses = {horse,horse};

        String[] farm1 = {sheeps.toString(),cows.toString(),horses.toString()};
        String[] farm2 = {sheep.toString(), cow.toString(), horse.toString()};

        for (int i =0; i<farm1.length;i++){
            System.out.println(farm1[i]);
        }
        System.out.println();
        for (int i = 0; i < farm2.length; i++) {
            System.out.println(farm2[i]);
        }
    }
}


