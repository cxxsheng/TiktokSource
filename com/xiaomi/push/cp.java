package com.xiaomi.push;

import O.O;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes3.dex */
public class cp {
    public static int a;

    public static int a(boolean z) {
        return z ? 1 : 0;
    }

    public static void a(Context context, String str, int i, long j, int i2, long j2, int i3, String str2, int i4) {
        cm.a(String.format(Locale.US, "recordDisconnectInfo host=%s, netState=%d, currentTimeMillis=%d, reason=%d, pingInterval=%d, netType=%d, wifiDigest=%s, connectedNetType=%d", str, Integer.valueOf(i), Long.valueOf(j), Integer.valueOf(i2), Long.valueOf(j2), Integer.valueOf(i3), str2, Integer.valueOf(i4)));
        SharedPreferences sharedPreferencesM1323a = m1323a(context);
        String string = sharedPreferencesM1323a.getString("host", null);
        String string2 = sharedPreferencesM1323a.getString("network_state", null);
        String string3 = sharedPreferencesM1323a.getString(MiPushCommandMessage.KEY_REASON, null);
        String string4 = sharedPreferencesM1323a.getString("ping_interval", null);
        String string5 = sharedPreferencesM1323a.getString("network_type", null);
        String string6 = sharedPreferencesM1323a.getString("wifi_digest", null);
        String string7 = sharedPreferencesM1323a.getString("connected_network_type", null);
        String string8 = sharedPreferencesM1323a.getString("disconnect_time", null);
        String string9 = sharedPreferencesM1323a.getString("xmsf_vc", null);
        String string10 = sharedPreferencesM1323a.getString("android_vc", null);
        String strA = a(string, str);
        String strA2 = a(string2, i);
        String strA3 = a(string3, i2);
        String strA4 = a(string4, j2);
        String strA5 = a(string5, i3);
        String strA6 = a(string6, str2);
        String strA7 = a(string7, i4);
        String strA8 = a(string8, j);
        sharedPreferencesM1323a.edit().putString("host", strA).putString("network_state", strA2).putString(MiPushCommandMessage.KEY_REASON, strA3).putString("ping_interval", strA4).putString("network_type", strA5).putString("wifi_digest", strA6).putString("connected_network_type", strA7).putString("disconnect_time", strA8).putString("xmsf_vc", a(string9, a(context))).putString("android_vc", a(string10, Build.VERSION.SDK_INT)).apply();
    }

    public static String a(String str, String str2) {
        if (str2 == null || str2.length() == 0) {
            str2 = "null";
        }
        return (str == null || str.length() <= 0) ? str2 : O.C(str, ";", str2);
    }

    public static String[] a(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        return str.split(";");
    }

    /* renamed from: a, reason: collision with other method in class */
    public static SharedPreferences m1323a(Context context) {
        return KevaSpAopHook.getSharedPreferences(context, "sp_disconnect_stats", 0);
    }

    public static void b(Context context) {
        cm.a("resetAfterUpload");
        m1323a(context).edit().putString("host", null).putString("network_state", null).putString(MiPushCommandMessage.KEY_REASON, null).putString("ping_interval", null).putString("network_type", null).putString("wifi_digest", null).putString("connected_network_type", null).putString("disconnect_time", null).putString("connected_time", null).putLong("last_discnt_time", 0L).putInt("discnt_count", 0).putInt("cnt_count", 0).putString("xmsf_vc", null).putString("android_vc", null).apply();
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m1325a(Context context) {
        cm.a("upload");
        new co().a(context, m1324a(context));
        b(context);
    }

    public static int a(Context context) {
        if (a <= 0) {
            a = j.b(context);
        }
        return a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static List<cn> m1324a(Context context) {
        SharedPreferences sharedPreferencesM1323a = m1323a(context);
        String[] strArrA = a(sharedPreferencesM1323a.getString("host", null));
        if (strArrA != null && strArrA.length > 0) {
            String[] strArrA2 = a(sharedPreferencesM1323a.getString("network_state", null));
            String[] strArrA3 = a(sharedPreferencesM1323a.getString(MiPushCommandMessage.KEY_REASON, null));
            String[] strArrA4 = a(sharedPreferencesM1323a.getString("ping_interval", null));
            String[] strArrA5 = a(sharedPreferencesM1323a.getString("network_type", null));
            String[] strArrA6 = a(sharedPreferencesM1323a.getString("wifi_digest", null));
            String[] strArrA7 = a(sharedPreferencesM1323a.getString("connected_network_type", null));
            String[] strArrA8 = a(sharedPreferencesM1323a.getString("disconnect_time", null));
            String[] strArrA9 = a(sharedPreferencesM1323a.getString("connected_time", null));
            String[] strArrA10 = a(sharedPreferencesM1323a.getString("xmsf_vc", null));
            String[] strArrA11 = a(sharedPreferencesM1323a.getString("android_vc", null));
            if (strArrA2 != null && strArrA3 != null && strArrA4 != null && strArrA5 != null && strArrA6 != null && strArrA7 != null && strArrA8 != null && strArrA9 != null && strArrA10 != null && strArrA11 != null && strArrA.length == strArrA2.length && strArrA.length == strArrA3.length && strArrA.length == strArrA4.length && strArrA.length == strArrA5.length && strArrA.length == strArrA6.length && strArrA.length == strArrA7.length && strArrA.length == strArrA8.length && strArrA.length == strArrA9.length && strArrA.length == strArrA10.length && strArrA.length == strArrA11.length) {
                ArrayList arrayList = new ArrayList(strArrA.length);
                for (int i = 0; i < strArrA.length; i++) {
                    cn cnVar = new cn();
                    cnVar.a(1);
                    cnVar.a(strArrA[i]);
                    cnVar.b(r.a(strArrA2[i], -1));
                    cnVar.c(r.a(strArrA3[i], -1));
                    cnVar.a(r.a(strArrA4[i], -1L));
                    cnVar.d(r.a(strArrA5[i], -1));
                    cnVar.b(strArrA6[i]);
                    cnVar.e(r.a(strArrA7[i], -1));
                    long jA = r.a(strArrA8[i], -1L);
                    long jA2 = r.a(strArrA9[i], -1L);
                    cnVar.b(jA2 - jA);
                    cnVar.c(jA);
                    cnVar.d(jA2);
                    cnVar.f(r.a(strArrA10[i], -1));
                    cnVar.g(r.a(strArrA11[i], -1));
                    arrayList.add(cnVar);
                }
                return arrayList;
            }
            com.xiaomi.channel.commonutils.logger.b.m1119a("DisconnectStatsSP Cached data incorrect,drop.");
            return null;
        }
        com.xiaomi.channel.commonutils.logger.b.m1119a("DisconnectStatsSP Cached hosts data is empty,drop.");
        return null;
    }

    public static String a(String str, long j) {
        return a(str, String.valueOf(j));
    }

    public static String a(String str, int i) {
        return a(str, String.valueOf(i));
    }

    public static void a(final Context context, final long j) {
        ad.a(context).a(new Runnable() { // from class: com.xiaomi.push.cp.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    cp.c(context, j);
                } catch (Exception e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DisconnectStatsSP onReconnection exception: ");
                    sb.append(e.getMessage());
                    com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                }
            }
        });
    }

    public static synchronized void c(Context context, long j) {
        SharedPreferences sharedPreferencesM1323a = m1323a(context);
        long j2 = sharedPreferencesM1323a.getLong("start_time_for_day", 0L);
        if (j2 == 0) {
            sharedPreferencesM1323a.edit().putLong("start_time_for_day", j).putLong("last_discnt_time", 0L).putInt("discnt_count_in_day", 0).putInt("discnt_count", 0).putInt("cnt_count", 0).apply();
            return;
        }
        int i = sharedPreferencesM1323a.getInt("discnt_count", 0);
        int i2 = sharedPreferencesM1323a.getInt("cnt_count", 0);
        if (i > i2) {
            String strA = a(sharedPreferencesM1323a.getString("connected_time", null), j);
            sharedPreferencesM1323a.edit().putInt("cnt_count", i2 + 1).putString("connected_time", strA).apply();
        }
        if (j - j2 >= 86400000) {
            sharedPreferencesM1323a.edit().putLong("start_time_for_day", j).putInt("discnt_count_in_day", 0).apply();
            m1325a(context);
        } else if (i >= 10) {
            m1325a(context);
        }
    }

    public static void a(final Context context, final String str, final boolean z, final long j, final int i, final long j2, final int i2, final String str2, final int i3) {
        ad.a(context).a(new Runnable() { // from class: com.xiaomi.push.cp.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    cp.c(context, str, z, j, i, j2, i2, str2, i3);
                } catch (Exception e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DisconnectStatsSP onDisconnection exception: ");
                    sb.append(e.getMessage());
                    com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                }
            }
        });
    }

    public static synchronized void c(Context context, String str, boolean z, long j, int i, long j2, int i2, String str2, int i3) {
        SharedPreferences sharedPreferencesM1323a = m1323a(context);
        long j3 = sharedPreferencesM1323a.getLong("start_time_for_day", 0L);
        if (j3 == 0) {
            cm.a("recordDisconnection not initialized");
            return;
        }
        if (j - sharedPreferencesM1323a.getLong("last_discnt_time", 0L) < 60000) {
            cm.a("recordDisconnection anti-shake");
            return;
        }
        if (j - j3 < 86400000) {
            int i4 = sharedPreferencesM1323a.getInt("discnt_count_in_day", 0);
            if (i4 > 100) {
                cm.a("recordDisconnection count > 100 in 24H cycle,abandon.");
                return;
            } else {
                sharedPreferencesM1323a.edit().putInt("discnt_count_in_day", i4 + 1).apply();
            }
        } else {
            cm.a("recordDisconnection with the current time exceeds 24H cycle, go on.");
        }
        int i5 = sharedPreferencesM1323a.getInt("discnt_count", 0);
        if (i5 == sharedPreferencesM1323a.getInt("cnt_count", 0)) {
            a(context, str, a(z), j, i, j2, i2, str2, i3);
            sharedPreferencesM1323a.edit().putLong("last_discnt_time", j).putInt("discnt_count", i5 + 1).apply();
        }
        cm.a("recordDisconnection complete");
    }
}
