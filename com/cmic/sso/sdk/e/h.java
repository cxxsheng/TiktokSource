package com.cmic.sso.sdk.e;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.cmic.sso.sdk.e.k;
import com.cmic.sso.sdk.e.n;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes41.dex */
public class h {
    public static String a = null;
    public static String b = null;
    public static long c = 0;
    public static int d = -1;

    public static void a(boolean z, boolean z2) {
        k.a aVarA = k.a();
        aVarA.a("phonescripstarttime");
        aVarA.a("phonescripcache");
        aVarA.a("pre_sim_key");
        aVarA.a("phonescripversion");
        if (z2) {
            aVarA.a();
        } else {
            aVarA.b();
        }
        if (z) {
            a = null;
            b = null;
            c = 0L;
            d = -1;
        }
    }

    public static boolean c() {
        if (!TextUtils.isEmpty(a)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(b);
            sb.append(" ");
            sb.append(c);
            c.b("PhoneScripUtils", StringBuilderCache.release(sb));
            return a(c);
        }
        String strB = k.b("phonescripcache", "");
        long jA = k.a("phonescripstarttime", 0L);
        if (!TextUtils.isEmpty(strB) && a(jA)) {
            return true;
        }
        return false;
    }

    public static long a() {
        long jA;
        long j;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!TextUtils.isEmpty(a)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(b);
            sb.append(" ");
            sb.append(c);
            c.b("PhoneScripUtils", StringBuilderCache.release(sb));
            jA = c;
        } else {
            String strB = k.b("phonescripcache", "");
            jA = k.a("phonescripstarttime", 0L);
            if (TextUtils.isEmpty(strB)) {
                j = 0;
            }
            return Math.max(j / 1000, 0L);
        }
        j = (jA - jCurrentTimeMillis) - ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        return Math.max(j / 1000, 0L);
    }

    public static boolean a(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j);
        sb.append("");
        c.b("PhoneScripUtils", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(jCurrentTimeMillis);
        sb2.append("");
        c.b("PhoneScripUtils", StringBuilderCache.release(sb2));
        if (j - jCurrentTimeMillis > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return true;
        }
        return false;
    }

    public static String a(Context context) {
        if (TextUtils.isEmpty(a)) {
            String strB = k.b("phonescripcache", "");
            if (TextUtils.isEmpty(strB)) {
                c.a("PhoneScripUtils", "null");
                return null;
            }
            c = k.a("phonescripstarttime", 0L);
            b = k.b("pre_sim_key", "");
            d = k.a("phonescripversion", -1);
            String strB2 = b.b(context, strB);
            a = strB2;
            return strB2;
        }
        return a;
    }

    public static boolean a(com.cmic.sso.sdk.a aVar) {
        int iA = a(aVar.b("scripKey"));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iA);
        sb.append("");
        aVar.a("imsiState", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("simState = ");
        sb2.append(iA);
        c.b("PhoneScripUtils", StringBuilderCache.release(sb2));
        if (iA == 0) {
            return false;
        }
        if (d == -1) {
            d = k.a("phonescripversion", -1);
        }
        if (d != 2) {
            a(true, false);
            b.a();
            c.b("PhoneScripUtils", "phoneScriptVersion change");
            return false;
        }
        if (iA == 2) {
            a(true, false);
            return false;
        }
        return c();
    }

    public static int a(String str) {
        String strB;
        if (!TextUtils.isEmpty(b)) {
            strB = b;
        } else {
            strB = k.b("pre_sim_key", "");
            b = strB;
        }
        if (TextUtils.isEmpty(strB)) {
            return 0;
        }
        if (strB.equals(str)) {
            return 1;
        }
        return 2;
    }

    public static void b(Context context, String str, long j, String str2) {
        String strA = b.a(context, str);
        if (!TextUtils.isEmpty(strA)) {
            k.a aVarA = k.a();
            aVarA.a("phonescripcache", strA);
            aVarA.a("phonescripstarttime", j);
            aVarA.a("phonescripversion", 2);
            aVarA.a("pre_sim_key", str2);
            aVarA.b();
        }
    }

    public static void a(final Context context, final String str, long j, final String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && j > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("save phone scrip simKey = ");
            sb.append(str2);
            c.b("PhoneScripUtils", StringBuilderCache.release(sb));
            a = str;
            long j2 = j * 1000;
            c = System.currentTimeMillis() + j2;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c);
            sb2.append("");
            c.b("sLifeTime", StringBuilderCache.release(sb2));
            b = str2;
            d = 2;
            if (!"operator".equals(str3)) {
                n.a(new n.a() { // from class: com.cmic.sso.sdk.e.h.1
                    public CallbackRunnable _d_p;

                    @Override // com.cmic.sso.sdk.e.n.a
                    public void a() {
                        c.b("PhoneScripUtils", "start save scrip to sp in sub thread");
                        h.b(context, str, h.c, str2);
                    }
                });
            } else if (j2 > 3600000) {
                c = System.currentTimeMillis() + 3600000;
            } else {
                c = System.currentTimeMillis() + j2;
            }
        }
    }
}
