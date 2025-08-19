package com.ss.avframework.utils;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* loaded from: classes8.dex */
public class AVLog2 {
    public static Map<String, Integer> logIOMap;
    public static int[] logIOMapKeysCount = new int[76];
    public static long[] logIOMapKeysInterval = new long[76];

    public static int logToIODevice2(int i, String str, String str2, Throwable th, int i2, int i3) {
        if (i2 < 76 && i2 >= 0) {
            int[] iArr = logIOMapKeysCount;
            iArr[i2] = iArr[i2] + 1;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long[] jArr = logIOMapKeysInterval;
            if (jCurrentTimeMillis - jArr[i2] > i3) {
                jArr[i2] = jCurrentTimeMillis;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[repeat ");
                sb.append(logIOMapKeysCount[i2]);
                sb.append(" times] ");
                sb.append(str2);
                AVLog.logToIODevice(i, str, StringBuilderCache.release(sb), th);
                logIOMapKeysCount[i2] = 0;
            }
            return logIOMapKeysCount[i2];
        }
        return -1;
    }
}
