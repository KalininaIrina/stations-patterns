# Лабораторная работа № 5. Шаблоны проектирования на готовом коде

**Выполнила:** Калинина И.А., группа ГИ-41, вариант 9

Вариант 9 совпадает с вариантом 3: диаграммы Singleton и Strategy, правка `ReportPrinter`, новый формат json.

## Найденные шаблоны

### Singleton

Классы: `Config`.

```java
private static Config instance;
private Config() { }
public static Config getInstance() {
    if (instance == null) {
        instance = new Config();
    }
    return instance;
}
```

Признак: конструктор закрытый, объект один, его возвращает `getInstance()`. Название отделения хранится в единственном экземпляре, поэтому программа не может получить два разных набора настроек.

### Factory

Классы: `StationFactory`, `Station`, `StationType`.

```java
public static Station create(StationType type, String name) {
    switch (type) {
        case PASSENGER:
            return new Station(name, type, 4);
        case FREIGHT:
            return new Station(name, type, 8);
```

Признак: метод `create` выбирает вид станции по параметру и сам ставит число путей. Снаружи достаточно передать тип и название.

### Observer

Классы: `StationRegistry`, `StationListener`.

```java
public void subscribe(StationListener listener) {
    listeners.add(listener);
}
public void add(Station station) {
    stations.add(station);
    for (StationListener listener : listeners) {
        listener.stationAdded(station);
    }
}
```

Признак: есть список подписчиков, метод `subscribe` и цикл, который вызывает `stationAdded`. Издатель — реестр, подписчик — слушатель. Реестр не зависит от того, печатает слушатель имя или делает что-то другое.

### Strategy

Классы: `TariffStrategy`, `StandardTariff`, `DiscountTariff`, `TariffCalculator`. После правки стратегия есть и у отчёта: `ReportFormat`, `TextFormat`, `CsvFormat`, `HtmlFormat`, `JsonFormat`, `ReportPrinter`.

```java
public interface TariffStrategy {
    double cost(int wagons);
}
calculator.setStrategy(new DiscountTariff());
```

Признак: один интерфейс и несколько способов расчёта. Калькулятор меняет тариф через `setStrategy` и не переписывает формулу внутри `calculate`.

## Диаграммы

Диаграммы варианта, Singleton и Strategy, лежат в `docs/diagrams.md`.

## Вывод

Пока формат выбирался цепочкой `if`, метод `print` рос с каждым новым видом отчёта и держал в себе все правила печати. Strategy разнесла эти правила по классам, а выбор свела к поиску в таблице. Формат json добавлен отдельным классом, уже написанные форматы не трогались. Прежние тесты проходят, потому что строки для `text`, `csv` и `html` остались теми же. Без этих тестов нельзя было бы увидеть, что правка случайно изменила старый отчёт.
