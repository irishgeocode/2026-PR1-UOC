package edu.uoc.ds.adt.model;

public class WeatherStationDataSummaryItem {

    private int year;
    private float meanPrecipitation;
    private float summPrecipitation;
    private int numRows;

    public WeatherStationDataSummaryItem(int year) {
        this.year = year;
        this.numRows = 0;
    }

    public void addWeatherStationData(WeatherStationData weatherStationData) {
        this.meanPrecipitation+=weatherStationData.getAvgAirTemperature();
        this.summPrecipitation +=weatherStationData.getPrecipitation();
        this.numRows++;
    }

    public float getAccumulatedPrecipitation() {
        return summPrecipitation;
    }

    public double getMeanAvgAirTemperature() {
        return  meanPrecipitation/ numRows;
    }

    public int getYear() {
        return year;
    }

    public int numRows() {
        return numRows;
    }

}
