package com.example.ac_digimonapi_13_11_2025.models;

import java.util.ArrayList;
import java.util.List;

public class EditedDigimonStore {

    private static final List<Digimon> editedList = new ArrayList<>();

    public static List<Digimon> getEditedList() {
        return editedList;
    }

    public static void addOrUpdate(Digimon digimon) {
        int index = -1;
        for (int i = 0; i < editedList.size(); i++) {
            if (editedList.get(i).getName().equalsIgnoreCase(digimon.getName())) {
                index = i;
                break;
            }
        }
        if (index >= 0) {
            editedList.set(index, digimon);
        } else {
            editedList.add(digimon);
        }
    }
}
