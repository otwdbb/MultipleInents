package com.example.cis183_multipleintents;

import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    static private ArrayList<Pet> listOfPets;

    //this is going to be used for testing purposes only
    //Just to show on listview interact well with arrays
    String[] test = {"Hello","hi","Hola"};
//    String[] tester = new String[6];
//    tester[0] = "hi";

    ListView lv_j_listOfPets;
    PetListAdapter plAdapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //gui connection
        lv_j_listOfPets = findViewById(R.id.lv_v_listOfPets);

        //we need a adapter to be used with the listview
        //if the cells require more than one string being string
        //a different color , a different color text, etc.
        //you must create your own custom adapter

       //ArrayAdapter<String> adapter = new ArrayAdapter<>(this,android.R.layout.simple_list_item_1,test);
       // lv_j_listOfPets.setAdapter(adapter);



        //i need to list to house all pets for the vet clinic
        listOfPets = new ArrayList<>();
        //make a new pet using the default constructor
        Pet pet = new Pet();
        pet.setName("Titto");
        pet.setAge(12);
        pet.setType("Dog");


        //add the new pet to our list
        listOfPets.add(pet);

        //make a new pet using the overloaded constructor
        Pet anotherpet = new Pet("Willow", 5 ,"Dog");
        //add the new pet to our list
        listOfPets.add(pet);


        Log.d("Pet Data:", pet.getName() + " is a " + pet.getType() + " and is " + pet.getAge() + " years old");

        addDummyDataToArrayList();
        displayAllPetData();;
        fillListView();

    }

    private void addDummyDataToArrayList()
    {
        //create a new pet object
        //fill into all pet information
        //add that pet to the array list

        Pet newPet = new Pet("Tito", 7,Pet.petType.petAt(0) );
        listOfPets.add(newPet);
        newPet = new Pet("Willow", 3 ,Pet.petType.petAt(1));
        listOfPets.add(newPet);
        newPet = new Pet("Jojo", 2, Pet.petType.petAt(0));
        listOfPets.add(newPet);
        newPet = new Pet("Mazi", 1,Pet.petType.petAt(0));
        listOfPets.add(newPet);

    }

    private void displayAllPetData()
    {
        for(int i = 0; i < listOfPets.size();i++)
        {
            Log.d("Pet Info", listOfPets.get(i).getName());
        }

    }


    private void fillListView()
    {
        plAdapter = new PetListAdapter(this, listOfPets);
        lv_j_listOfPets.setAdapter(plAdapter);
    }


}