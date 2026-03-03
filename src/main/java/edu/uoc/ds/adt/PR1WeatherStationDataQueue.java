package edu.uoc.ds.adt;

import edu.uoc.ds.adt.model.WeatherStationData;
import edu.uoc.ds.adt.model.WeatherStationDataSummary;
import edu.uoc.ds.adt.model.WeatherStationDataSummaryItem;
import edu.uoc.ds.adt.sequential.Queue;
import edu.uoc.ds.adt.sequential.QueueArrayImpl;
import edu.uoc.ds.traversal.Iterator;

public class PR1WeatherStationDataQueue {

    private Queue<WeatherStationData> queue;
    private WeatherStationDataSummary summary;
    private enum Metric {PRECIPITATION, TEMPERATURE};

    public PR1WeatherStationDataQueue(int size, int[] ints) {
        newQueue(size);
        this.summary = new WeatherStationDataSummary(ints);
    }

    public WeatherStationDataSummaryItem getWeatherStationDataSumaryItem(int i) {
        return summary.getWeatherStationDataSummaryItem(i);
    }

    public void newQueue(int length) {
        this.queue = new QueueArrayImpl<>(length);
    }

    public Queue<WeatherStationData> getQueue() {
        return this.queue;
    }

    public void add(WeatherStationData data) {
        this.queue.add(data);
        this.summary.addDataSummary(data);
    }

    public WeatherStationData poll() {
        return this.queue.poll();
    }

    public double getMeanPrecipitation() {
        return getMean(Metric.PRECIPITATION);
    }

    public double getMeanAvgAirTemperature() {
        return getMean(Metric.TEMPERATURE);
    }
    
    public Double getMean(Metric m){
        double sum = 0.0;
        int num = 0;

        Iterator<WeatherStationData> it = queue.values();

        while (it.hasNext()){
            WeatherStationData rec = it.next();
            sum += (m == Metric.PRECIPITATION) ? rec.getPrecipitation() : rec.getAvgAirTemperature();
            num++;
        }

        return  (num == 0) ? 0.0 : sum/num;
    }
}
