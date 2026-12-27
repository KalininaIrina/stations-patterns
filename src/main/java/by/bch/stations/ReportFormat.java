package by.bch.stations;

import java.util.List;

/** Стратегия печати отчёта: один формат — одна реализация. */
public interface ReportFormat {
    String format(List<Station> stations);
}
