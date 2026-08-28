//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//Задача 1
        System.out.println("Задача №1");
        int age = 20;
        if (age >= 18) {
            System.out.println("Человек совершеннолетний");
        } else {
            System.out.println("Человек не достиг совершеннолетия, нужно немного подождать");

        }
//Задача 2
        System.out.println("Задача №2");
        int temperature = 1;
        if (temperature < 5) {
            System.out.println("На улице " + temperature + " градус, нужно одеть шапку");
        } else {
            System.out.println("На улице тепло, можно идти без шапки");
        }
//Задача 3
        System.out.println("Задача №3");
        int speed = 78;
        if (speed > 60) {
            System.out.println("Если скорость " + speed + " ,то придется заплатить штраф");
        } else {
            System.out.println("Если скорость не превышена, то можно ездить спокойно");
        }
//Задача 4
        System.out.println("Задача №4");
        byte agePeople = 7;
        byte ageTeenager = 13;
        byte ageStudent = 17;
        byte ageAdult = 22;
        if (agePeople >= 2 && agePeople <= 6) {
            System.out.println("Если возраст человек равен " + agePeople + " ,то ему нужно ходить в детский сад");
        }
        if (ageTeenager >= 7 && ageTeenager <= 17) {
            System.out.println("Если возраст человека равен " + ageTeenager + " ,то ему нужно ходить в школу");
        }
        if (ageStudent >= 18 && ageStudent <= 24) {
            System.out.println("Если возраст человека равен " + ageStudent + " ,то его место в университете");
        }
        if (ageAdult > 24) {
            System.out.println("Если возраст человека равен " + ageAdult + " ,то ему пора ходить на работу");
        }
//Задача 5
        System.out.println("Задача №5");
        byte ageChild = 13;
        if (ageChild < 5) {
            System.out.println("Если возраст ребенка равен " + ageChild + " ,то он не может кататься на аттракционах");
        }
        if (ageChild > 5 && ageChild < 14) {
            System.out.println("Если возраст ребенка равен " + ageChild + " то, он может кататься только в сопровождении взрослого. Если взрослого нет, то кататься нельзя.");
        }
        if (ageChild > 14) {
            System.out.println("Если возраст ребенка равен " + ageChild + " ,то он может кататься без сопровождения взрослых");
        }
//Задача 6
        System.out.println("Задача №6");
        byte passengers = 60;
        byte wagonСapacity = 102;
        if (passengers < 70) {
            System.out.println("Есть сидячие места");
        } else if (passengers >= 70 && wagonСapacity <102) {
            System.out.println("Есть стоячие места");
        } else {
            System.out.println("Мест нет"); }
//Задача 7
        { System.out.println("Задача №7");
            int one = 2;
            int two = 4;
            int three = 6;
            if (one >= two && one <= three) {
             System.out.println("one - наибольшее число");
            } else if (two >= one && two <= three) {
                System.out.println("two - наибольшее число");
            } else {
                System.out.println("three - наибольшее число");
            }
        }
    }
        }

