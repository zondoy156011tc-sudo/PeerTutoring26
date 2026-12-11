/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.activityone;
import java.util.Scanner;
/**
 * ;
 * @author ADMIN
 */
public class ActivityOne {
   
    // Array of rooms
    static String[] rooms = {"Dark Cave", "Old Bridge", "Dragon's Lair"};

    // public static void method with if, else if, else
    public static void showHealth(int hp) {
        if (hp > 60) {
            System.out.println("You feel strong!");
        } else if (hp > 30) {
            System.out.println("You are hurt.");
        } else {
            System.out.println("You are almost dead!");
        }
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int hp = 100;
        int room = 0;

        // For loop: show the rooms
        System.out.println("Rooms to cross:");
        for (int i = 0; i < rooms.length; i++) {
            System.out.println((i + 1) + ". " + rooms[i]);
        }

        // While loop: main game
        while (hp > 0 && room < rooms.length) {
            System.out.println("\nYou are in the " + rooms[room] + ". HP: " + hp);
            showHealth(hp);
            System.out.print("1 = Fight, 2 = Quit: ");
            String choice = input.nextLine();

            if (choice.equals("1")) {
                hp = hp - 30;
                System.out.println("You fought and lost 30 HP, but you move on!");
                room++;
            } else if (choice.equals("2")) {
                System.out.println("Goodbye!");
                System.exit(0);
            } else {
                System.out.println("Please type 1 or 2.");
            }
        }

        if (hp > 0) {
            System.out.println("\nYou beat the dungeon! You win!");
        } else {
            System.out.println("\nYou died. Game over.");
        }
        System.exit(0);
    }   }


