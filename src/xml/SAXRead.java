package xml;

import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import java.io.File;
import mybeans.DataSheet;

public class SAXRead {
    public static DataSheet XMLReadData(String fileName) {
        try {
            File inputFile = new File(fileName);
            SAXParserFactory factory = SAXParserFactory.newInstance();
            SAXParser saxParser = factory.newSAXParser();
            DataHandler handler = new DataHandler();
            saxParser.parse(inputFile, handler);
            return handler.getDataSheet();
        } catch (Exception e) {
            e.printStackTrace();
            return new DataSheet(); // Повертаємо порожній у разі помилки
        }
    }
}