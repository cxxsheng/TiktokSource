package com.ss.avframework.utils;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public class EarlyAVLog {
    public static IEarlyLogPrint sEarlyLogPrint;

    public interface IEarlyLogPrint {
        void print(int i, String str, String str2, Throwable th);
    }

    public static IEarlyLogPrint getEarlyLogPrint() {
        return sEarlyLogPrint;
    }

    public static void setEarlyLogPrint(IEarlyLogPrint iEarlyLogPrint) {
        sEarlyLogPrint = iEarlyLogPrint;
    }

    public static void println(int i, String str, String str2, Throwable th) {
        IEarlyLogPrint iEarlyLogPrint = sEarlyLogPrint;
        if (iEarlyLogPrint != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("-EarlyAVLog");
            iEarlyLogPrint.print(i, StringBuilderCache.release(sb), str2, th);
        }
    }
}
