package com.ss.avframework.utils;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public class VolcBaseLog {
    public static int enable_log_file = 1;
    public static int enable_stdout = 1;
    public static int enable_thread_loop = 0;
    public static boolean init = false;
    public static int interval_ms = 120000;
    public static int log_expire_time_s = 604800;
    public static int log_level = 2;
    public static String log_path = null;
    public static int max_log_size_M = 100;
    public static String query_url = "unknown";
    public static int single_log_size_M = 2;

    public static native boolean nativeInitWithOptions(String str, int i, int i2, long j, int i3, int i4, int i5, int i6, long j2, String str2, String str3);

    public static native void nativeLog(int i, String str, String str2);

    public static native boolean nativeSetLogLevel(int i);

    public static void setLogLevel(int i) {
        if (init) {
            nativeSetLogLevel(i);
        }
    }

    public static void d(String str, String str2) {
        logWithLevel(1, str, str2);
    }

    public static void e(String str, String str2) {
        logWithLevel(5, str, str2);
    }

    public static void i(String str, String str2) {
        logWithLevel(3, str, str2);
    }

    public static void t(String str, String str2) {
        logWithLevel(2, str, str2);
    }

    public static void w(String str, String str2) {
        logWithLevel(4, str, str2);
    }

    public static boolean init(String str, String str2) {
        return init(str, max_log_size_M, single_log_size_M, log_expire_time_s, enable_thread_loop, enable_stdout, enable_log_file, log_level, interval_ms, query_url, str2);
    }

    public static boolean init(Context context, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null).getAbsolutePath());
        sb.append("/volc_base_log");
        return init(StringBuilderCache.release(sb), str);
    }

    public static void logWithLevel(int i, String str, String str2) {
        if (init) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VolcLog-");
            sb.append(str);
            nativeLog(i, StringBuilderCache.release(sb), str2);
        }
    }

    public static synchronized boolean init(String str, int i, int i2, long j, int i3, int i4, int i5, int i6, long j2, String str2, String str3) {
        if (!init) {
            init = nativeInitWithOptions(str, i, i2, j, i3, i4, i5, i6, j2, str2, str3);
        }
        return init;
    }
}
