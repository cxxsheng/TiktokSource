package com.loc;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.cast.linkcommon.cybergarage.upnp.UPnP;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.mark.proxy.DeviceInfoProxy;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.loc.bs;
import com.loc.bu;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class n {
    public static volatile boolean D = false;
    public static int a = -1;
    public static String b = "";
    public static Context c = null;
    public static String k = "6";
    public static String l = "4";

    /* renamed from: m, reason: collision with root package name */
    public static String f8271m = "9";
    public static String n = "8";
    public static volatile boolean o = true;
    public static Vector<e> p = new Vector<>();
    public static Map<String, Integer> q = new HashMap();
    public static String r = null;
    public static long s = 0;
    public static volatile boolean d = false;

    /* renamed from: t, reason: collision with root package name */
    public static volatile ConcurrentHashMap<String, g> f8272t = new ConcurrentHashMap<>(8);
    public static volatile ConcurrentHashMap<String, Long> u = new ConcurrentHashMap<>(8);
    public static volatile ConcurrentHashMap<String, d> v = new ConcurrentHashMap<>(8);
    public static boolean w = false;
    public static boolean x = false;
    public static int e = 5000;
    public static boolean f = true;
    public static boolean g = false;
    public static int y = 3;
    public static boolean h = true;
    public static boolean i = false;
    public static int z = 3;
    public static boolean j = false;
    public static ConcurrentHashMap<String, Boolean> A = new ConcurrentHashMap<>();
    public static ConcurrentHashMap<String, Boolean> B = new ConcurrentHashMap<>();
    public static ArrayList<bs.a> C = new ArrayList<>();
    public static Queue<bs.c> E = new LinkedList();

    public interface a {
        void a(b bVar);
    }

    public static class b {
        public JSONObject a;
        public JSONObject b;
        public String c;
        public int d = -1;
        public long e;
        public JSONObject f;
        public a g;
        public C0169b h;
        public boolean i;

        public static class a {
            public boolean a;
            public boolean b;
            public JSONObject c;
        }

        /* renamed from: com.loc.n$b$b, reason: collision with other inner class name */
        public static class C0169b {
            public boolean a;
        }
    }

    public static class c extends bq {
        public String d;
        public Map<String, String> e;
        public String f;
        public String g;
        public String h;

        public c(Context context, x xVar, String str, String str2, String str3, String str4) {
            super(context, xVar);
            this.d = str;
            this.f = str2;
            this.g = str3;
            this.h = str4;
            a(bu.c.HTTPS);
            a(bu.a.FIX);
        }

        public static String a(String str, String str2) {
            try {
                return !TextUtils.isEmpty(str2) ? Uri.parse(str).buildUpon().encodedAuthority(str2).build().toString() : str;
            } catch (Throwable unused) {
                return str;
            }
        }

        @Override // com.loc.bu
        public final Map<String, String> a() {
            if (TextUtils.isEmpty(this.h)) {
                return null;
            }
            HashMap map = new HashMap();
            map.put("host", this.h);
            return map;
        }

        @Override // com.loc.bq
        public final byte[] a_() {
            return null;
        }

        @Override // com.loc.bu
        public final String b() {
            return a("https://restsdk.amap.com/v3/iasdkauth", this.f);
        }

        @Override // com.loc.bq
        public final byte[] b_() {
            String strP = p.p(((bq) this).a);
            if (!TextUtils.isEmpty(strP)) {
                StringBuilder sb = new StringBuilder(strP);
                sb.reverse();
                strP = t.a(sb.toString());
            }
            HashMap map = new HashMap();
            map.put("authkey", TextUtils.isEmpty(this.d) ? "" : this.d);
            map.put("plattype", "android");
            map.put("ccver", ProfileManager.VERSION);
            map.put("product", ((bq) this).b.a());
            map.put("version", ((bq) this).b.b());
            map.put("output", "json");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(Build.VERSION.SDK_INT);
            map.put("androidversion", StringBuilderCache.release(sb2));
            map.put("deviceId", strP);
            map.put("manufacture", Build.MANUFACTURER);
            Map<String, String> map2 = this.e;
            if (map2 != null && !map2.isEmpty()) {
                map.putAll(this.e);
            }
            map.put("abitype", y.a(((bq) this).a));
            map.put("ext", ((bq) this).b.d());
            return y.a(y.a(map));
        }

        @Override // com.loc.s, com.loc.bu
        public final String c() {
            return a("https://dualstack-arestapi.amap.com/v3/iasdkauth", this.g);
        }

        @Override // com.loc.bq
        public final String f() {
            return UPnP.VERSION;
        }

        @Override // com.loc.bu
        public final String g() {
            return !TextUtils.isEmpty(this.h) ? this.h : super.g();
        }
    }

    public static class d {
        public x a;
        public String b;
        public a c;

        public d() {
        }

        public /* synthetic */ d(byte b) {
            this();
        }
    }

    /* loaded from: classes37.dex */
    public static class e {
        public String a;
        public String b;
        public AtomicInteger c;

        public e(String str, String str2, int i) {
            this.a = str;
            this.b = str2;
            this.c = new AtomicInteger(i);
        }

        public static e b(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new e(jSONObject.optString("a"), jSONObject.optString("f"), jSONObject.optInt("h"));
            } catch (Throwable unused) {
                return null;
            }
        }

        public final int a() {
            AtomicInteger atomicInteger = this.c;
            if (atomicInteger == null) {
                return 0;
            }
            return atomicInteger.get();
        }

        public final void a(String str) {
            this.b = str;
        }

        public final String b() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("a", this.a);
                jSONObject.put("f", this.b);
                jSONObject.put("h", this.c.get());
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } catch (Throwable unused) {
                return "";
            }
        }
    }

    public static class f {
        public static boolean a = true;
        public static boolean b = false;
        public static boolean c = true;
        public static int d;
        public static boolean e;
        public static int f;
    }

    public static class g {
        public long a;
        public String b;

        public g(Long l, String str) {
            this.b = "";
            this.a = l.longValue();
            this.b = str;
        }
    }

    public static long a(List<String> list) {
        if (list == null) {
            return 0L;
        }
        try {
            if (list.size() <= 0) {
                return 0L;
            }
            String str = list.get(0);
            if (TextUtils.isEmpty(str)) {
                return 0L;
            }
            return Long.valueOf(str).longValue();
        } catch (Exception e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return 0L;
        }
    }

    public static b a(Context context, x xVar, String str, String str2, String str3, String str4) {
        return b(context, xVar, str, str2, str3, str4);
    }

    public static synchronized e a(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            for (int i2 = 0; i2 < p.size(); i2++) {
                e eVar = p.get(i2);
                if (eVar != null && str.equals(eVar.a)) {
                    return eVar;
                }
            }
        }
        if (context == null) {
            return null;
        }
        e eVarB = e.b(be.b(context, str2, str, ""));
        String strA = y.a(System.currentTimeMillis(), "yyyyMMdd");
        if (eVarB == null) {
            eVarB = new e(str, strA, 0);
        }
        if (!strA.equals(eVarB.b)) {
            eVarB.a(strA);
            eVarB.c.set(0);
        }
        p.add(eVarB);
        return eVarB;
    }

    public static String a(String str) {
        d dVar;
        if (!v.containsKey(str) || (dVar = v.get(str)) == null) {
            return null;
        }
        return dVar.b;
    }

    public static void a(Context context) {
        if (context != null) {
            c = context.getApplicationContext();
        }
    }

    public static void a(Context context, x xVar, String str) {
        HashMap map = new HashMap();
        map.put("amap_sdk_auth_fail", ProfileManager.VERSION);
        map.put("amap_sdk_auth_fail_type", str);
        map.put("amap_sdk_name", xVar.a());
        map.put("amap_sdk_version", xVar.c());
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map));
        if (TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
            return;
        }
        try {
            cb cbVar = new cb(context, "core", "2.0", "O001");
            cbVar.a(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            cc.a(cbVar, context);
        } catch (l unused) {
        }
    }

    public static synchronized void a(Context context, x xVar, String str, a aVar) {
        if (context == null || xVar == null) {
            return;
        }
        try {
            if (c == null) {
                c = context.getApplicationContext();
            }
            String strA = xVar.a();
            if (TextUtils.isEmpty(strA)) {
                return;
            }
            a(xVar);
            if (v == null) {
                v = new ConcurrentHashMap<>(8);
            }
            if (u == null) {
                u = new ConcurrentHashMap<>(8);
            }
            if (f8272t == null) {
                f8272t = new ConcurrentHashMap<>(8);
            }
            if (!v.containsKey(strA)) {
                d dVar = new d((byte) 0);
                dVar.a = xVar;
                dVar.b = str;
                dVar.c = aVar;
                v.put(strA, dVar);
                long jA = be.a(c, "open_common", strA, 0L);
                Context context2 = c;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strA);
                sb.append("lct-info");
                f8272t.put(strA, new g(Long.valueOf(jA), be.b(context2, "open_common", StringBuilderCache.release(sb), "")));
                d(c);
                e(c);
            }
        } catch (Throwable th) {
            at.a(th, "at", "rglc");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x02dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x029f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0287 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:150:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(android.content.Context r19, com.loc.x r20, java.lang.String r21, com.loc.n.b r22, org.json.JSONObject r23) {
        /*
            Method dump skipped, instructions count: 785
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.n.a(android.content.Context, com.loc.x, java.lang.String, com.loc.n$b, org.json.JSONObject):void");
    }

    public static void a(Context context, x xVar, Throwable th) {
        a(context, xVar, th.getMessage());
    }

    public static void a(Context context, String str) {
        m.a(context, str);
    }

    public static void a(Context context, String str, String str2, e eVar) {
        if (eVar == null || TextUtils.isEmpty(eVar.a)) {
            return;
        }
        String strB = eVar.b();
        if (TextUtils.isEmpty(strB) || context == null) {
            return;
        }
        SharedPreferences.Editor editorA = be.a(context, str2);
        editorA.putString(str, strB);
        be.a(editorA);
    }

    public static void a(bs.c cVar) {
        if (cVar == null || c == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("serverip", cVar.c);
        map.put("hostname", cVar.e);
        map.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, cVar.d);
        map.put("csid", cVar.a);
        map.put("degrade", String.valueOf(cVar.b.a()));
        map.put("errorcode", String.valueOf(cVar.f8225m));
        map.put("errorsubcode", String.valueOf(cVar.n));
        map.put("connecttime", String.valueOf(cVar.h));
        map.put("writetime", String.valueOf(cVar.i));
        map.put("readtime", String.valueOf(cVar.j));
        map.put("datasize", String.valueOf(cVar.l));
        map.put("totaltime", String.valueOf(cVar.f));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map));
        "--埋点--".concat(String.valueOf(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
        bs.a();
        if (TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
            return;
        }
        try {
            cb cbVar = new cb(c, "core", "2.0", "O008");
            cbVar.a(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            cc.a(cbVar, c);
        } catch (l unused) {
        }
    }

    public static void a(x xVar) {
        if (xVar != null) {
            try {
                if (TextUtils.isEmpty(xVar.a())) {
                    return;
                }
                String strC = xVar.c();
                if (TextUtils.isEmpty(strC)) {
                    strC = xVar.b();
                }
                if (TextUtils.isEmpty(strC)) {
                    return;
                }
                ah.a(xVar.a(), strC);
            } catch (Throwable unused) {
            }
        }
    }

    public static synchronized void a(String str, long j2, String str2) {
        try {
            if (v == null || !v.containsKey(str)) {
                return;
            }
            if (f8272t == null) {
                f8272t = new ConcurrentHashMap<>(8);
            }
            f8272t.put(str, new g(Long.valueOf(j2), str2));
            Context context = c;
            if (context != null) {
                SharedPreferences.Editor editorA = be.a(context, "open_common");
                be.a(editorA, str, j2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("lct-info");
                be.a(editorA, StringBuilderCache.release(sb), str2);
                be.a(editorA);
            }
        } catch (Throwable th) {
            at.a(th, "at", "ucut");
        }
    }

    public static void a(String str, String str2) {
        e eVarA = a(c, str, str2);
        String strA = y.a(System.currentTimeMillis(), "yyyyMMdd");
        if (!strA.equals(eVarA.b)) {
            eVarA.a(strA);
            eVarA.c.set(0);
        }
        eVarA.c.incrementAndGet();
        a(c, str, str2, eVarA);
    }

    public static synchronized void a(final String str, boolean z2, final String str2, final String str3, final String str4) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (u == null) {
                u = new ConcurrentHashMap<>(8);
            }
            u.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            if (v == null) {
                return;
            }
            if (v.containsKey(str)) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (z2) {
                    br.a(true, str);
                }
                ct.a().b(new cu() { // from class: com.loc.n.1
                    public CallbackRunnable _d_p;

                    @Override // com.loc.cu
                    public final void a() {
                        d dVar = (d) n.v.get(str);
                        if (dVar == null) {
                            return;
                        }
                        a aVar = dVar.c;
                        b bVarA = n.a(n.c, dVar.a, dVar.b, str2, str3, str4);
                        if (bVarA == null || aVar == null) {
                            return;
                        }
                        aVar.a(bVarA);
                    }
                });
            }
        } catch (Throwable th) {
            at.a(th, "at", "lca");
        }
    }

    public static void a(String str, boolean z2, boolean z3, boolean z4) {
        if (TextUtils.isEmpty(str) || c == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("url", str);
        map.put("downLevel", String.valueOf(z2));
        map.put("ant", p.j(c) == 0 ? "0" : ProfileManager.VERSION);
        map.put("type", z4 ? z2 ? f8271m : n : z2 ? k : l);
        map.put("status", z3 ? "0" : ProfileManager.VERSION);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map));
        if (TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
            return;
        }
        try {
            cb cbVar = new cb(c, "core", "2.0", "O002");
            cbVar.a(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            cc.a(cbVar, c);
        } catch (l unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0069 A[Catch: all -> 0x007a, LOOP:0: B:23:0x0060->B:25:0x0069, LOOP_END, TryCatch #0 {, blocks: (B:8:0x000b, B:9:0x0011, B:11:0x0017, B:13:0x0027, B:15:0x0031, B:17:0x0037, B:19:0x003d, B:20:0x0040, B:21:0x0044, B:22:0x0057, B:23:0x0060, B:25:0x0069, B:26:0x0075, B:27:0x0078), top: B:33:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0075 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(boolean r6, com.loc.bs.a r7) {
        /*
            boolean r0 = com.loc.n.D
            if (r0 == 0) goto L7d
            if (r7 == 0) goto L7d
            java.util.ArrayList<com.loc.bs$a> r5 = com.loc.n.C
            monitor-enter(r5)
            if (r6 == 0) goto L57
            java.util.ArrayList<com.loc.bs$a> r0 = com.loc.n.C     // Catch: java.lang.Throwable -> L7a
            java.util.Iterator r4 = r0.iterator()     // Catch: java.lang.Throwable -> L7a
        L11:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L57
            java.lang.Object r3 = r4.next()     // Catch: java.lang.Throwable -> L7a
            com.loc.bs$a r3 = (com.loc.bs.a) r3     // Catch: java.lang.Throwable -> L7a
            java.lang.String r1 = r3.b     // Catch: java.lang.Throwable -> L7a
            java.lang.String r0 = r7.b     // Catch: java.lang.Throwable -> L7a
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L11
            java.lang.String r1 = r3.e     // Catch: java.lang.Throwable -> L7a
            java.lang.String r0 = r7.e     // Catch: java.lang.Throwable -> L7a
            boolean r0 = r1.equals(r0)     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L11
            int r1 = r3.f     // Catch: java.lang.Throwable -> L7a
            int r0 = r7.f     // Catch: java.lang.Throwable -> L7a
            if (r1 != r0) goto L11
            java.util.concurrent.atomic.AtomicInteger r1 = r3.j     // Catch: java.lang.Throwable -> L7a
            java.util.concurrent.atomic.AtomicInteger r0 = r7.j     // Catch: java.lang.Throwable -> L7a
            if (r1 != r0) goto L44
            r4.remove()     // Catch: java.lang.Throwable -> L7a
        L40:
            com.loc.bs.a()     // Catch: java.lang.Throwable -> L7a
            goto L11
        L44:
            java.util.concurrent.atomic.AtomicInteger r2 = r3.j     // Catch: java.lang.Throwable -> L7a
            java.util.concurrent.atomic.AtomicInteger r0 = r3.j     // Catch: java.lang.Throwable -> L7a
            int r1 = r0.get()     // Catch: java.lang.Throwable -> L7a
            java.util.concurrent.atomic.AtomicInteger r0 = r7.j     // Catch: java.lang.Throwable -> L7a
            int r0 = r0.get()     // Catch: java.lang.Throwable -> L7a
            int r1 = r1 - r0
            r2.set(r1)     // Catch: java.lang.Throwable -> L7a
            goto L40
        L57:
            r0 = 0
            com.loc.n.D = r0     // Catch: java.lang.Throwable -> L7a
            java.util.ArrayList<com.loc.bs$a> r0 = com.loc.n.C     // Catch: java.lang.Throwable -> L7a
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> L7a
        L60:
            com.loc.bs.a()     // Catch: java.lang.Throwable -> L7a
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L7a
            if (r0 == 0) goto L75
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L7a
            com.loc.bs$a r0 = (com.loc.bs.a) r0     // Catch: java.lang.Throwable -> L7a
            java.util.concurrent.atomic.AtomicInteger r0 = r0.j     // Catch: java.lang.Throwable -> L7a
            java.util.Objects.toString(r0)     // Catch: java.lang.Throwable -> L7a
            goto L60
        L75:
            com.loc.bs.a()     // Catch: java.lang.Throwable -> L7a
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L7a
            return
        L7a:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L7a
            throw r0
        L7d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.n.a(boolean, com.loc.bs$a):void");
    }

    public static void a(boolean z2, String str) {
        try {
            "--markHostNameFailed---hostname=".concat(String.valueOf(str));
            bs.a();
            if (f || z2) {
                if ((i || !z2) && !TextUtils.isEmpty(str)) {
                    if (z2) {
                        if (B.get(str) != null) {
                            return;
                        }
                        B.put(str, Boolean.TRUE);
                        a(b(str, "a15"), "open_common");
                        return;
                    }
                    if (A.get(str) != null) {
                        return;
                    }
                    A.put(str, Boolean.TRUE);
                    a(b(str, "a14"), "open_common");
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean a() {
        e eVarA;
        if (c != null) {
            i();
            if (!c()) {
                return false;
            }
            if (b()) {
                return true;
            }
        }
        return o && (eVarA = a(c, "IPV6_CONFIG_NAME", "open_common")) != null && eVarA.a() < 5;
    }

    public static synchronized boolean a(String str, long j2) {
        boolean z2 = false;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        g gVarF = f(str);
        long jLongValue = 0;
        if (j2 != (gVarF != null ? gVarF.a : 0L)) {
            if (u != null && u.containsKey(str)) {
                jLongValue = u.get(str).longValue();
            }
            if (SystemClock.elapsedRealtime() - jLongValue > 30000) {
                z2 = true;
            }
        }
        return z2;
    }

    public static boolean a(String str, boolean z2) {
        try {
            if (TextUtils.isEmpty(str)) {
                return z2;
            }
            String[] strArrSplit = URLDecoder.decode(str).split("/");
            return strArrSplit[strArrSplit.length - 1].charAt(4) % 2 == 1;
        } catch (Throwable unused) {
            return z2;
        }
    }

    public static boolean a(InetAddress inetAddress) {
        return inetAddress.isLoopbackAddress() || inetAddress.isLinkLocalAddress() || inetAddress.isAnyLocalAddress();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x014f A[Catch: all -> 0x01ea, TryCatch #8 {all -> 0x01ea, blocks: (B:71:0x0144, B:73:0x014f, B:75:0x0156, B:95:0x01ab, B:97:0x01b3, B:94:0x01a8, B:79:0x0161, B:80:0x0165, B:82:0x0171, B:83:0x0177, B:85:0x017f, B:86:0x0183, B:88:0x0191, B:90:0x0196, B:92:0x019e), top: B:114:0x0144, inners: #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.loc.n.b b(android.content.Context r22, com.loc.x r23, java.lang.String r24, java.lang.String r25, java.lang.String r26, java.lang.String r27) throws com.loc.l {
        /*
            Method dump skipped, instructions count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.loc.n.b(android.content.Context, com.loc.x, java.lang.String, java.lang.String, java.lang.String, java.lang.String):com.loc.n$b");
    }

    public static x b(String str) {
        d dVar = v.get(str);
        if (dVar != null) {
            return dVar.a;
        }
        return null;
    }

    public static String b(String str, String str2) {
        String strA = t.a(str.getBytes());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append("_");
        sb.append(strA);
        return StringBuilderCache.release(sb);
    }

    public static String b(List<String> list) {
        if (list == null) {
            return "";
        }
        try {
            if (list.size() <= 0) {
                return "";
            }
            String str = list.get(0);
            return !TextUtils.isEmpty(str) ? str : "";
        } catch (Exception unused) {
            return "";
        }
    }

    public static void b(Context context) {
        if (context == null) {
            return;
        }
        o = be.a(context, "open_common", "a2", true);
    }

    public static void b(bs.c cVar) {
        synchronized (C) {
            boolean z2 = false;
            for (int i2 = 0; i2 < C.size(); i2++) {
                bs.a aVar = C.get(i2);
                if (cVar.c.equals(aVar.b) && cVar.d.equals(aVar.e)) {
                    int i3 = cVar.f8225m;
                    int i4 = aVar.f;
                    if (i3 == i4) {
                        z2 = true;
                        if (i4 == 1) {
                            aVar.i = ((aVar.j.get() * aVar.i) + cVar.f) / (aVar.j.get() + 1);
                        }
                        aVar.j.getAndIncrement();
                    }
                }
            }
            if (!z2) {
                C.add(new bs.a(cVar));
            }
            bs.a();
        }
    }

    public static synchronized void b(String str, boolean z2) {
        a(str, z2, (String) null, (String) null, (String) null);
    }

    public static boolean b() {
        Integer num;
        Context context = c;
        if (context == null) {
            return false;
        }
        String strO = p.o(context);
        return (TextUtils.isEmpty(strO) || (num = q.get(strO.toUpperCase())) == null || num.intValue() != 2) ? false : true;
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(";15K;16H;17I;1A4;17S;183");
        return StringBuilderCache.release(sb);
    }

    public static void c(Context context) {
        if (context == null) {
            return;
        }
        f = be.a(context, "open_common", "a13", true);
        h = be.a(context, "open_common", "a6", true);
        g = be.a(context, "open_common", "a7", false);
        e = be.a(context, "open_common", "a8", 5000);
        y = be.a(context, "open_common", "a9", 3);
        i = be.a(context, "open_common", "a10", false);
        z = be.a(context, "open_common", "a11", 3);
        j = be.a(context, "open_common", "a12", false);
    }

    public static void c(bs.c cVar) {
        if (cVar != null && j) {
            synchronized (E) {
                E.offer(cVar);
                bs.a();
            }
        }
    }

    public static boolean c() {
        Integer num;
        Context context = c;
        if (context == null) {
            return false;
        }
        String strO = p.o(context);
        return (TextUtils.isEmpty(strO) || (num = q.get(strO.toUpperCase())) == null || num.intValue() < 2) ? false : true;
    }

    public static void d() {
        try {
            e eVarA = a(c, "IPV6_CONFIG_NAME", "open_common");
            String strA = y.a(System.currentTimeMillis(), "yyyyMMdd");
            if (!strA.equals(eVarA.b)) {
                eVarA.a(strA);
                eVarA.c.set(0);
            }
            eVarA.c.incrementAndGet();
            a(c, "IPV6_CONFIG_NAME", "open_common", eVarA);
        } catch (Throwable unused) {
        }
    }

    public static void d(Context context) {
        try {
            if (w) {
                return;
            }
            ah.d = be.a(context, "open_common", "a4", true);
            ah.e = be.a(context, "open_common", "a5", true);
            w = true;
        } catch (Throwable unused) {
        }
    }

    public static synchronized boolean d(String str) {
        try {
        } catch (Throwable th) {
            at.a(th, "at", "cslct");
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (v == null) {
            return false;
        }
        if (u == null) {
            u = new ConcurrentHashMap<>(8);
        }
        if (v.containsKey(str) && !u.containsKey(str)) {
            u.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            return true;
        }
        return false;
    }

    public static void e() {
        if (d) {
            return;
        }
        try {
            Context context = c;
            if (context == null) {
                return;
            }
            d = true;
            r.a().a(context);
            b(context);
            c(context);
            f.a = be.a(context, "open_common", "ucf", f.a);
            f.b = be.a(context, "open_common", "fsv2", f.b);
            f.c = be.a(context, "open_common", "usc", f.c);
            f.d = be.a(context, "open_common", "umv", f.d);
            f.e = be.a(context, "open_common", "ust", f.e);
            f.f = be.a(context, "open_common", "ustv", f.f);
        } catch (Throwable unused) {
        }
    }

    public static void e(Context context) {
        try {
            if (x) {
                return;
            }
            aa.d = a(be.b(context, "open_common", "a16", ""), true);
            aa.b = be.a(context, "open_common", "a17", aa.a);
            x = true;
        } catch (Throwable unused) {
        }
    }

    public static synchronized void e(String str) {
        if (u == null) {
            return;
        }
        if (u.containsKey(str)) {
            u.remove(str);
        }
    }

    public static bs.a f() {
        if (D) {
            return null;
        }
        synchronized (C) {
            if (D) {
                return null;
            }
            Collections.sort(C);
            if (C.size() <= 0) {
                return null;
            }
            bs.a aVarClone = C.get(0).clone();
            D = true;
            return aVarClone;
        }
    }

    public static synchronized g f(String str) {
        try {
            if (f8272t == null) {
                f8272t = new ConcurrentHashMap<>(8);
            }
        } catch (Throwable th) {
            at.a(th, "at", "glcut");
        }
        if (f8272t.containsKey(str)) {
            return f8272t.get(str);
        }
        return new g(0L, "");
    }

    public static bs.c g() {
        synchronized (E) {
            bs.c cVarPoll = E.poll();
            if (cVarPoll != null) {
                return cVarPoll;
            }
            return null;
        }
    }

    public static boolean g(String str) {
        e eVarA;
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            if (!f || A.get(str) != null) {
                return false;
            }
            Context context = c;
            if (context == null || (eVarA = a(context, b(str, "a14"), "open_common")) == null) {
                return true;
            }
            return eVarA.a() < y;
        } catch (Throwable unused) {
            return true;
        }
    }

    public static boolean h(String str) {
        e eVarA;
        if (TextUtils.isEmpty(str) || !i || B.get(str) != null) {
            return false;
        }
        Context context = c;
        if (context == null || (eVarA = a(context, b(str, "a15"), "open_common")) == null) {
            return true;
        }
        return eVarA.a() < z;
    }

    public static void i() {
        Map<String, Integer> map;
        String str;
        Integer numValueOf;
        try {
            Context context = c;
            if (context != null) {
                String strO = p.o(context);
                if (!TextUtils.isEmpty(r) && !TextUtils.isEmpty(strO) && r.equals(strO) && System.currentTimeMillis() - s < 60000) {
                    return;
                }
                if (!TextUtils.isEmpty(strO)) {
                    r = strO;
                }
            } else if (System.currentTimeMillis() - s < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                return;
            }
            s = System.currentTimeMillis();
            q.clear();
            Iterator it = Collections.list(DeviceInfoProxy.getNetworkInterfaces(TokenCert.with("bpea-auto_create_com_loc_n_i_java_net_NetworkInterface_getNetworkInterfaces"))).iterator();
            while (it.hasNext()) {
                NetworkInterface networkInterface = (NetworkInterface) it.next();
                if (!networkInterface.getInterfaceAddresses().isEmpty()) {
                    String displayName = networkInterface.getDisplayName();
                    Iterator<InterfaceAddress> it2 = networkInterface.getInterfaceAddresses().iterator();
                    int i2 = 0;
                    while (it2.hasNext()) {
                        InetAddress address = it2.next().getAddress();
                        if (address instanceof Inet6Address) {
                            if (!a((Inet6Address) address)) {
                                i2 |= 2;
                            }
                        } else if (address instanceof Inet4Address) {
                            Inet4Address inet4Address = (Inet4Address) address;
                            if (!a(inet4Address) && !DeviceInfoProxy.getHostAddress(inet4Address, (Cert) TokenCert.with("bpea-auto_create_com_loc_n_i_java_net_Inet4Address_getHostAddress")).startsWith(y.c("FMTkyLjE2OC40My4"))) {
                                i2 |= 1;
                            }
                        }
                    }
                    if (i2 != 0 && displayName != null) {
                        if (displayName.startsWith("wlan")) {
                            map = q;
                            str = "WIFI";
                            numValueOf = Integer.valueOf(i2);
                        } else if (displayName.startsWith("rmnet")) {
                            map = q;
                            str = "MOBILE";
                            numValueOf = Integer.valueOf(i2);
                        }
                        map.put(str, numValueOf);
                    }
                }
            }
        } catch (Throwable th) {
            at.a(th, "at", "ipstack");
        }
    }
}
