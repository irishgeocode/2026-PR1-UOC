package edu.uoc.ds.adt.model;

public class WeatherStationDataSummary {

    private WeatherStationDataSummaryItem[] dataSummaryItems;
    int p = 0;

    public WeatherStationDataSummary(int[] ints) {
        dataSummaryItems = new WeatherStationDataSummaryItem[ints.length];
    }

    public void addDataSummary(WeatherStationData data) {

        WeatherStationDataSummaryItem dataSummaryItem = getWeatherStationDataSummaryItem(data.getLastUpdated().getYear()) ;
        if (dataSummaryItem == null) {
            dataSummaryItem = new WeatherStationDataSummaryItem(data.getLastUpdated().getYear());
            this.dataSummaryItems[p] = dataSummaryItem;
            this.p++;
        }
        dataSummaryItem.addWeatherStationData(data);
    }

    public WeatherStationDataSummaryItem getWeatherStationDataSummaryItem(int year) {
        if (dataSummaryItems.length == 0) {
            return null;
        }
        for (int i = 0; i < dataSummaryItems.length; i++) {
            WeatherStationDataSummaryItem item = dataSummaryItems[i];
            if (item != null && year == item.getYear()) {
                return item;
            }
        }
        return null;
    }
}
