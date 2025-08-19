package com.xiaomi.push;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.push.fl;
import com.xiaomi.push.fp;
import com.xiaomi.push.fr;
import com.xiaomi.push.service.am;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes3.dex */
public class fv {
    public static XmlPullParser a;

    /* renamed from: a, reason: collision with other method in class */
    public static String m1517a(XmlPullParser xmlPullParser) {
        int depth = xmlPullParser.getDepth();
        String strRelease = "";
        while (true) {
            if (xmlPullParser.next() == 3 && xmlPullParser.getDepth() == depth) {
                return strRelease;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(xmlPullParser.getText());
            strRelease = StringBuilderCache.release(sb);
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static fq m1515a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        fq fqVar = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 2) {
                fqVar = new fq(xmlPullParser.getName());
            } else if (next == 3 && xmlPullParser.getName().equals("error")) {
                return fqVar;
            }
        }
    }

    public static String b(XmlPullParser xmlPullParser) {
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            if ("xml:lang".equals(attributeName) || ("lang".equals(attributeName) && "xml".equals(xmlPullParser.getAttributePrefix(i)))) {
                return xmlPullParser.getAttributeValue(i);
            }
        }
        return null;
    }

    public static void a(byte[] bArr) throws XmlPullParserException {
        if (a == null) {
            try {
                XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                a = xmlPullParserNewPullParser;
                xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
            } catch (XmlPullParserException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        a.setInput(new InputStreamReader(new ByteArrayInputStream(bArr)));
    }

    /* renamed from: a, reason: collision with other method in class */
    public static fr m1516a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        ArrayList arrayList = new ArrayList();
        String attributeValue = GeckoXAdapter.INVALID_BUCKET_ID;
        String str = null;
        String attributeValue2 = null;
        String attributeValue3 = null;
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            if (xmlPullParser.getAttributeName(i).equals("code")) {
                attributeValue = xmlPullParser.getAttributeValue("", "code");
            }
            if (xmlPullParser.getAttributeName(i).equals("type")) {
                attributeValue3 = xmlPullParser.getAttributeValue("", "type");
            }
            if (xmlPullParser.getAttributeName(i).equals(MiPushCommandMessage.KEY_REASON)) {
                attributeValue2 = xmlPullParser.getAttributeValue("", MiPushCommandMessage.KEY_REASON);
            }
        }
        String strNextText = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 2) {
                if (xmlPullParser.getName().equals("text")) {
                    strNextText = xmlPullParser.nextText();
                } else {
                    String name = xmlPullParser.getName();
                    String namespace = xmlPullParser.getNamespace();
                    if ("urn:ietf:params:xml:ns:xmpp-stanzas".equals(namespace)) {
                        str = name;
                    } else {
                        arrayList.add(a(name, namespace, xmlPullParser));
                    }
                }
            } else if (next == 3) {
                if (xmlPullParser.getName().equals("error")) {
                    break;
                }
            } else if (next == 4) {
                strNextText = xmlPullParser.getText();
            }
        }
        if (attributeValue3 == null) {
            attributeValue3 = "cancel";
        }
        return new fr(Integer.parseInt(attributeValue), attributeValue3, attributeValue2, str, strNextText, arrayList);
    }

    public static fn a(XmlPullParser xmlPullParser) throws XmlPullParserException, fh, IOException {
        String attributeValue;
        boolean z;
        boolean zEquals = ProfileManager.VERSION.equals(xmlPullParser.getAttributeValue("", "s"));
        boolean z2 = false;
        String strNextText = null;
        if (zEquals) {
            String attributeValue2 = xmlPullParser.getAttributeValue("", "chid");
            String attributeValue3 = xmlPullParser.getAttributeValue("", "id");
            String attributeValue4 = xmlPullParser.getAttributeValue("", "from");
            String attributeValue5 = xmlPullParser.getAttributeValue("", "to");
            String attributeValue6 = xmlPullParser.getAttributeValue("", "type");
            am.b bVarA = com.xiaomi.push.service.am.a().a(attributeValue2, attributeValue5);
            if (bVarA == null && (bVarA = com.xiaomi.push.service.am.a().a(attributeValue2, attributeValue4)) == null) {
                throw new fh("the channel id is wrong while receiving a encrypted message");
            }
            fn fnVarA = null;
            while (!z2) {
                int next = xmlPullParser.next();
                if (next == 2) {
                    if ("s".equals(xmlPullParser.getName())) {
                        if (xmlPullParser.next() == 4) {
                            String text = xmlPullParser.getText();
                            if (!"5".equals(attributeValue2) && !"6".equals(attributeValue2)) {
                                a(com.xiaomi.push.service.ar.a(com.xiaomi.push.service.ar.a(bVarA.h, attributeValue3), text));
                                a.next();
                                fnVarA = a(a);
                            } else {
                                fm fmVar = new fm();
                                fmVar.l(attributeValue2);
                                fmVar.b(true);
                                fmVar.n(attributeValue4);
                                fmVar.m(attributeValue5);
                                fmVar.k(attributeValue3);
                                fmVar.f(attributeValue6);
                                fk fkVar = new fk("s", null, null, null);
                                fkVar.m1503a(text);
                                fmVar.a(fkVar);
                                return fmVar;
                            }
                        } else {
                            throw new fh("error while receiving a encrypted message with wrong format");
                        }
                    } else {
                        throw new fh("error while receiving a encrypted message with wrong format");
                    }
                } else if (next == 3 && xmlPullParser.getName().equals("message")) {
                    z2 = true;
                }
            }
            if (fnVarA != null) {
                return fnVarA;
            }
            throw new fh("error while receiving a encrypted message with wrong format");
        }
        fm fmVar2 = new fm();
        String attributeValue7 = xmlPullParser.getAttributeValue("", "id");
        if (attributeValue7 == null) {
            attributeValue7 = "ID_NOT_AVAILABLE";
        }
        fmVar2.k(attributeValue7);
        fmVar2.m(xmlPullParser.getAttributeValue("", "to"));
        fmVar2.n(xmlPullParser.getAttributeValue("", "from"));
        fmVar2.l(xmlPullParser.getAttributeValue("", "chid"));
        fmVar2.a(xmlPullParser.getAttributeValue("", "appid"));
        try {
            attributeValue = xmlPullParser.getAttributeValue("", "transient");
        } catch (Exception unused) {
            attributeValue = null;
        }
        try {
            String attributeValue8 = xmlPullParser.getAttributeValue("", "seq");
            if (!TextUtils.isEmpty(attributeValue8)) {
                fmVar2.b(attributeValue8);
            }
        } catch (Exception unused2) {
        }
        try {
            String attributeValue9 = xmlPullParser.getAttributeValue("", "mseq");
            if (!TextUtils.isEmpty(attributeValue9)) {
                fmVar2.c(attributeValue9);
            }
        } catch (Exception unused3) {
        }
        try {
            String attributeValue10 = xmlPullParser.getAttributeValue("", "fseq");
            if (!TextUtils.isEmpty(attributeValue10)) {
                fmVar2.d(attributeValue10);
            }
        } catch (Exception unused4) {
        }
        try {
            String attributeValue11 = xmlPullParser.getAttributeValue("", "status");
            if (!TextUtils.isEmpty(attributeValue11)) {
                fmVar2.e(attributeValue11);
            }
        } catch (Exception unused5) {
        }
        if (!TextUtils.isEmpty(attributeValue) && attributeValue.equalsIgnoreCase("true")) {
            z = true;
        } else {
            z = false;
        }
        fmVar2.a(z);
        fmVar2.f(xmlPullParser.getAttributeValue("", "type"));
        String strB = b(xmlPullParser);
        if (strB != null && !"".equals(strB.trim())) {
            fmVar2.j(strB);
        } else {
            fn.q();
        }
        while (true) {
            int next2 = xmlPullParser.next();
            if (next2 == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (TextUtils.isEmpty(namespace)) {
                    namespace = "xm";
                }
                if (name.equals("subject")) {
                    b(xmlPullParser);
                    fmVar2.g(m1517a(xmlPullParser));
                } else if (name.equals("body")) {
                    String attributeValue12 = xmlPullParser.getAttributeValue("", "encode");
                    String strM1517a = m1517a(xmlPullParser);
                    if (!TextUtils.isEmpty(attributeValue12)) {
                        fmVar2.a(strM1517a, attributeValue12);
                    } else {
                        fmVar2.h(strM1517a);
                    }
                } else if (name.equals("thread")) {
                    if (strNextText == null) {
                        strNextText = xmlPullParser.nextText();
                    }
                } else if (name.equals("error")) {
                    fmVar2.a(m1516a(xmlPullParser));
                } else {
                    fmVar2.a(a(name, namespace, xmlPullParser));
                }
            } else if (next2 == 3 && xmlPullParser.getName().equals("message")) {
                fmVar2.i(strNextText);
                return fmVar2;
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static fp m1514a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        fp.b bVarValueOf = fp.b.available;
        String attributeValue = xmlPullParser.getAttributeValue("", "type");
        if (attributeValue != null && !attributeValue.equals("")) {
            try {
                bVarValueOf = fp.b.valueOf(attributeValue);
            } catch (IllegalArgumentException unused) {
                System.err.println("Found invalid presence type ".concat(attributeValue));
            }
        }
        fp fpVar = new fp(bVarValueOf);
        fpVar.m(xmlPullParser.getAttributeValue("", "to"));
        fpVar.n(xmlPullParser.getAttributeValue("", "from"));
        fpVar.l(xmlPullParser.getAttributeValue("", "chid"));
        String attributeValue2 = xmlPullParser.getAttributeValue("", "id");
        if (attributeValue2 == null) {
            attributeValue2 = "ID_NOT_AVAILABLE";
        }
        fpVar.k(attributeValue2);
        while (true) {
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (name.equals("status")) {
                    fpVar.a(xmlPullParser.nextText());
                } else if (name.equals("priority")) {
                    try {
                        fpVar.a(Integer.parseInt(xmlPullParser.nextText()));
                    } catch (NumberFormatException unused2) {
                        if (0 != 0) {
                            break;
                        }
                    } catch (IllegalArgumentException unused3) {
                        fpVar.a(0);
                    }
                } else if (name.equals("show")) {
                    String strNextText = xmlPullParser.nextText();
                    try {
                        fpVar.a(fp.a.valueOf(strNextText));
                    } catch (IllegalArgumentException unused4) {
                        System.err.println(O.C("Found invalid presence mode ", strNextText));
                    }
                } else if (name.equals("error")) {
                    fpVar.a(m1516a(xmlPullParser));
                } else {
                    fpVar.a(a(name, namespace, xmlPullParser));
                }
            } else if (next == 3 && xmlPullParser.getName().equals("presence")) {
                break;
            }
        }
        return fpVar;
    }

    public static fl a(XmlPullParser xmlPullParser, ez ezVar) throws XmlPullParserException, IOException {
        String attributeValue = xmlPullParser.getAttributeValue("", "id");
        String attributeValue2 = xmlPullParser.getAttributeValue("", "to");
        String attributeValue3 = xmlPullParser.getAttributeValue("", "from");
        String attributeValue4 = xmlPullParser.getAttributeValue("", "chid");
        fl.a aVarA = fl.a.a(xmlPullParser.getAttributeValue("", "type"));
        HashMap map = new HashMap();
        for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
            String attributeName = xmlPullParser.getAttributeName(i);
            map.put(attributeName, xmlPullParser.getAttributeValue("", attributeName));
        }
        fl flVar = null;
        fr frVarM1516a = null;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 2) {
                String name = xmlPullParser.getName();
                String namespace = xmlPullParser.getNamespace();
                if (name.equals("error")) {
                    frVarM1516a = m1516a(xmlPullParser);
                } else {
                    flVar = new fl();
                    flVar.a(a(name, namespace, xmlPullParser));
                }
            } else if (next == 3 && xmlPullParser.getName().equals("iq")) {
                break;
            }
        }
        if (flVar == null) {
            if (fl.a.a != aVarA && fl.a.b != aVarA) {
                flVar = new fl() { // from class: com.xiaomi.push.fv.2
                    @Override // com.xiaomi.push.fl
                    public String b() {
                        return null;
                    }
                };
            } else {
                fl flVar2 = new fl() { // from class: com.xiaomi.push.fv.1
                    @Override // com.xiaomi.push.fl
                    public String b() {
                        return null;
                    }
                };
                flVar2.k(attributeValue);
                flVar2.m(attributeValue3);
                flVar2.n(attributeValue2);
                flVar2.a(fl.a.d);
                flVar2.l(attributeValue4);
                flVar2.a(new fr(fr.a.e));
                ezVar.a(flVar2);
                com.xiaomi.channel.commonutils.logger.b.d("iq usage error. send packet in packet parser.");
                return null;
            }
        }
        flVar.k(attributeValue);
        flVar.m(attributeValue2);
        flVar.l(attributeValue4);
        flVar.n(attributeValue3);
        flVar.a(aVarA);
        flVar.a(frVarM1516a);
        flVar.a(map);
        return flVar;
    }

    public static fk a(String str, String str2, XmlPullParser xmlPullParser) {
        Object objM1512a = fu.a().m1512a("all", "xm:chat");
        if (objM1512a != null && (objM1512a instanceof com.xiaomi.push.service.i)) {
            return ((com.xiaomi.push.service.i) objM1512a).b(xmlPullParser);
        }
        return null;
    }
}
