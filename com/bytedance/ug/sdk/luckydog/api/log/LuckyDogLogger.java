package com.bytedance.ug.sdk.luckydog.api.log;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes19.dex */
public class LuckyDogLogger {
    public static int LIZ = 6;

    public static void d(String str, String str2, Throwable th) {
    }

    public static void i(String str, String str2, Throwable th) {
    }

    public static boolean debug() {
        if (LIZ <= 3) {
            return true;
        }
        return false;
    }

    public static void d(String str) {
        d("LuckyDogLogger_", str);
    }

    public static void e(String str) {
        e("LuckyDogLogger_", str);
    }

    public static void i(String str) {
        i("LuckyDogLogger_", str);
    }

    public static void d(String str, String str2) {
        if (str2 == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LuckyDogLogger_");
        sb.append(str);
        LuckyDogALog.d(StringBuilderCache.release(sb), str2);
    }

    public static void e(String str, String str2) {
        if (str2 == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LuckyDogLogger_");
        sb.append(str);
        LuckyDogALog.e(StringBuilderCache.release(sb), str2);
    }

    public static void i(String str, String str2) {
        if (str2 == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LuckyDogLogger_");
        sb.append(str);
        LuckyDogALog.i(StringBuilderCache.release(sb), str2);
    }

    public static void w(String str, String str2) {
        if (str2 == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LuckyDogLogger_");
        sb.append(str);
        LuckyDogALog.w(StringBuilderCache.release(sb), str2);
    }

    public static void e(String str, String str2, Throwable th) {
        if (str2 == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LuckyDogLogger_");
        sb.append(str);
        LuckyDogALog.LIZ(StringBuilderCache.release(sb), str2, th);
    }
}
