package mybeans;

import java.util.EventListener;

// Інтерфейс для клієнтів, зацікавлених у відстеженні події зміни даних
public interface DataSheetChangeListener extends EventListener {
    // Метод, що буде викликатись при зміні стану "сховища"
    void dataChanged(DataSheetChangeEvent e); // [cite: 252]
}