package com.xiaomi.push;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserFactory;

/* loaded from: classes3.dex */
public class fu {
    public static fu a;

    /* renamed from: a, reason: collision with other field name */
    public Map<String, Object> f573a = new ConcurrentHashMap();
    public Map<String, Object> b = new ConcurrentHashMap();

    public fu() throws Throwable {
        m1513a();
    }

    public static synchronized fu a() {
        if (a == null) {
            a = new fu();
        }
        return a;
    }

    /* renamed from: a, reason: collision with other method in class */
    private ClassLoader[] m1511a() {
        int i = 0;
        ClassLoader[] classLoaderArr = {fu.class.getClassLoader(), ThreadMethodProxy.currentThread().getContextClassLoader()};
        ArrayList arrayList = new ArrayList();
        do {
            ClassLoader classLoader = classLoaderArr[i];
            if (classLoader != null) {
                arrayList.add(classLoader);
            }
            i++;
        } while (i < 2);
        return (ClassLoader[]) arrayList.toArray(new ClassLoader[arrayList.size()]);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1513a() throws Throwable {
        InputStream inputStreamOpenStream;
        try {
            for (ClassLoader classLoader : m1511a()) {
                Enumeration<URL> resources = classLoader.getResources("META-INF/smack.providers");
                while (resources.hasMoreElements()) {
                    try {
                        inputStreamOpenStream = resources.nextElement().openStream();
                        try {
                            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                            xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
                            xmlPullParserNewPullParser.setInput(inputStreamOpenStream, "UTF-8");
                            int eventType = xmlPullParserNewPullParser.getEventType();
                            do {
                                if (eventType == 2) {
                                    if (xmlPullParserNewPullParser.getName().equals("iqProvider")) {
                                        xmlPullParserNewPullParser.next();
                                        xmlPullParserNewPullParser.next();
                                        String strNextText = xmlPullParserNewPullParser.nextText();
                                        xmlPullParserNewPullParser.next();
                                        xmlPullParserNewPullParser.next();
                                        String strNextText2 = xmlPullParserNewPullParser.nextText();
                                        xmlPullParserNewPullParser.next();
                                        xmlPullParserNewPullParser.next();
                                        String strNextText3 = xmlPullParserNewPullParser.nextText();
                                        String strA = a(strNextText, strNextText2);
                                        if (!this.b.containsKey(strA)) {
                                            try {
                                                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strNextText3);
                                                if (fs.class.isAssignableFrom(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName)) {
                                                    this.b.put(strA, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.newInstance());
                                                } else if (fl.class.isAssignableFrom(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName)) {
                                                    this.b.put(strA, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
                                                }
                                            } catch (ClassNotFoundException e) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                            }
                                        }
                                    } else if (xmlPullParserNewPullParser.getName().equals("extensionProvider")) {
                                        xmlPullParserNewPullParser.next();
                                        xmlPullParserNewPullParser.next();
                                        String strNextText4 = xmlPullParserNewPullParser.nextText();
                                        xmlPullParserNewPullParser.next();
                                        xmlPullParserNewPullParser.next();
                                        String strNextText5 = xmlPullParserNewPullParser.nextText();
                                        xmlPullParserNewPullParser.next();
                                        xmlPullParserNewPullParser.next();
                                        String strNextText6 = xmlPullParserNewPullParser.nextText();
                                        String strA2 = a(strNextText4, strNextText5);
                                        if (!this.f573a.containsKey(strA2)) {
                                            try {
                                                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strNextText6);
                                                if (ft.class.isAssignableFrom(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2)) {
                                                    this.f573a.put(strA2, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.newInstance());
                                                } else if (fo.class.isAssignableFrom(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2)) {
                                                    this.f573a.put(strA2, clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2);
                                                }
                                            } catch (ClassNotFoundException e2) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                            }
                                        }
                                    }
                                }
                                eventType = xmlPullParserNewPullParser.next();
                            } while (eventType != 1);
                            inputStreamOpenStream.close();
                        } catch (Throwable th) {
                            th = th;
                            try {
                                inputStreamOpenStream.close();
                            } catch (Exception unused) {
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStreamOpenStream = null;
                    }
                }
            }
        } catch (Exception e3) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public Object m1512a(String str, String str2) {
        return this.f573a.get(a(str, str2));
    }

    private String a(String str, String str2) {
        StringBuilder sb = new StringBuilder("<");
        sb.append(str);
        sb.append("/>");
        if (str != null) {
            sb.append("<");
            sb.append(str2);
            sb.append("/>");
        }
        return sb.toString();
    }

    public void a(String str, String str2, Object obj) {
        if (!(obj instanceof ft) && !(obj instanceof Class)) {
            throw new IllegalArgumentException("Provider must be a PacketExtensionProvider or a Class instance.");
        }
        this.f573a.put(a(str, str2), obj);
    }
}
