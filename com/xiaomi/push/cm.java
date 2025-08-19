package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class cm {
    public static int a = -1;

    /* renamed from: a, reason: collision with other field name */
    public static cq f303a;

    /* renamed from: a, reason: collision with other field name */
    public static String f304a;

    public static synchronized String a() {
        return f304a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1316a(Context context) {
        return cj.a(context);
    }

    public static void a(String str) {
        cj.a("Push-DiscntStats", str);
    }

    public static int a(Context context) {
        String strRelease;
        try {
            au auVarM1218a = at.m1218a();
            if (auVarM1218a != null) {
                if (auVarM1218a.a() == 0) {
                    String strM1230b = auVarM1218a.m1230b();
                    if (!TextUtils.isEmpty(strM1230b) && !"UNKNOWN".equalsIgnoreCase(strM1230b)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("M-");
                        sb.append(strM1230b);
                        strRelease = StringBuilderCache.release(sb);
                    } else {
                        strRelease = null;
                    }
                    b(strRelease);
                    return 0;
                }
                if (auVarM1218a.a() != 1 && auVarM1218a.a() != 6) {
                    b(null);
                    return -1;
                }
                b("WIFI-ID-UNKNOWN");
                return 1;
            }
            b(null);
            return -1;
        } catch (Exception e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("DisconnectStatsHelper getNetType occurred error: ");
            sb2.append(e.getMessage());
            com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb2));
            b(null);
            return -1;
        }
    }

    public static synchronized void b(String str) {
        if ("WIFI-ID-UNKNOWN".equals(str)) {
            String str2 = f304a;
            if (str2 == null || !str2.startsWith("W-")) {
                f304a = null;
            }
        } else {
            f304a = str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateNetId new networkId = ");
        sb.append(str);
        sb.append(", finally netId = ");
        sb.append(f304a);
        a(StringBuilderCache.release(sb));
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m1315a(Context context) {
        if (!m1316a(context)) {
            a("onReconnection shouldSampling = false");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        a = a(context);
        cp.a(context, jCurrentTimeMillis);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReconnection connectedNetworkType = ");
        sb.append(a);
        a(StringBuilderCache.release(sb));
    }

    public static void a(Context context, ez ezVar) {
        if (m1316a(context)) {
            if (f303a == null) {
                f303a = new cq(context);
            }
            ezVar.a(f303a);
            a("startStats");
        }
    }

    public static void b(Context context, ez ezVar) {
        cq cqVar = f303a;
        if (cqVar != null) {
            ezVar.b(cqVar);
            f303a = null;
            a("stopStats");
        }
    }

    public static void a(Context context, String str) {
        if (!m1316a(context)) {
            a("onWifiChanged shouldSampling = false");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWifiChanged wifiDigest = ");
        sb.append(str);
        a(StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("W-");
            sb2.append(str);
            b(StringBuilderCache.release(sb2));
        }
    }

    public static void a(Context context, String str, int i) {
        if (!m1316a(context)) {
            a("onDisconnection shouldSampling = false");
            return;
        }
        cp.a(context, str, at.b(context), System.currentTimeMillis(), i, com.xiaomi.push.service.m.a(context).m1805b(), a(context), a(), a);
        a("onDisconnection");
    }
}
