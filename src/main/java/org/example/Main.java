package org.example;

import org.example.model.Tribut;
import org.example.model.EventTyp;
import org.example.model.Status;
import org.example.model.Ereignis;
import org.example.model.SponsorGeschenk;
import org.example.repository.LoaderRepository;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        // 1) Citim evenimentele din JSON
        LoaderRepository loader = new LoaderRepository();
        List<Tribut> tributes = loader.loadtribute();
        List<SponsorGeschenk> sponsorgeschenke = loader.loadSponsorgeschenke();
        List<Ereignis> eireignisse = loader.loadEreignisse();

        System.out.println("Numarul total de evenimente: " + eireignisse.size());

        System.out.println("Numarul total de tributi: " + tributes.size());

        System.out.println("Numarul total de sponsorgeschenke: " + sponsorgeschenke.size());

        //print la toate 3
        System.out.println("\nLista de tributi:");
        for (Tribut t : tributes) {
            System.out.println(t);
        }
        System.out.println("\nLista de sponsorgeschenke:");
        for (SponsorGeschenk sg : sponsorgeschenke) {
            System.out.println(sg);
        }
        System.out.println("\nLista de ereignisse:");
        for (Ereignis e : eireignisse) {
            System.out.println(e);
        }

        //2.)
        Scanner scanner = new Scanner(System.in);
        System.out.print("Introdu un numar prim pentru district: ");
        int districtInput = scanner.nextInt();
        System.out.println("\nTributii din districtul " + districtInput + " cu status ALIVE:");
        for (Tribut t : tributes) {
            if (t.getDistrikt() == districtInput && t.getStatus() == Status.ALIVE) {
                System.out.println(t);
            }
        }


    }
}