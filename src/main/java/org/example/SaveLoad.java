package org.example;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.File;
import java.io.IOException;
import java.util.Map;

public class SaveLoad {

    private final ObjectMapper objectMapper;
    private final File file = new File("bank-data.json");

    public SaveLoad() {
        this.objectMapper = new ObjectMapper();
        objectMapper.registerModule(new JavaTimeModule());
        objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
        objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    public void save(BankData data) {
        try {
            objectMapper.writeValue(file, data);
            System.out.println("Saved!");
        } catch (IOException e) {
            throw new RuntimeException("Something went wrong while saving the data!", e);
        }
    }

    public BankData load() {
        try {
            if(file.exists()) {
                return objectMapper.readValue(file, BankData.class);
            } return new BankData(Map.of(), 1);
        } catch (IOException e) {
            throw new RuntimeException("Something went wrong while loading the data!", e);
        }
    }
}

