package com.xiaomi.push.service;

import com.xiaomi.push.fk;
import com.xiaomi.push.ft;
import com.xiaomi.push.fu;
import com.xiaomi.push.fw;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* loaded from: classes3.dex */
public class i implements ft {
    public void a() {
        fu.a().a("all", "xm:chat", this);
    }

    public fk b(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int eventType = xmlPullParser.getEventType();
        while (eventType != 1) {
            if (eventType != 2) {
                eventType = xmlPullParser.next();
            } else {
                return a(xmlPullParser);
            }
        }
        return null;
    }

    public static fk a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        String[] strArr;
        String[] strArr2;
        ArrayList arrayList;
        String strTrim = null;
        if (xmlPullParser.getEventType() != 2) {
            return null;
        }
        String name = xmlPullParser.getName();
        String namespace = xmlPullParser.getNamespace();
        if (xmlPullParser.getAttributeCount() > 0) {
            strArr = new String[xmlPullParser.getAttributeCount()];
            strArr2 = new String[xmlPullParser.getAttributeCount()];
            for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
                strArr[i] = xmlPullParser.getAttributeName(i);
                strArr2[i] = fw.b(xmlPullParser.getAttributeValue(i));
            }
            arrayList = null;
        } else {
            strArr = null;
            strArr2 = null;
            arrayList = null;
        }
        while (true) {
            int next = xmlPullParser.next();
            if (next != 3) {
                if (next == 4) {
                    strTrim = xmlPullParser.getText().trim();
                } else if (next == 2) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    fk fkVarA = a(xmlPullParser);
                    if (fkVarA != null) {
                        arrayList.add(fkVarA);
                    }
                }
            } else {
                return new fk(name, namespace, strArr, strArr2, strTrim, arrayList);
            }
        }
    }
}
