package xml;

import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;
import mybeans.Data;
import mybeans.DataSheet;

public class DataHandler extends DefaultHandler {
    private DataSheet dataSheet;
    private Data currentData;
    private StringBuilder elementValue;

    public DataSheet getDataSheet() {
        return dataSheet;
    }

    @Override
    public void startDocument() throws SAXException {
        dataSheet = new DataSheet();
    }

    @Override
    public void startElement(String uri, String localName, String qName, Attributes attributes) throws SAXException {
        if (qName.equalsIgnoreCase("dataItem")) {
            currentData = new Data();
        }
        elementValue = new StringBuilder();
    }

    @Override
    public void characters(char[] ch, int start, int length) throws SAXException {
        if (elementValue == null) {
            elementValue = new StringBuilder();
        } else {
            elementValue.append(ch, start, length);
        }
    }

    @Override
    public void endElement(String uri, String localName, String qName) throws SAXException {
        if (qName.equalsIgnoreCase("dataItem")) {
            dataSheet.addDataItem(currentData);
        } else if (qName.equalsIgnoreCase("date")) {
            currentData.setDate(elementValue.toString().trim());
        } else if (qName.equalsIgnoreCase("x")) {
            currentData.setX(Double.parseDouble(elementValue.toString().trim()));
        } else if (qName.equalsIgnoreCase("y")) {
            currentData.setY(Double.parseDouble(elementValue.toString().trim()));
        }
    }
}