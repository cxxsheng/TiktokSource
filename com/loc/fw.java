package com.loc;

import java.util.Calendar;
import java.util.Date;

/* loaded from: classes5.dex */
public final class fw {
    public static long a(long j) {
        return j - b(j);
    }

    public static long a(long j, long j2) {
        long jB = b(j2) + a(j);
        long jAbs = Math.abs(jB - j2);
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(jB));
        int i = calendar.get(11);
        return i == 23 ? jAbs >= 82800000 ? jB - 86400000 : jB : (i != 0 || jAbs < 82800000) ? jB : jB + 86400000;
    }

    public static long a(long j, long j2, int i) {
        if (i <= 0) {
            return j;
        }
        try {
            return Math.abs(j - j2) > ((long) i) * 31536000000L ? a(j, j2) : j;
        } catch (Throwable unused) {
            return j;
        }
    }

    public static long b(long j) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(j));
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }
}
