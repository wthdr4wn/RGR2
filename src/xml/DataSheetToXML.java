package xml;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import java.io.File;
import mybeans.Data;
import mybeans.DataSheet;

public class DataSheetToXML {
    public static Document createDataSheetDOM(DataSheet dataSheet) {
        try {
            DocumentBuilderFactory docFactory = DocumentBuilderFactory.newInstance();
            DocumentBuilder docBuilder = docFactory.newDocumentBuilder();
            Document doc = docBuilder.newDocument();

            Element rootElement = doc.createElement("dataSheet");
            doc.appendChild(rootElement);

            for (int i = 0; i < dataSheet.size(); i++) {
                Data data = dataSheet.getDataItem(i);
                Element dataItem = doc.createElement("dataItem");
                rootElement.appendChild(dataItem);

                Element date = doc.createElement("date");
                date.appendChild(doc.createTextNode(data.getDate()));
                dataItem.appendChild(date);

                Element x = doc.createElement("x");
                x.appendChild(doc.createTextNode(String.valueOf(data.getX())));
                dataItem.appendChild(x);

                Element y = doc.createElement("y");
                y.appendChild(doc.createTextNode(String.valueOf(data.getY())));
                dataItem.appendChild(y);
            }
            return doc;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void saveXMLDoc(Document doc, String fileName) {
        try {
            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();
            // Налаштування для красивого форматування (відступи)
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");

            DOMSource source = new DOMSource(doc);
            StreamResult result = new StreamResult(new File(fileName));
            transformer.transform(source, result);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}