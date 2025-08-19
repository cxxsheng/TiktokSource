package com.unicom.online.account.kernel;

import android.content.Context;

/* loaded from: classes3.dex */
public final class v {
    public static boolean a;

    public static boolean a(Context context) {
        if (a) {
            return true;
        }
        Long lA = ad.a(context, "success_limit_time");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (lA == null) {
            ad.a(context, "success_limit_time", Long.valueOf(jCurrentTimeMillis));
            return true;
        }
        if (jCurrentTimeMillis - lA.longValue() > 600000) {
            ad.a(context, "success_limit_time", Long.valueOf(jCurrentTimeMillis));
            ad.a(context, "success_limit_count", 0L);
            return true;
        }
        Long lA2 = ad.a(context, "success_limit_count");
        if (lA2 != null) {
            return lA2.longValue() <= 50;
        }
        ad.a(context, "success_limit_count", 0L);
        return true;
    }

    public static void b(Context context) {
        Long lA = ad.a(context, "success_limit_count");
        ad.a(context, "success_limit_count", Long.valueOf(lA == null ? 0L : lA.longValue() + 1));
    }

    public static boolean c(Context context) {
        if (a) {
            return true;
        }
        Long lA = ad.a(context, "failed_limit_time");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (lA == null) {
            ad.a(context, "failed_limit_time", Long.valueOf(jCurrentTimeMillis));
            return true;
        }
        if (jCurrentTimeMillis - lA.longValue() > 600000) {
            ad.a(context, "failed_limit_time", Long.valueOf(jCurrentTimeMillis));
            ad.a(context, "count_limit_count", 0L);
            return true;
        }
        Long lA2 = ad.a(context, "count_limit_count");
        if (lA2 != null) {
            return lA2.longValue() <= 50;
        }
        ad.a(context, "count_limit_count", 0L);
        return true;
    }

    public static void d(Context context) {
        Long lA = ad.a(context, "count_limit_count");
        ad.a(context, "count_limit_count", Long.valueOf(lA == null ? 0L : lA.longValue() + 1));
    }
}
