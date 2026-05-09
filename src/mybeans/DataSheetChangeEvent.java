package mybeans;

import java.util.EventObject;

// Клас події, згідно специфікації JavaBeans має бути нащадком EventObject
public class DataSheetChangeEvent extends EventObject {
    private static final long serialVersionUID = 1L;

    // У конструкторі вказуємо джерело події
    public DataSheetChangeEvent(Object source) {
        super(source); // [cite: 243]
    }
}