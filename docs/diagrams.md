# Диаграммы классов

## Singleton

```mermaid
classDiagram
    class Config {
        -static Config instance
        -String divisionName
        -Config()
        +getInstance() Config
        +getDivisionName() String
    }
    note for Config "Одиночка: один экземпляр на всю программу"
```

## Strategy

```mermaid
classDiagram
    class TariffCalculator {
        -TariffStrategy strategy
        +setStrategy(strategy)
        +calculate(wagons) double
    }
    class TariffStrategy {
        <<interface>>
        +cost(wagons) double
    }
    class StandardTariff {
        +cost(wagons) double
    }
    class DiscountTariff {
        +cost(wagons) double
    }
    TariffCalculator --> TariffStrategy : Стратегия
    StandardTariff ..|> TariffStrategy
    DiscountTariff ..|> TariffStrategy
```
