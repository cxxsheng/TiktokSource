package com.loc;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class br {
    public static volatile ConcurrentHashMap<String, c> a = new ConcurrentHashMap<>(8);
    public static volatile List<String> b = Collections.synchronizedList(new ArrayList(8));
    public static volatile ConcurrentHashMap<String, b> c = new ConcurrentHashMap<>(8);
    public static Random d = new Random();
    public static ConcurrentHashMap<String, String> e = new ConcurrentHashMap<>(8);
    public static List<cb> f = Collections.synchronizedList(new ArrayList(16));

    public static class a {
        public String a;
        public int b;
        public double c;

        public a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    public static class b {
        public bv a;
        public long b;

        public b() {
        }

        public /* synthetic */ b(byte b) {
            this();
        }
    }

    public static class c {
        public Map<String, List<a>> a;
        public Map<String, String> b;

        public c() {
            this.a = new HashMap(8);
            this.b = new HashMap(8);
        }

        public /* synthetic */ c(byte b) {
            this();
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && c.class == obj.getClass()) {
                c cVar = (c) obj;
                if (this.a.equals(cVar.a) && this.b.equals(cVar.b)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            Map<String, List<a>> map = this.a;
            int iHashCode = map != null ? map.hashCode() : 0;
            Map<String, String> map2 = this.b;
            return iHashCode + (map2 != null ? map2.hashCode() : 0);
        }
    }

    public static synchronized String a(String str, String str2) {
        try {
            try {
                System.currentTimeMillis();
                if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
                    return str;
                }
                Context context = n.c;
                try {
                    if (b == null) {
                        b = Collections.synchronizedList(new ArrayList(8));
                    }
                    if (context != null && !b.contains(str2)) {
                        b.add(str2);
                        String strA = be.a(context, "Yb3Blbl9odHRwX2NvbnRyb2w", str2);
                        if (!TextUtils.isEmpty(strA)) {
                            a(str2, new JSONObject(strA));
                        }
                    }
                } catch (Throwable th) {
                    at.a(th, "hlUtil", "llhl");
                }
                if (a == null || a.size() <= 0) {
                    return str;
                }
                if (!a.containsKey(str2)) {
                    return str;
                }
                c cVar = a.get(str2);
                if (cVar == null) {
                    return str;
                }
                if (a(str, cVar, str2)) {
                    throw new l("服务QPS超限");
                }
                return b(str, cVar, str2);
            } finally {
            }
        } catch (l e2) {
            throw e2;
        } catch (Throwable th2) {
            at.a(th2, "hlUtil", "pcr");
            return str;
        }
    }

    public static void a() {
        try {
            Context context = n.c;
            if (context == null) {
                return;
            }
            cc.a(b(), context);
        } catch (Throwable unused) {
        }
    }

    public static void a(c cVar, JSONObject jSONObject) {
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("block");
            if (jSONArrayOptJSONArray == null) {
                return;
            }
            HashMap map = new HashMap(8);
            byte b2 = 0;
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("api");
                    if (!TextUtils.isEmpty(strOptString)) {
                        if (!strOptString.startsWith("/")) {
                            strOptString = "/".concat(strOptString);
                        }
                        if (strOptString.endsWith("/")) {
                            strOptString = strOptString.substring(0, strOptString.length() - 1);
                        }
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("periods");
                        ArrayList arrayList = new ArrayList();
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i2);
                            if (jSONObjectOptJSONObject2 != null) {
                                a aVar = new a(b2);
                                aVar.a = jSONObjectOptJSONObject2.optString("begin");
                                aVar.b = jSONObjectOptJSONObject2.optInt("duration");
                                aVar.c = jSONObjectOptJSONObject2.optDouble("percent");
                                arrayList.add(aVar);
                            }
                        }
                        map.put(strOptString, arrayList);
                    }
                }
            }
            cVar.a = map;
        } catch (Throwable th) {
            at.a(th, "hlUtil", "pbr");
        }
    }

    public static synchronized void a(x xVar, JSONObject jSONObject) {
        if (xVar == null) {
            return;
        }
        try {
            String strA = xVar.a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            if (jSONObject == null) {
                a(strA);
            }
            if (!n.a(jSONObject.optString("able", null), false)) {
                a(strA);
            } else {
                be.a(n.c, "Yb3Blbl9odHRwX2NvbnRyb2w", strA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                a(strA, jSONObject);
            }
        } catch (Throwable th) {
            at.a(th, "hlUtil", "par");
        }
    }

    public static synchronized void a(String str) {
        try {
            if (a.containsKey(str)) {
                a.remove(str);
            }
            SharedPreferences.Editor editorA = be.a(n.c, "Yb3Blbl9odHRwX2NvbnRyb2w");
            be.a(editorA, str);
            be.a(editorA);
        } catch (Throwable th) {
            at.a(th, "hlUtil", "rc");
        }
    }

    public static void a(String str, c cVar) {
        try {
            if (a == null) {
                a = new ConcurrentHashMap<>(8);
            }
            a.put(str, cVar);
        } catch (Throwable th) {
            at.a(th, "hlUtil", "ucr");
        }
    }

    public static void a(String str, String str2, String str3) {
        try {
            Context context = n.c;
            if (context == null || TextUtils.isEmpty(str)) {
                return;
            }
            if (e == null) {
                e = new ConcurrentHashMap<>(8);
            }
            synchronized (e) {
                if (e.containsKey(str2)) {
                    return;
                }
                e.put(str2, str3);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("timestamp", System.currentTimeMillis());
                jSONObject.put("type", ah.j);
                jSONObject.put("name", str);
                jSONObject.put("version", ah.a(str));
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append("#");
                sb.append(str3);
                jSONObject.put("hostname", StringBuilderCache.release(sb));
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                if (TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
                    return;
                }
                cb cbVar = new cb(context, "core", "2.0", "O005");
                cbVar.a(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                cc.a(cbVar, context);
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(String str, JSONObject jSONObject) {
        try {
            c cVar = new c((byte) 0);
            a(cVar, jSONObject);
            b(cVar, jSONObject);
            if (cVar.b == null && cVar.a == null) {
                a(str);
            } else {
                a(str, cVar);
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(URL url, bv bvVar) {
        List<String> list;
        try {
            if (c == null) {
                c = new ConcurrentHashMap<>(8);
            }
            Map<String, List<String>> map = bvVar.b;
            if (map == null || !map.containsKey("nb") || (list = bvVar.b.get("nb")) == null || list.size() <= 0) {
                return;
            }
            byte b2 = 0;
            String[] strArrSplit = list.get(0).split("#");
            if (strArrSplit.length < 2) {
                return;
            }
            int i = Integer.parseInt(strArrSplit[0]);
            long j = Integer.parseInt(strArrSplit[1]);
            b bVar = new b(b2);
            bVar.a = bvVar;
            if (j <= 0) {
                j = 30;
            }
            bVar.b = SystemClock.elapsedRealtime() + (j * 1000);
            if (i == 1) {
                c.put("app", bVar);
            } else {
                if (i != 2 || url == null) {
                    return;
                }
                c.put(url.getPath(), bVar);
            }
        } catch (Throwable unused) {
        }
    }

    public static void a(boolean z, String str) {
        try {
            Context context = n.c;
            if (context == null || TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("timestamp", Long.valueOf(System.currentTimeMillis()));
            jSONObject.put("type", z ? ah.g : ah.f);
            jSONObject.put("name", str);
            jSONObject.put("version", ah.a(str));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            cb cbVar = new cb(context, "core", "2.0", "O005");
            cbVar.a(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            cc.a(cbVar, context);
        } catch (Throwable unused) {
        }
    }

    public static void a(boolean z, String str, String str2, int i) {
        String str3;
        Integer num;
        try {
            Context context = n.c;
            if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("timestamp", System.currentTimeMillis());
            String strA = ah.a(str);
            if (z) {
                str3 = "type";
                num = ah.i;
            } else {
                str3 = "type";
                num = ah.h;
            }
            jSONObject.put(str3, num);
            jSONObject.put("name", str);
            jSONObject.put("version", strA);
            jSONObject.put("uri", Uri.parse(str2).getPath());
            jSONObject.put("blockLevel", i);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            if (TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
                return;
            }
            cb cbVar = new cb(context, "core", "2.0", "O005");
            cbVar.a(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            if (f == null) {
                f = Collections.synchronizedList(new ArrayList(16));
            }
            synchronized (f) {
                f.add(cbVar);
                if (f.size() >= 15) {
                    a();
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean a(a aVar) {
        if (aVar == null || aVar.c == 1.0d) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(aVar.a) && aVar.b > 0) {
            long timeInMillis = jCurrentTimeMillis - y.a(aVar.a, "HH:mm:ss").getTimeInMillis();
            if (timeInMillis > 0 && timeInMillis < aVar.b * 1000) {
                if (aVar.c == 0.0d) {
                    return true;
                }
                if (d == null) {
                    d = new Random();
                }
                d.setSeed(UUID.randomUUID().hashCode() + jCurrentTimeMillis);
                if (d.nextDouble() > aVar.c) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean a(String str, c cVar, String str2) {
        Map<String, List<a>> map;
        try {
            map = cVar.a;
        } catch (Throwable th) {
            at.a(th, "hlUtil", "inb");
        }
        if (map == null || map.size() <= 0) {
            return false;
        }
        if (map.containsKey("*")) {
            Iterator<Map.Entry<String, List<a>>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                if (a(it.next().getValue())) {
                    a(false, str2, str, 1);
                    return true;
                }
            }
        } else {
            String path = Uri.parse(str).getPath();
            if (map.containsKey(path) && a(map.get(path))) {
                a(false, str2, str, 2);
                return true;
            }
        }
        return false;
    }

    public static boolean a(List<a> list) {
        if (list != null && list.size() > 0) {
            Iterator<a> it = list.iterator();
            while (it.hasNext()) {
                if (a(it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static bv b(String str, String str2) {
        Uri uri;
        String path = "app";
        if (c == null) {
            return null;
        }
        if (!c.containsKey("app")) {
            if (!TextUtils.isEmpty(str) && (uri = Uri.parse(str)) != null) {
                path = uri.getPath();
                if (c.containsKey(path)) {
                    b bVar = c.get(path);
                    if (SystemClock.elapsedRealtime() <= bVar.b) {
                        bv bvVar = bVar.a;
                        if (bvVar != null) {
                            bvVar.e = false;
                        }
                        a(true, str2, str, 2);
                        return bvVar;
                    }
                }
            }
            return null;
        }
        b bVar2 = c.get("app");
        if (SystemClock.elapsedRealtime() <= bVar2.b) {
            bv bvVar2 = bVar2.a;
            if (bvVar2 != null) {
                bvVar2.e = false;
            }
            a(true, str2, str, 1);
            return bvVar2;
        }
        c.remove(path);
        return null;
    }

    public static String b(String str, c cVar, String str2) {
        Map<String, String> map;
        try {
            map = cVar.b;
        } catch (Throwable th) {
            at.a(th, "hlUtil", "pdr");
        }
        if (map == null || map.size() <= 0) {
            return str;
        }
        Uri uri = Uri.parse(str);
        String authority = uri.getAuthority();
        if (map.containsKey(authority)) {
            String str3 = map.get(authority);
            str = uri.buildUpon().authority(str3).toString();
            a(str2, authority, str3);
            return str;
        }
        return str;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:17:0x0024
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    public static java.util.List<com.loc.cb> b() {
        /*
            r3 = 0
            java.util.List<com.loc.cb> r2 = com.loc.br.f     // Catch: java.lang.Throwable -> L28
            monitor-enter(r2)     // Catch: java.lang.Throwable -> L28
            java.util.List<com.loc.cb> r0 = com.loc.br.f     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L1e
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L20
            if (r0 <= 0) goto L1e
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L20
            r1.<init>()     // Catch: java.lang.Throwable -> L20
            java.util.List<com.loc.cb> r0 = com.loc.br.f     // Catch: java.lang.Throwable -> L24
            r1.addAll(r0)     // Catch: java.lang.Throwable -> L24
            java.util.List<com.loc.cb> r0 = com.loc.br.f     // Catch: java.lang.Throwable -> L24
            r0.clear()     // Catch: java.lang.Throwable -> L24
            r3 = r1
        L1e:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L20
            return r3
        L20:
            r0 = move-exception
            r1 = r3
        L22:
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L24
            goto L26
        L24:
            r0 = move-exception
            goto L22
        L26:
            throw r0     // Catch: java.lang.Throwable -> L27
        L27:
            return r1
        L28:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.br.b():java.util.List");
    }

    public static void b(c cVar, JSONObject jSONObject) {
        JSONArray jSONArrayNames;
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("domainMap");
            if (jSONObjectOptJSONObject == null || (jSONArrayNames = jSONObjectOptJSONObject.names()) == null) {
                return;
            }
            HashMap map = new HashMap(8);
            int length = jSONArrayNames.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayNames.optString(i);
                map.put(strOptString, jSONObjectOptJSONObject.optString(strOptString));
            }
            cVar.b = map;
        } catch (Throwable th) {
            at.a(th, "hlUtil", "pdr");
        }
    }
}
