package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.ff;
import com.xiaomi.push.gj;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class m {
    public static volatile m a;

    /* renamed from: a, reason: collision with other field name */
    public long f1081a;

    /* renamed from: a, reason: collision with other field name */
    public final Context f1082a;

    /* renamed from: a, reason: collision with other field name */
    public final SharedPreferences f1083a;

    /* renamed from: b, reason: collision with other field name */
    public final boolean f1089b;

    /* renamed from: c, reason: collision with other field name */
    public final boolean f1090c;

    /* renamed from: a, reason: collision with other field name */
    public final AtomicInteger f1085a = new AtomicInteger(0);

    /* renamed from: a, reason: collision with other field name */
    public String f1084a = null;

    /* renamed from: a, reason: collision with other field name */
    public volatile boolean f1086a = false;

    /* renamed from: b, reason: collision with other field name */
    public String f1087b = null;

    /* renamed from: b, reason: collision with other field name */
    public final AtomicInteger f1088b = new AtomicInteger(0);
    public final AtomicInteger c = new AtomicInteger(0);

    /* renamed from: a, reason: collision with other field name */
    public int f1080a = -1;
    public long b = -1;
    public final boolean d = m1801g();

    /* renamed from: a, reason: collision with other method in class */
    public void m1803a() {
    }

    /* renamed from: b, reason: collision with other method in class */
    public long m1805b() {
        return this.b;
    }

    /* renamed from: a, reason: collision with other method in class */
    public synchronized void m1804a(String str) {
        if (!TextUtils.isEmpty(str)) {
            e();
        }
        if (m1798d() && !TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("W-");
            sb.append(str);
            b(StringBuilderCache.release(sb));
        }
    }

    private int a() {
        if (TextUtils.isEmpty(this.f1084a)) {
            return -1;
        }
        try {
            return this.f1083a.getInt(a.a(this.f1084a), -1);
        } catch (Throwable unused) {
            return -1;
        }
    }

    private boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("W-") || str.startsWith("M-");
    }

    private long c() {
        return this.f1083a.getLong(a.j(), -1L);
    }

    private void e() {
        if (!this.f1083a.getBoolean(a.a(), false)) {
            this.f1083a.edit().putBoolean(a.a(), true).apply();
        }
    }

    /* renamed from: f, reason: collision with other method in class */
    private boolean m1800f() {
        if (this.f1081a == -1) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.f1081a;
        if (j <= jCurrentTimeMillis && jCurrentTimeMillis - j < 259200000) {
            return false;
        }
        return true;
    }

    /* renamed from: g, reason: collision with other method in class */
    private boolean m1801g() {
        return ah.a(this.f1082a).a(gj.IntelligentHeartbeatForUnsupportWifiDigestBoolean.a(), true);
    }

    /* renamed from: c, reason: collision with other method in class */
    public void m1807c() {
        if (m1798d()) {
            this.f1087b = this.f1084a;
        }
    }

    /* renamed from: d, reason: collision with other method in class */
    public void m1808d() {
        if (m1798d()) {
            g();
            if (this.f1086a) {
                this.f1085a.getAndSet(0);
            }
        }
    }

    private boolean b() {
        if (!TextUtils.isEmpty(this.f1084a)) {
            if (this.f1084a.startsWith("M-")) {
                if (!ah.a(this.f1082a).a(gj.IntelligentHeartbeatUseInMobileNetworkBoolean.a(), false)) {
                    return true;
                }
            } else if (this.f1084a.equals("W-NETWORK_ID_WIFI_DEFAULT") && !m1801g()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c, reason: collision with other method in class */
    private boolean m1797c() {
        boolean zA = ah.a(this.f1082a).a(gj.IntelligentHeartbeatDataCollectSwitchBoolean.a(), true);
        if (m1798d() && zA && com.xiaomi.push.m.China.name().equals(b.a(this.f1082a).a())) {
            return true;
        }
        return false;
    }

    private long d() {
        return ah.a(this.f1082a).a(gj.ShortHeartbeatEffectivePeriodMsLong.a(), 7776000000L);
    }

    /* renamed from: e, reason: collision with other method in class */
    private boolean m1799e() {
        long j = this.f1083a.getLong(a.c(), -1L);
        if (j == -1) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j <= jCurrentTimeMillis && jCurrentTimeMillis - j < 259200000) {
            return false;
        }
        return true;
    }

    /* renamed from: d, reason: collision with other method in class */
    private boolean m1798d() {
        boolean z;
        if (c() >= System.currentTimeMillis()) {
            z = true;
        } else {
            z = false;
        }
        if (this.f1090c) {
            if (this.f1089b || this.d || z) {
                return true;
            }
            return false;
        }
        return false;
    }

    private void f() {
        String strG;
        int i = this.f1080a;
        if (i != 0) {
            if (i != 1) {
                strG = null;
            } else {
                strG = a.h();
            }
        } else {
            strG = a.g();
        }
        if (!TextUtils.isEmpty(strG)) {
            if (this.f1083a.getLong(a.i(), -1L) == -1) {
                this.f1081a = System.currentTimeMillis();
                this.f1083a.edit().putLong(a.i(), this.f1081a).apply();
            }
            this.f1083a.edit().putInt(strG, this.f1083a.getInt(strG, 0) + 1).apply();
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public long m1802a() {
        int iA;
        long jB = ff.b();
        boolean z = true;
        if (this.f1090c && !b() && ((ah.a(this.f1082a).a(gj.IntelligentHeartbeatSwitchBoolean.a(), true) || c() >= System.currentTimeMillis()) && (iA = a()) != -1)) {
            jB = iA;
        }
        if (!TextUtils.isEmpty(this.f1084a) && !"WIFI-ID-UNKNOWN".equals(this.f1084a) && this.f1080a == 1) {
            if (jB >= Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
                z = false;
            }
            a(z);
        }
        this.b = jB;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[HB] ping interval:");
        sb.append(jB);
        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
        return jB;
    }

    /* renamed from: b, reason: collision with other method in class */
    public void m1806b() {
        if (m1798d()) {
            f();
            if (this.f1086a && !TextUtils.isEmpty(this.f1084a) && this.f1084a.equals(this.f1087b)) {
                this.f1085a.getAndIncrement();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[HB] ping timeout count:");
                sb.append(this.f1085a);
                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                if (m1796a()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[HB] change hb interval for net:");
                    sb2.append(this.f1084a);
                    com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb2));
                    c(this.f1084a);
                    this.f1086a = false;
                    this.f1085a.getAndSet(0);
                    d(this.f1084a);
                }
            }
        }
    }

    private void g() {
        int i;
        String[] strArrSplit;
        String[] strArrSplit2;
        if (m1797c()) {
            String string = this.f1083a.getString(a.f(), null);
            char c = 1;
            boolean z = false;
            z = false;
            z = false;
            if (!TextUtils.isEmpty(string) && (strArrSplit = string.split("###")) != null) {
                int i2 = 0;
                while (i2 < strArrSplit.length) {
                    if (!TextUtils.isEmpty(strArrSplit[i2]) && (strArrSplit2 = strArrSplit[i2].split(":::")) != null && strArrSplit2.length >= 4) {
                        String str = strArrSplit2[z ? 1 : 0];
                        String str2 = strArrSplit2[c];
                        String str3 = strArrSplit2[2];
                        String str4 = strArrSplit2[3];
                        HashMap map = new HashMap();
                        map.put("event", "change");
                        map.put("model", Build.MODEL);
                        map.put("net_type", str2);
                        map.put("net_name", str);
                        map.put("interval", str3);
                        map.put("timestamp", str4);
                        a("category_hb_change", null, map);
                        com.xiaomi.channel.commonutils.logger.b.m1119a("[HB] report hb changed events.");
                    }
                    i2++;
                    c = 1;
                    z = false;
                }
                this.f1083a.edit().remove(a.f()).apply();
            }
            if (this.f1083a.getBoolean(a.a(), z)) {
                long j = this.f1083a.getLong(a.b(), 0L);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - j > 1296000000) {
                    HashMap map2 = new HashMap();
                    map2.put("event", "support");
                    map2.put("model", Build.MODEL);
                    map2.put("timestamp", String.valueOf(System.currentTimeMillis() / 1000));
                    a("category_hb_change", null, map2);
                    com.xiaomi.channel.commonutils.logger.b.m1119a("[HB] report support wifi digest events.");
                    this.f1083a.edit().putLong(a.b(), jCurrentTimeMillis).apply();
                }
            }
            if (m1799e()) {
                int i3 = this.f1083a.getInt(a.d(), 0);
                int i4 = this.f1083a.getInt(a.e(), 0);
                if (i3 > 0 || i4 > 0) {
                    long j2 = this.f1083a.getLong(a.c(), -1L);
                    String strValueOf = String.valueOf(235000);
                    String strValueOf2 = String.valueOf(j2);
                    String strValueOf3 = String.valueOf(System.currentTimeMillis());
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("interval", strValueOf);
                        jSONObject.put("c_short", String.valueOf(i3));
                        jSONObject.put("c_long", String.valueOf(i4));
                        jSONObject.put("count", String.valueOf(i3 + i4));
                        jSONObject.put("start_time", strValueOf2);
                        jSONObject.put("end_time", strValueOf3);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        HashMap map3 = new HashMap();
                        map3.put("event", "long_and_short_hb_count");
                        a("category_hb_count", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, map3);
                        com.xiaomi.channel.commonutils.logger.b.m1119a("[HB] report short/long hb count events.");
                    } catch (Throwable unused) {
                    }
                }
                this.f1083a.edit().putInt(a.d(), 0).putInt(a.e(), 0).putLong(a.c(), System.currentTimeMillis()).apply();
            }
            if (m1800f()) {
                String strValueOf4 = String.valueOf(this.f1081a);
                String strValueOf5 = String.valueOf(System.currentTimeMillis());
                int i5 = this.f1083a.getInt(a.g(), 0);
                if (i5 > 0) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("net_type", "M");
                        jSONObject2.put("ptc", i5);
                        jSONObject2.put("start_time", strValueOf4);
                        jSONObject2.put("end_time", strValueOf5);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                        HashMap map4 = new HashMap();
                        map4.put("event", "ptc_event");
                        a("category_lc_ptc", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, map4);
                        com.xiaomi.channel.commonutils.logger.b.m1119a("[HB] report ping timeout count events of mobile network.");
                        this.f1083a.edit().putInt(a.g(), 0).apply();
                        i = 0;
                    } catch (Throwable unused2) {
                        i = 0;
                        this.f1083a.edit().putInt(a.g(), 0).apply();
                    }
                } else {
                    i = 0;
                }
                int i6 = this.f1083a.getInt(a.h(), i);
                if (i6 > 0) {
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("net_type", "W");
                        jSONObject3.put("ptc", i6);
                        jSONObject3.put("start_time", strValueOf4);
                        jSONObject3.put("end_time", strValueOf5);
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                        HashMap map5 = new HashMap();
                        map5.put("event", "ptc_event");
                        a("category_lc_ptc", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString3, map5);
                        com.xiaomi.channel.commonutils.logger.b.m1119a("[HB] report ping timeout count events of wifi network.");
                    } catch (Throwable unused3) {
                    }
                    this.f1083a.edit().putInt(a.h(), 0).apply();
                }
                this.f1081a = System.currentTimeMillis();
                this.f1083a.edit().putLong(a.i(), this.f1081a).apply();
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    private boolean m1796a() {
        if (this.f1085a.get() >= Math.max(ah.a(this.f1082a).a(gj.IntelligentHeartbeatNATCountInt.a(), 3), 3)) {
            return true;
        }
        return false;
    }

    public static class a {
        public static String a() {
            return "support_wifi_digest";
        }

        public static String b() {
            return "record_support_wifi_digest_reported_time";
        }

        public static String c() {
            return "record_hb_count_start";
        }

        public static String d() {
            return "record_short_hb_count";
        }

        public static String e() {
            return "record_long_hb_count";
        }

        public static String f() {
            return "record_hb_change";
        }

        public static String g() {
            return "record_mobile_ptc";
        }

        public static String h() {
            return "record_wifi_ptc";
        }

        public static String i() {
            return "record_ptc_start";
        }

        public static String j() {
            return "keep_short_hb_effective_time";
        }

        public static String a(String str) {
            return String.format("HB_%s", str);
        }

        public static String b(String str) {
            return String.format("HB_dead_time_%s", str);
        }
    }

    public static m a(Context context) {
        if (a == null) {
            synchronized (m.class) {
                if (a == null) {
                    a = new m(context);
                }
            }
        }
        return a;
    }

    public void a(int i) {
        this.f1083a.edit().putLong(a.j(), System.currentTimeMillis() + (i * 1000)).apply();
    }

    private void c(String str) {
        if (!a(str)) {
            return;
        }
        this.f1083a.edit().putInt(a.a(str), 235000).apply();
        this.f1083a.edit().putLong(a.b(this.f1084a), System.currentTimeMillis() + d()).apply();
    }

    public m(Context context) {
        this.f1082a = context;
        this.f1090c = com.xiaomi.push.j.m1703a(context);
        this.f1089b = ah.a(context).a(gj.IntelligentHeartbeatSwitchBoolean.a(), true);
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "hb_record", 0);
        this.f1083a = sharedPreferences;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (sharedPreferences.getLong(a.c(), -1L) == -1) {
            sharedPreferences.edit().putLong(a.c(), jCurrentTimeMillis).apply();
        }
        long j = sharedPreferences.getLong(a.i(), -1L);
        this.f1081a = j;
        if (j == -1) {
            this.f1081a = jCurrentTimeMillis;
            sharedPreferences.edit().putLong(a.i(), jCurrentTimeMillis).apply();
        }
    }

    private void b(String str) {
        if ("WIFI-ID-UNKNOWN".equals(str)) {
            String str2 = this.f1084a;
            if (str2 == null || !str2.startsWith("W-")) {
                if (this.d) {
                    this.f1084a = "W-NETWORK_ID_WIFI_DEFAULT";
                } else {
                    this.f1084a = null;
                }
            }
        } else {
            this.f1084a = str;
        }
        int i = this.f1083a.getInt(a.a(this.f1084a), -1);
        long j = this.f1083a.getLong(a.b(this.f1084a), -1L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i != -1) {
            if (j == -1) {
                this.f1083a.edit().putLong(a.b(this.f1084a), jCurrentTimeMillis + d()).apply();
            } else if (jCurrentTimeMillis > j) {
                this.f1083a.edit().remove(a.a(this.f1084a)).remove(a.b(this.f1084a)).apply();
            }
        }
        this.f1085a.getAndSet(0);
        if (!TextUtils.isEmpty(this.f1084a) && a() == -1) {
            this.f1086a = true;
        } else {
            this.f1086a = false;
        }
        com.xiaomi.channel.commonutils.logger.b.m1119a(String.format("[HB] network changed, netid:%s, %s", this.f1084a, Boolean.valueOf(this.f1086a)));
    }

    private void d(String str) {
        String str2;
        String strRelease;
        if (!m1797c() || TextUtils.isEmpty(str)) {
            return;
        }
        if (str.startsWith("W-")) {
            str2 = "W";
        } else if (!str.startsWith("M-")) {
            return;
        } else {
            str2 = "M";
        }
        String strValueOf = String.valueOf(235000);
        String strValueOf2 = String.valueOf(System.currentTimeMillis() / 1000);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(":::");
        sb.append(str2);
        sb.append(":::");
        sb.append(strValueOf);
        sb.append(":::");
        sb.append(strValueOf2);
        String string = this.f1083a.getString(a.f(), null);
        if (TextUtils.isEmpty(string)) {
            strRelease = sb.toString();
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(string);
            sb2.append("###");
            sb2.append(sb.toString());
            strRelease = StringBuilderCache.release(sb2);
        }
        this.f1083a.edit().putString(a.f(), strRelease).apply();
    }

    public synchronized void a(com.xiaomi.push.au auVar) {
        if (m1798d()) {
            String strRelease = null;
            if (auVar != null) {
                if (auVar.a() == 0) {
                    String strM1230b = auVar.m1230b();
                    if (!TextUtils.isEmpty(strM1230b) && !"UNKNOWN".equalsIgnoreCase(strM1230b)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("M-");
                        sb.append(strM1230b);
                        strRelease = StringBuilderCache.release(sb);
                    }
                    b(strRelease);
                    this.f1080a = 0;
                } else if (auVar.a() != 1 && auVar.a() != 6) {
                    b(null);
                    this.f1080a = -1;
                } else {
                    b("WIFI-ID-UNKNOWN");
                    this.f1080a = 1;
                }
            } else {
                b(null);
                this.f1080a = -1;
            }
        }
    }

    private void a(boolean z) {
        AtomicInteger atomicInteger;
        Object obj;
        String strE;
        if (!m1797c()) {
            return;
        }
        if (z) {
            atomicInteger = this.f1088b;
        } else {
            atomicInteger = this.c;
        }
        int iIncrementAndGet = atomicInteger.incrementAndGet();
        Object[] objArr = new Object[2];
        String str = "short";
        if (z) {
            obj = "short";
        } else {
            obj = "long";
        }
        objArr[0] = obj;
        objArr[1] = Integer.valueOf(iIncrementAndGet);
        com.xiaomi.channel.commonutils.logger.b.b(String.format("[HB] %s ping interval count: %s", objArr));
        if (iIncrementAndGet >= 5) {
            if (z) {
                strE = a.d();
            } else {
                strE = a.e();
            }
            int i = this.f1083a.getInt(strE, 0) + iIncrementAndGet;
            this.f1083a.edit().putInt(strE, i).apply();
            Object[] objArr2 = new Object[2];
            if (!z) {
                str = "long";
            }
            objArr2[0] = str;
            objArr2[1] = Integer.valueOf(i);
            com.xiaomi.channel.commonutils.logger.b.m1119a(String.format("[HB] accumulate %s hb count(%s) and write to file. ", objArr2));
            if (z) {
                this.f1088b.set(0);
            } else {
                this.c.set(0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(java.lang.String r5, java.lang.String r6, java.util.Map<java.lang.String, java.lang.String> r7) {
        /*
            r4 = this;
            com.xiaomi.push.gi r2 = new com.xiaomi.push.gi
            r2.<init>()
            r2.d(r5)
            java.lang.String r0 = "hb_name"
            r2.c(r0)
            java.lang.String r0 = "hb_channel"
            r2.a(r0)
            r0 = 1
            r2.a(r0)
            r2.b(r6)
            r3 = 0
            r2.a(r3)
            long r0 = java.lang.System.currentTimeMillis()
            r2.b(r0)
            android.content.Context r0 = r4.f1082a
            java.lang.String r0 = r0.getPackageName()
            r2.g(r0)
            java.lang.String r0 = "com.xiaomi.xmsf"
            r2.e(r0)
            if (r7 != 0) goto L3a
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
        L3a:
            android.content.Context r0 = r4.f1082a
            com.xiaomi.push.service.p r1 = com.xiaomi.push.service.q.m1820a(r0)
            if (r1 == 0) goto La4
            java.lang.String r0 = r1.f1103a
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto La4
            java.lang.String r1 = r1.f1103a
            java.lang.String r0 = "@"
            java.lang.String[] r1 = r1.split(r0)
            int r0 = r1.length
            if (r0 <= 0) goto La4
            r1 = r1[r3]
        L57:
            java.lang.String r0 = "uuid"
            r7.put(r0, r1)
            java.lang.String r1 = "model"
            java.lang.String r0 = android.os.Build.MODEL
            r7.put(r1, r0)
            android.content.Context r1 = r4.f1082a
            java.lang.String r0 = r1.getPackageName()
            int r0 = com.xiaomi.push.g.a(r1, r0)
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "avc"
            r7.put(r0, r1)
            r0 = 50906(0xc6da, float:7.1334E-41)
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "pvc"
            r7.put(r0, r1)
            r0 = 48
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "cvc"
            r7.put(r0, r1)
            r2.a(r7)
            android.content.Context r0 = r4.f1082a
            com.xiaomi.push.gc r1 = com.xiaomi.push.gc.a(r0)
            if (r1 == 0) goto La3
            android.content.Context r0 = r4.f1082a
            java.lang.String r0 = r0.getPackageName()
            r1.a(r2, r0)
        La3:
            return
        La4:
            r1 = 0
            goto L57
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.m.a(java.lang.String, java.lang.String, java.util.Map):void");
    }
}
