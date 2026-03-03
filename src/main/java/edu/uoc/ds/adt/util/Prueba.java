package edu.uoc.ds.adt.util;

import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
//import edu.uoc.ds.adt.util.CSVUtil;
//import edu.uoc.ds.adt.util.DateUtils;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.util.Arrays;

public class Prueba {

    public static final double[][] POINTSTEMP = {
            {0.0, 0.0},
            {0.24968756509874157, 0.012494792317669583},
            {0.49750208263901285, 0.04991670832341408},
            {0.7415783084520318, 0.11207859935519945}
    };

    public static void main(String[] args) {
        System.out.println("Hola Mundo");
        /*System.out.println(POINTSTEMP.length);
        System.out.println("Hola Mundo2");

        Point[] resTemp = new Point[POINTSTEMP.length];
        for (int i = 0; i< POINTSTEMP.length-1; i++) {
            resTemp[i] = new Point(POINTSTEMP[i][0],POINTSTEMP[i][1]);
        }

        System.out.println(Arrays.toString(resTemp));
        System.out.println("ends__2");



        Point[] points = SpiralGeneratorDummy.generate();

        System.out.println(Arrays.toString(points));*/
        CSVParser csvParser = CSVUtilPrueba.getCVSParser("/weatherData.csv");
        for (CSVRecord record : csvParser) {
            System.out.println(record);
            System.out.println("===============");
        }
    }
}
