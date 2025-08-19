package com.googlecode.mp4parser.authoring.tracks.ttml;

import java.util.ArrayList;
import java.util.List;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpression;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.xpath.XPathFactory;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

/* loaded from: classes41.dex */
public class TtmlSegmenter {
    public static void trimWhitespace(Node node) throws DOMException {
        NodeList childNodes = node.getChildNodes();
        for (int i = 0; i < childNodes.getLength(); i++) {
            Node nodeItem = childNodes.item(i);
            if (nodeItem.getNodeType() == 3) {
                nodeItem.setTextContent(nodeItem.getTextContent().trim());
            }
            trimWhitespace(nodeItem);
        }
    }

    public static Document normalizeTimes(Document document) throws DOMException {
        XPath xPathNewXPath = XPathFactory.newInstance().newXPath();
        xPathNewXPath.setNamespaceContext(TtmlHelpers.NAMESPACE_CONTEXT);
        NodeList nodeList = (NodeList) xPathNewXPath.compile("//*[name()='p']").evaluate(document, XPathConstants.NODESET);
        for (int i = 0; i < nodeList.getLength(); i++) {
            pushDown(nodeList.item(i));
        }
        for (int i2 = 0; i2 < nodeList.getLength(); i2++) {
            Node nodeItem = nodeList.item(i2);
            removeAfterPushDown(nodeItem, "begin");
            removeAfterPushDown(nodeItem, "end");
        }
        return document;
    }

    public static void pushDown(Node node) throws DOMException {
        long time = 0;
        Node parentNode = node;
        while (true) {
            parentNode = parentNode.getParentNode();
            if (parentNode == null) {
                break;
            } else if (parentNode.getAttributes() != null && parentNode.getAttributes().getNamedItem("begin") != null) {
                time += TtmlHelpers.toTime(parentNode.getAttributes().getNamedItem("begin").getNodeValue());
            }
        }
        if (node.getAttributes() != null && node.getAttributes().getNamedItem("begin") != null) {
            node.getAttributes().getNamedItem("begin").setNodeValue(TtmlHelpers.toTimeExpression(TtmlHelpers.toTime(node.getAttributes().getNamedItem("begin").getNodeValue()) + time));
        }
        if (node.getAttributes() != null && node.getAttributes().getNamedItem("end") != null) {
            node.getAttributes().getNamedItem("end").setNodeValue(TtmlHelpers.toTimeExpression(time + TtmlHelpers.toTime(node.getAttributes().getNamedItem("end").getNodeValue())));
        }
    }

    public static void removeAfterPushDown(Node node, String str) throws DOMException {
        while (true) {
            node = node.getParentNode();
            if (node == null) {
                return;
            }
            if (node.getAttributes() != null && node.getAttributes().getNamedItem(str) != null) {
                node.getAttributes().removeNamedItem(str);
            }
        }
    }

    public static List<Document> split(Document document, int i) throws XPathExpressionException, DOMException {
        boolean z;
        int i2 = i * 1000;
        XPath xPathNewXPath = XPathFactory.newInstance().newXPath();
        XPathExpression xPathExpressionCompile = xPathNewXPath.compile("//*[name()='p']");
        ArrayList arrayList = new ArrayList();
        do {
            long size = arrayList.size() * i2;
            long size2 = (arrayList.size() + 1) * i2;
            Node nodeCloneNode = document.cloneNode(true);
            NodeList nodeList = (NodeList) xPathExpressionCompile.evaluate(nodeCloneNode, XPathConstants.NODESET);
            z = false;
            for (int i3 = 0; i3 < nodeList.getLength(); i3++) {
                Node nodeItem = nodeList.item(i3);
                long startTime = TtmlHelpers.getStartTime(nodeItem);
                long endTime = TtmlHelpers.getEndTime(nodeItem);
                if (startTime < size && endTime > size) {
                    changeTime(nodeItem, "begin", size - startTime);
                    startTime = size;
                }
                if (startTime >= size && startTime < size2 && endTime > size2) {
                    changeTime(nodeItem, "end", size2 - endTime);
                    startTime = size;
                    endTime = size2;
                }
                if (startTime > size2) {
                    z = true;
                }
                if (startTime >= size && endTime <= size2) {
                    long j = -size;
                    changeTime(nodeItem, "begin", j);
                    changeTime(nodeItem, "end", j);
                } else {
                    nodeItem.getParentNode().removeChild(nodeItem);
                }
            }
            trimWhitespace(nodeCloneNode);
            Element element = (Element) xPathNewXPath.compile("/*[name()='tt']/*[name()='body'][1]").evaluate(nodeCloneNode, XPathConstants.NODE);
            String attribute = element.getAttribute("begin");
            String attribute2 = element.getAttribute("end");
            if (attribute != null && !"".equals(attribute)) {
                changeTime(element, "begin", size);
            } else {
                element.setAttribute("begin", TtmlHelpers.toTimeExpression(size));
            }
            if (attribute2 != null && !"".equals(attribute2)) {
                changeTime(element, "end", size2);
            } else {
                element.setAttribute("end", TtmlHelpers.toTimeExpression(size2));
            }
            arrayList.add(nodeCloneNode);
        } while (z);
        return arrayList;
    }

    public static void changeTime(Node node, String str, long j) throws DOMException {
        int i;
        if (node.getAttributes() != null && node.getAttributes().getNamedItem(str) != null) {
            String nodeValue = node.getAttributes().getNamedItem(str).getNodeValue();
            long time = TtmlHelpers.toTime(nodeValue) + j;
            if (nodeValue.contains(".")) {
                i = -1;
            } else {
                i = ((int) (time - ((time / 1000) * 1000))) / 44;
            }
            node.getAttributes().getNamedItem(str).setNodeValue(TtmlHelpers.toTimeExpression(time, i));
        }
    }
}
