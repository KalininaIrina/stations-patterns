package by.bch.stations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.List;
import org.junit.jupiter.api.Test;

class JsonFormatTest {
    @Test
    void jsonFormat() {
        List<Station> stations = List.of(new Station("Речица", StationType.FREIGHT, 8));
        assertEquals("[{\"name\":\"Речица\",\"type\":\"FREIGHT\",\"tracks\":8}]\n",
                new ReportPrinter().print(stations, "json"));
    }
}
