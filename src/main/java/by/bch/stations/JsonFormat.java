package by.bch.stations;

import java.util.List;

/** Отчёт в JSON: массив объектов с полями name, type и tracks. */
public class JsonFormat implements ReportFormat {
    @Override
    public String format(List<Station> stations) {
        StringBuilder result = new StringBuilder();
        result.append("[");
        for (int index = 0; index < stations.size(); index++) {
            Station station = stations.get(index);
            if (index > 0) {
                result.append(",");
            }
            result.append("{\"name\":\"").append(station.getName())
                    .append("\",\"type\":\"").append(station.getType())
                    .append("\",\"tracks\":").append(station.getTracks()).append("}");
        }
        result.append("]\n");
        return result.toString();
    }
}
