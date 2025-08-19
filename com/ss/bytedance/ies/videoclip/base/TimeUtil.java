package com.ss.bytedance.ies.videoclip.base;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* loaded from: classes.dex */
public class TimeUtil {
    public static float milli2Second(long j) {
        return (j * 1.0f) / 1000.0f;
    }

    public static long milli2Us(long j) {
        return j * 1000;
    }

    public static long second2Ms(float f) {
        return (long) (f * 1000.0f);
    }

    public static long second2Us(float f) {
        return (long) (f * 1000000.0f);
    }

    public static float us2Second(long j) {
        return (j * 1.0f) / 1000000.0f;
    }

    public static long us2Milli(long j) {
        return j / 1000;
    }

    public static CMTime us2CMTime(long j) {
        return new CMTime((long) (us2Second(j) * 600.0f));
    }

    public static String milliToSecond(long j) {
        return String.format(Locale.CHINA, "%1$.1f", Float.valueOf(Math.round(milli2Second(j) * 10.0f) / 10.0f));
    }

    public static String usToSecond(long j) {
        return String.format(Locale.CHINA, "%1$.1f", Float.valueOf(Math.round(us2Second(j) * 10.0f) / 10.0f));
    }

    public static String second2String(int i) {
        StringBuilder sb = new StringBuilder();
        int i2 = i / 60;
        if (i2 > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(i2);
            sb2.append("'");
            sb.append(StringBuilderCache.release(sb2));
        }
        int i3 = i % 60;
        if (i3 >= 10) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(i3);
            sb3.append("\"");
            sb.append(StringBuilderCache.release(sb3));
        } else if (i3 >= 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("0");
            sb4.append(i3);
            sb4.append("\"");
            sb.append(StringBuilderCache.release(sb4));
        }
        return sb.toString();
    }

    public static boolean equals(long j, long j2) {
        if (Math.abs(j - j2) < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return true;
        }
        return false;
    }

    public static String long2str(long j, String str) {
        if (str == null) {
            str = "yyyy-M-d  HH:mm";
        }
        return new SimpleDateFormat(str, Locale.getDefault()).format(new Date(j));
    }

    public static long getAudioDuration(long j, int i, int i2) {
        return (j * 1000000) / ((i * 2) * i2);
    }
}
