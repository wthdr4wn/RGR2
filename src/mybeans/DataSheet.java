package mybeans;

import java.util.ArrayList;

// Клас, що представляє весь набір експериментальних даних
public class DataSheet {
    private ArrayList<Data> dataList;

    public DataSheet() {
        dataList = new ArrayList<>();
    }

    public void addDataItem(Data data) {
        dataList.add(data);
    }

    public void removeDataItem(int index) {
        if (index >= 0 && index < dataList.size()) {
            dataList.remove(index);
        }
    }

    public Data getDataItem(int index) {
        return dataList.get(index);
    }

    public int size() {
        return dataList.size();
    }
}