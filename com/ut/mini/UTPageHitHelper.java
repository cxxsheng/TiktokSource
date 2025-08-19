package com.ut.mini;

import android.app.Activity;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.alibaba.a.b.d.i;
import com.bytedance.memoryx.StringBuilderCache;
import com.ut.mini.base.UTMIVariables;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* loaded from: classes41.dex */
public class UTPageHitHelper {
    public static UTPageHitHelper a = new UTPageHitHelper();

    /* renamed from: O, reason: collision with root package name */
    public boolean f14199O;
    public Map<String, String> z = new HashMap();
    public Map<String, UTPageEventObject> A = new HashMap();
    public String ag = null;
    public Map<String, String> B = new HashMap();
    public String ah = null;

    /* renamed from: a, reason: collision with other field name */
    public Queue<UTPageEventObject> f94a = new LinkedList();
    public Map<Object, String> C = new HashMap();

    public static class UTPageEventObject {
        public Map<String, String> z = new HashMap();
        public long A = 0;
        public Uri a = null;
        public String ai = null;
        public String aj = null;

        /* renamed from: a, reason: collision with other field name */
        public UTPageStatus f95a = null;
        public boolean P = false;
        public boolean Q = false;
        public boolean R = false;
        public String ak = null;

        public String getCacheKey() {
            return this.ak;
        }

        public String getPageName() {
            return this.ai;
        }

        public Map<String, String> getPageProperties() {
            return this.z;
        }

        public UTPageStatus getPageStatus() {
            return this.f95a;
        }

        public long getPageStayTimstamp() {
            return this.A;
        }

        public Uri getPageUrl() {
            return this.a;
        }

        public String getRefPage() {
            return this.aj;
        }

        public boolean isH5Called() {
            return this.R;
        }

        public boolean isPageAppearCalled() {
            return this.P;
        }

        public boolean isSkipPage() {
            return this.Q;
        }

        public void resetPropertiesWithoutSkipFlagAndH5Flag() {
            this.z = new HashMap();
            this.A = 0L;
            this.a = null;
            this.ai = null;
            this.aj = null;
            UTPageStatus uTPageStatus = this.f95a;
            if (uTPageStatus == null || uTPageStatus != UTPageStatus.UT_H5_IN_WebView) {
                this.f95a = null;
            }
            this.P = false;
            this.R = false;
        }

        public void setCacheKey(String str) {
            this.ak = str;
        }

        public void setH5Called() {
            this.R = true;
        }

        public void setPageAppearCalled() {
            this.P = true;
        }

        public void setPageName(String str) {
            this.ai = str;
        }

        public void setPageProperties(Map<String, String> map) {
            this.z = map;
        }

        public void setPageStatus(UTPageStatus uTPageStatus) {
            this.f95a = uTPageStatus;
        }

        public void setPageStayTimstamp(long j) {
            this.A = j;
        }

        public void setPageUrl(Uri uri) {
            this.a = uri;
        }

        public void setRefPage(String str) {
            this.aj = str;
        }

        public void setToSkipPage() {
            this.Q = true;
        }
    }

    private synchronized UTPageEventObject a(Object obj) {
        String strM1103a = m1103a(obj);
        if (this.A.containsKey(strM1103a)) {
            return this.A.get(strM1103a);
        }
        UTPageEventObject uTPageEventObject = new UTPageEventObject();
        this.A.put(strM1103a, uTPageEventObject);
        uTPageEventObject.setCacheKey(strM1103a);
        return uTPageEventObject;
    }

    public static String a(Uri uri) {
        List<String> queryParameters;
        if (uri == null || (queryParameters = uri.getQueryParameters("ttid")) == null) {
            return null;
        }
        for (String str : queryParameters) {
            if (!str.contains("@") && !str.contains("%40")) {
                return str;
            }
        }
        return null;
    }

    /* renamed from: a, reason: collision with other method in class */
    private String m1103a(Object obj) {
        String simpleName = obj instanceof String ? (String) obj : obj.getClass().getSimpleName();
        int iHashCode = obj.hashCode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(simpleName);
        sb.append(iHashCode);
        return StringBuilderCache.release(sb);
    }

    private synchronized void a(String str, UTPageEventObject uTPageEventObject) {
        this.A.put(str, uTPageEventObject);
    }

    public static String b(Object obj) {
        String simpleName = obj.getClass().getSimpleName();
        return simpleName.toLowerCase().endsWith("activity") ? simpleName.substring(0, simpleName.length() - 8) : simpleName;
    }

    private synchronized void b(UTPageEventObject uTPageEventObject) {
        if (this.A.containsKey(uTPageEventObject.getCacheKey())) {
            this.A.remove(uTPageEventObject.getCacheKey());
        }
    }

    /* renamed from: b, reason: collision with other method in class */
    private synchronized void m1104b(Object obj) {
        String strM1103a = m1103a(obj);
        if (this.A.containsKey(strM1103a)) {
            this.A.remove(strM1103a);
        }
    }

    public static UTPageHitHelper getInstance() {
        return a;
    }

    public synchronized void a(UTPageEventObject uTPageEventObject) {
        uTPageEventObject.resetPropertiesWithoutSkipFlagAndH5Flag();
        if (!this.f94a.contains(uTPageEventObject)) {
            this.f94a.add(uTPageEventObject);
        }
        if (this.f94a.size() > 200) {
            int i = 0;
            do {
                UTPageEventObject uTPageEventObjectPoll = this.f94a.poll();
                if (uTPageEventObjectPoll != null && this.A.containsKey(uTPageEventObjectPoll.getCacheKey())) {
                    this.A.remove(uTPageEventObjectPoll.getCacheKey());
                }
                i++;
            } while (i < 100);
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized void m1105a(Object obj) {
        if (obj != null) {
            UTPageEventObject uTPageEventObjectA = a(obj);
            if (uTPageEventObjectA.getPageStatus() != null) {
                uTPageEventObjectA.setH5Called();
            }
        }
    }

    public synchronized void a(Object obj, String str, boolean z) {
        if (obj != null) {
            String strM1103a = m1103a(obj);
            if (strM1103a != null && strM1103a.equals(this.ag)) {
                return;
            }
            if (this.ag != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Last page requires leave(");
                sb.append(this.ag);
                sb.append(").");
                i.a("lost 2001", StringBuilderCache.release(sb));
            }
            UTPageEventObject uTPageEventObjectA = a(obj);
            if (!z && uTPageEventObjectA.isSkipPage()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("page name:");
                sb2.append(obj.getClass().getSimpleName());
                i.a("skip page[pageAppear]", StringBuilderCache.release(sb2));
                return;
            }
            String h5Url = UTMIVariables.getInstance().getH5Url();
            if (h5Url != null) {
                try {
                    this.z.put("spm", Uri.parse(h5Url).getQueryParameter("spm"));
                } catch (Throwable th) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                UTMIVariables.getInstance().setH5Url(null);
            }
            String strB = b(obj);
            if (TextUtils.isEmpty(str)) {
                str = strB;
            }
            if (!TextUtils.isEmpty(uTPageEventObjectA.getPageName())) {
                str = uTPageEventObjectA.getPageName();
            }
            this.ah = str;
            uTPageEventObjectA.setPageName(str);
            uTPageEventObjectA.setPageStayTimstamp(SystemClock.elapsedRealtime());
            uTPageEventObjectA.setRefPage(UTMIVariables.getInstance().getRefPage());
            uTPageEventObjectA.setPageAppearCalled();
            if (this.B != null) {
                Map<String, String> pageProperties = uTPageEventObjectA.getPageProperties();
                if (pageProperties == null) {
                    uTPageEventObjectA.setPageProperties(this.B);
                } else {
                    HashMap map = new HashMap();
                    map.putAll(pageProperties);
                    map.putAll(this.B);
                    uTPageEventObjectA.setPageProperties(map);
                }
            }
            this.B = null;
            this.ag = m1103a(obj);
            b(uTPageEventObjectA);
            a(m1103a(obj), uTPageEventObjectA);
        } else {
            i.a("pageAppear", "The page object should not be null");
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized boolean m1106a(Object obj) {
        if (obj != null) {
            UTPageEventObject uTPageEventObjectA = a(obj);
            if (uTPageEventObjectA.getPageStatus() != null) {
                if (uTPageEventObjectA.getPageStatus() == UTPageStatus.UT_H5_IN_WebView) {
                    return true;
                }
            }
        }
        return false;
    }

    public synchronized Map<String, String> c() {
        Map<String, String> map = this.B;
        if (map == null || map.size() <= 0) {
            return null;
        }
        HashMap map2 = new HashMap();
        map2.putAll(this.B);
        this.B.clear();
        return map2;
    }

    public String getCurrentPageName() {
        return this.ah;
    }

    public synchronized void pageAppear(Object obj) {
        a(obj, null, false);
    }

    public synchronized void pageAppear(Object obj, String str) {
        a(obj, str, false);
    }

    public void pageAppearByAuto(Activity activity) {
        if (this.f14199O) {
            return;
        }
        pageAppear(activity);
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0104 A[Catch: all -> 0x012f, TryCatch #2 {all -> 0x012f, blocks: (B:52:0x00b4, B:54:0x00c5, B:57:0x00de, B:59:0x00e4, B:61:0x00ec, B:72:0x0124, B:63:0x00f8, B:65:0x0104, B:66:0x0109, B:68:0x0113, B:69:0x011a, B:71:0x0120, B:56:0x00db), top: B:100:0x00b4, outer: #0, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0113 A[Catch: all -> 0x012f, TryCatch #2 {all -> 0x012f, blocks: (B:52:0x00b4, B:54:0x00c5, B:57:0x00de, B:59:0x00e4, B:61:0x00ec, B:72:0x0124, B:63:0x00f8, B:65:0x0104, B:66:0x0109, B:68:0x0113, B:69:0x011a, B:71:0x0120, B:56:0x00db), top: B:100:0x00b4, outer: #0, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0120 A[Catch: all -> 0x012f, TryCatch #2 {all -> 0x012f, blocks: (B:52:0x00b4, B:54:0x00c5, B:57:0x00de, B:59:0x00e4, B:61:0x00ec, B:72:0x0124, B:63:0x00f8, B:65:0x0104, B:66:0x0109, B:68:0x0113, B:69:0x011a, B:71:0x0120, B:56:0x00db), top: B:100:0x00b4, outer: #0, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x019a A[Catch: all -> 0x01b0, TryCatch #0 {, blocks: (B:4:0x0003, B:8:0x0009, B:10:0x0013, B:12:0x0019, B:14:0x0021, B:16:0x0027, B:19:0x002c, B:21:0x003b, B:23:0x003f, B:25:0x0048, B:26:0x0056, B:28:0x0060, B:31:0x0068, B:33:0x006c, B:34:0x0071, B:36:0x0077, B:37:0x007e, B:39:0x0082, B:42:0x0090, B:44:0x0096, B:46:0x009c, B:47:0x00a3, B:50:0x00ae, B:79:0x0158, B:77:0x0151, B:82:0x017f, B:84:0x018c, B:86:0x0192, B:90:0x01a3, B:89:0x019d, B:88:0x019a, B:81:0x0178, B:78:0x0155, B:75:0x0131, B:91:0x01a7, B:52:0x00b4, B:54:0x00c5, B:57:0x00de, B:59:0x00e4, B:61:0x00ec, B:72:0x0124, B:63:0x00f8, B:65:0x0104, B:66:0x0109, B:68:0x0113, B:69:0x011a, B:71:0x0120, B:56:0x00db), top: B:97:0x0001, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void pageDisAppear(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ut.mini.UTPageHitHelper.pageDisAppear(java.lang.Object):void");
    }

    public void pageDisAppearByAuto(Activity activity) {
        if (this.f14199O) {
            return;
        }
        pageDisAppear(activity);
    }

    public synchronized void skipPage(Object obj) {
        if (obj == null) {
            return;
        }
        a(obj).setToSkipPage();
    }

    public synchronized void turnOffAutoPageTrack() {
        this.f14199O = true;
    }

    public synchronized void updateNextPageProperties(Map<String, String> map) {
        if (map != null) {
            HashMap map2 = new HashMap();
            map2.putAll(map);
            this.B = map2;
        }
    }

    public synchronized void updatePageName(Object obj, String str) {
        if (obj != null) {
            if (!TextUtils.isEmpty(str)) {
                a(obj).setPageName(str);
                this.ah = str;
            }
        }
    }

    public synchronized void updatePageProperties(Object obj, Map<String, String> map) {
        if (obj != null && map != null) {
            if (map.size() != 0) {
                HashMap map2 = new HashMap();
                map2.putAll(map);
                UTPageEventObject uTPageEventObjectA = a(obj);
                Map<String, String> pageProperties = uTPageEventObjectA.getPageProperties();
                if (pageProperties == null) {
                    uTPageEventObjectA.setPageProperties(map2);
                } else {
                    HashMap map3 = new HashMap();
                    map3.putAll(pageProperties);
                    map3.putAll(map2);
                    uTPageEventObjectA.setPageProperties(map3);
                }
                return;
            }
        }
        i.a("updatePageProperties", "failed to update project, parameters should not be null and the map should not be empty");
    }

    public synchronized void updatePageProperties(Map<String, String> map) {
        if (map != null) {
            this.z.putAll(map);
        }
    }

    public synchronized void updatePageStatus(Object obj, UTPageStatus uTPageStatus) {
        if (obj == null || uTPageStatus == null) {
            return;
        }
        a(obj).setPageStatus(uTPageStatus);
    }

    public synchronized void updatePageUrl(Object obj, Uri uri) {
        if (obj == null || uri == null) {
            return;
        }
        a(obj).setPageUrl(uri);
    }
}
