package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public class cv {
    public static int a = 0;

    /* renamed from: a, reason: collision with other field name */
    public static boolean f323a = true;

    public static int a(boolean z) {
        return z ? 1 : 0;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static SharedPreferences m1332a(Context context) {
        return KevaSpAopHook.getSharedPreferences(context, "sp_power_stats", 0);
    }

    public static int a(Context context) {
        if (a <= 0) {
            a = j.b(context);
        }
        return a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static ct m1333a(Context context) {
        SharedPreferences sharedPreferencesM1332a = m1332a(context);
        ct ctVar = new ct();
        ctVar.a(sharedPreferencesM1332a.getInt("off_up_count", 0));
        ctVar.b(sharedPreferencesM1332a.getInt("off_down_count", 0));
        ctVar.c(sharedPreferencesM1332a.getInt("off_ping_count", 0));
        ctVar.d(sharedPreferencesM1332a.getInt("off_pong_count", 0));
        ctVar.a(sharedPreferencesM1332a.getLong("off_duration", 0L));
        ctVar.e(sharedPreferencesM1332a.getInt("on_up_count", 0));
        ctVar.f(sharedPreferencesM1332a.getInt("on_down_count", 0));
        ctVar.g(sharedPreferencesM1332a.getInt("on_ping_count", 0));
        ctVar.h(sharedPreferencesM1332a.getInt("on_pong_count", 0));
        ctVar.b(sharedPreferencesM1332a.getLong("on_duration", 0L));
        ctVar.c(sharedPreferencesM1332a.getLong("start_time", 0L));
        ctVar.d(sharedPreferencesM1332a.getLong("end_time", 0L));
        ctVar.i(sharedPreferencesM1332a.getInt("xmsf_vc", 0));
        ctVar.j(sharedPreferencesM1332a.getInt("android_vc", 0));
        return ctVar;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1334a(Context context) {
        boolean z = false;
        if (f323a) {
            f323a = false;
            SharedPreferences sharedPreferencesM1332a = m1332a(context);
            int i = sharedPreferencesM1332a.getInt("xmsf_vc", 0);
            int i2 = sharedPreferencesM1332a.getInt("android_vc", 0);
            if (i != 0 && i2 != 0 && (i != a(context) || i2 != Build.VERSION.SDK_INT)) {
                z = true;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isVcChanged = ");
        sb.append(z);
        cs.a(StringBuilderCache.release(sb));
        return z;
    }

    public static void b(final Context context, final long j, final boolean z) {
        ad.a(context).a(new Runnable() { // from class: com.xiaomi.push.cv.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    cv.j(context, j, z);
                } catch (Exception e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PowerStatsSP onReceiveMsg exception: ");
                    sb.append(e.getMessage());
                    com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                }
            }
        });
    }

    public static void c(final Context context, final long j, final boolean z) {
        ad.a(context).a(new Runnable() { // from class: com.xiaomi.push.cv.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    cv.k(context, j, z);
                } catch (Exception e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PowerStatsSP onPing exception: ");
                    sb.append(e.getMessage());
                    com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                }
            }
        });
    }

    public static void d(final Context context, final long j, final boolean z) {
        ad.a(context).a(new Runnable() { // from class: com.xiaomi.push.cv.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    cv.l(context, j, z);
                } catch (Exception e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PowerStatsSP onPong exception: ");
                    sb.append(e.getMessage());
                    com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                }
            }
        });
    }

    public static void a(final Context context, final long j, final boolean z) {
        ad.a(context).a(new Runnable() { // from class: com.xiaomi.push.cv.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                try {
                    cv.i(context, j, z);
                } catch (Exception e) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("PowerStatsSP onSendMsg exception: ");
                    sb.append(e.getMessage());
                    com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                }
            }
        });
    }

    public static void a(Context context, long j, int i) {
        cs.a("upload");
        new cu().a(context, m1333a(context));
        b(context, j, i);
    }

    public static void b(Context context, long j, int i) {
        cs.a("reset");
        m1332a(context).edit().clear().putLong("start_time", j).putInt("current_screen_state", i).putLong("current_screen_state_start_time", j).putInt("xmsf_vc", a(context)).putInt("android_vc", Build.VERSION.SDK_INT).apply();
    }

    public static synchronized void i(Context context, long j, boolean z) {
        int i;
        cs.a("recordSendMsg start");
        int iA = a(z);
        SharedPreferences sharedPreferencesM1332a = m1332a(context);
        long j2 = sharedPreferencesM1332a.getLong("start_time", 0L);
        if (j2 <= 0) {
            a(context, sharedPreferencesM1332a, j, iA);
        }
        if (iA != 1) {
            i = sharedPreferencesM1332a.getInt("off_up_count", 0) + 1;
            sharedPreferencesM1332a.edit().putInt("off_up_count", i).apply();
        } else {
            i = sharedPreferencesM1332a.getInt("on_up_count", 0) + 1;
            sharedPreferencesM1332a.edit().putInt("on_up_count", i).apply();
        }
        a(context, j2, j, i, iA);
        cs.a("recordSendMsg complete");
    }

    public static synchronized void j(Context context, long j, boolean z) {
        int i;
        cs.a("recordReceiveMsg start");
        int iA = a(z);
        SharedPreferences sharedPreferencesM1332a = m1332a(context);
        long j2 = sharedPreferencesM1332a.getLong("start_time", 0L);
        if (j2 <= 0) {
            a(context, sharedPreferencesM1332a, j, iA);
        }
        if (iA != 1) {
            i = sharedPreferencesM1332a.getInt("off_down_count", 0) + 1;
            sharedPreferencesM1332a.edit().putInt("off_down_count", i).apply();
        } else {
            i = sharedPreferencesM1332a.getInt("on_down_count", 0) + 1;
            sharedPreferencesM1332a.edit().putInt("on_down_count", i).apply();
        }
        a(context, j2, j, i, iA);
        cs.a("recordReceiveMsg complete");
    }

    public static synchronized void k(Context context, long j, boolean z) {
        int i;
        cs.a("recordPing start");
        int iA = a(z);
        SharedPreferences sharedPreferencesM1332a = m1332a(context);
        long j2 = sharedPreferencesM1332a.getLong("start_time", 0L);
        if (j2 <= 0) {
            a(context, sharedPreferencesM1332a, j, iA);
        }
        if (iA != 1) {
            i = sharedPreferencesM1332a.getInt("off_ping_count", 0) + 1;
            sharedPreferencesM1332a.edit().putInt("off_ping_count", i).apply();
        } else {
            i = sharedPreferencesM1332a.getInt("on_ping_count", 0) + 1;
            sharedPreferencesM1332a.edit().putInt("on_ping_count", i).apply();
        }
        a(context, j2, j, i, iA);
        cs.a("recordPing complete");
    }

    public static synchronized void l(Context context, long j, boolean z) {
        int i;
        cs.a("recordPong start");
        int iA = a(z);
        SharedPreferences sharedPreferencesM1332a = m1332a(context);
        long j2 = sharedPreferencesM1332a.getLong("start_time", 0L);
        if (j2 <= 0) {
            a(context, sharedPreferencesM1332a, j, iA);
        }
        if (iA != 1) {
            i = sharedPreferencesM1332a.getInt("off_pong_count", 0) + 1;
            sharedPreferencesM1332a.edit().putInt("off_pong_count", i).apply();
        } else {
            i = sharedPreferencesM1332a.getInt("on_pong_count", 0) + 1;
            sharedPreferencesM1332a.edit().putInt("on_pong_count", i).apply();
        }
        a(context, j2, j, i, iA);
        cs.a("recordPong complete");
    }

    public static void a(Context context, SharedPreferences sharedPreferences, long j, int i) {
        cs.a("recordInit");
        sharedPreferences.edit().putLong("start_time", j).putInt("current_screen_state", i).putLong("current_screen_state_start_time", j).putInt("xmsf_vc", a(context)).putInt("android_vc", Build.VERSION.SDK_INT).apply();
    }

    public static void a(Context context, long j, long j2, int i, int i2) {
        if (j > 0) {
            if (m1334a(context) || i >= 1073741823 || j2 - j >= 86400000) {
                m1332a(context).edit().putLong("end_time", j2).apply();
                a(context, j2, i2);
            }
        }
    }
}
