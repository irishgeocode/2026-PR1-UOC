package edu.uoc.ds.adt.util;

import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

public class PruebaTest {
    public static void main(String[] args) {
        System.out.println("Hola Mundo");
        int n = 0;
        CSVParser csvParser = CSVUtilPrueba.getCVSParser("/weatherData.csv");
        for (CSVRecord record : csvParser) {
            n++;
            if (n < 5){
                System.out.println(record);
                System.out.println(DateUtils.getLocalDateTime(record.get("lastUpdated")));
                System.out.println(record.get("weatherStation.name"));
                System.out.println(record.get("weatherStation.province"));
                System.out.println(Double.parseDouble(record.get("weatherStation.location.coordinates.0")));
                System.out.println(Double.parseDouble(record.get("weatherStation.location.coordinates.1")));
                System.out.println(Double.parseDouble(record.get("avgAirTemperature")));
                System.out.println("===============");
            }
        }
    }
}
