package com.bytedance.android.livesdk.utils;

import X.C1621630sBy;
import X.C630990OiE;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import java.text.SimpleDateFormat;

/* loaded from: classes16.dex */
public class TimeUtil {
    public static final SimpleDateFormat LIZ = new SimpleDateFormat("yyyy-MM-dd");

    public static long LIZIZ() {
        return LIZJ();
    }

    public static long LIZJ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        C630990OiE.LIZ.getClass();
        return jCurrentTimeMillis + C630990OiE.LIZIZ;
    }

    static {
        new SimpleDateFormat("HH:mm");
    }

    public static String LIZLLL(long j) {
        StringBuilder sb = new StringBuilder();
        long j2 = j / 60;
        long j3 = j - (60 * j2);
        if (j2 < 10) {
            sb.append("0");
        }
        sb.append(j2);
        sb.append(Constants.COLON_SEPARATOR);
        if (j3 < 10) {
            sb.append("0");
        }
        sb.append(j3);
        return sb.toString();
    }

    public static String LIZ(long j) {
        String strValueOf;
        String strValueOf2;
        long j2 = j / 60;
        long j3 = j % 60;
        if (j2 < 10) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("0");
            sb.append(j2);
            strValueOf = StringBuilderCache.release(sb);
        } else {
            strValueOf = String.valueOf(j2);
        }
        if (j3 < 10) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("0");
            sb2.append(j3);
            strValueOf2 = StringBuilderCache.release(sb2);
        } else {
            strValueOf2 = String.valueOf(j3);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strValueOf);
        sb3.append(Constants.COLON_SEPARATOR);
        sb3.append(strValueOf2);
        return StringBuilderCache.release(sb3);
    }

    public static String LJ(int i) {
        StringBuilder sb = new StringBuilder();
        Context contextLJI = C1621630sBy.LJI();
        if (i <= 0) {
            return "";
        }
        int i2 = i / 3600;
        int i3 = i - (i2 * 3600);
        int i4 = i3 / 60;
        int i5 = i3 - (i4 * 60);
        if (i2 != 0) {
            sb.append(i2);
            sb.append(contextLJI.getResources().getQuantityString(R.plurals.__res_0x7f100021, i2));
        }
        if (i4 != 0) {
            sb.append(i4);
            sb.append(contextLJI.getResources().getQuantityString(R.plurals.__res_0x7f100022, i4));
        }
        if (i5 != 0) {
            sb.append(i5);
            sb.append(contextLJI.getResources().getQuantityString(R.plurals.__res_0x7f100024, i5));
        }
        return sb.toString();
    }

    public static String milliSecondsToHours(long j, boolean z) {
        StringBuilder sb = new StringBuilder();
        long j2 = j / 3600000;
        long j3 = (j / 60000) % 60;
        long j4 = ((j % 3600000) % 60000) / 1000;
        if (j2 > 0) {
            if (j2 >= 10) {
                sb.append(j2);
            } else {
                sb.append(0);
                sb.append(j2);
            }
            sb.append(Constants.COLON_SEPARATOR);
        } else if (z) {
            sb.append("00:");
        }
        if (j3 >= 10) {
            sb.append(j3);
        } else if (j3 > 0) {
            sb.append(0);
            sb.append(j3);
        } else {
            sb.append("00");
        }
        sb.append(Constants.COLON_SEPARATOR);
        if (j4 >= 10) {
            sb.append(j4);
        } else if (j4 > 0) {
            sb.append(0);
            sb.append(j4);
        } else {
            sb.append("00");
        }
        return sb.toString();
    }
}
