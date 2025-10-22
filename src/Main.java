//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        var dog = 8.0;
        System.out.println(dog);
        var cat = 3.6;
        System.out.println(cat);
        var paper = 763789;
        System.out.println(paper);

        dog = dog + 4;
        System.out.println(dog);
        cat = cat + 4;
        System.out.println(cat);
        paper = paper + 4;
        System.out.println(paper);

        dog = dog - 3.5;
        System.out.println(dog);
        cat = cat - 1.6;
        System.out.println(cat);
        paper = paper - 7639;
        System.out.println(paper);

        var friends = 19;
        System.out.println(friends);
        friends = friends + 2;
        System.out.println(friends);
        friends = friends / 7;
        System.out.println(friends);

        var frog = 3.5;
        System.out.println(frog);
        frog = frog * 10;
        System.out.println(frog);
        frog = frog / 3.5;
        System.out.println(frog);
        frog = frog + 10;
        System.out.println(frog);

        var fighter1 = 78.2;
        var fighter2 = 82.7;
        var fightersWeight = fighter1 + fighter2;
        System.out.println(fightersWeight);
        var fightersWeightRazn = fighter2 - fighter1;
        System.out.println("Разница веса борцов: " + fightersWeightRazn);

        var fightersWeightRazn1 = fighter2 - fighter1;
        System.out.println(fightersWeightRazn1);
        var fightersWeightRazn2 = fighter2 % fighter1;
        System.out.println(fightersWeightRazn2);
        }
    }