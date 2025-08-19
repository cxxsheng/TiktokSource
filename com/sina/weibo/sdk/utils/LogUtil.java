package com.sina.weibo.sdk.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;

/* loaded from: classes3.dex */
public class LogUtil {
    public static boolean sIsLogEnable;

    public static void disableLog() {
        sIsLogEnable = false;
    }

    public static void enableLog() {
        sIsLogEnable = true;
    }

    public static String getStackTraceMsg() {
        StackTraceElement stackTraceElement = ThreadMethodProxy.currentThread().getStackTrace()[3];
        StringBuilder sb = StringBuilderCache.get();
        sb.append(stackTraceElement.getFileName());
        sb.append("(");
        sb.append(stackTraceElement.getLineNumber());
        sb.append(") ");
        sb.append(stackTraceElement.getMethodName());
        return StringBuilderCache.release(sb);
    }

    public static void d(String str, String str2) {
        if (sIsLogEnable) {
            StackTraceElement stackTraceElement = ThreadMethodProxy.currentThread().getStackTrace()[3];
            StringBuilder sb = StringBuilderCache.get();
            sb.append(stackTraceElement.getFileName());
            sb.append("(");
            sb.append(stackTraceElement.getLineNumber());
            sb.append(") ");
            sb.append(stackTraceElement.getMethodName());
            StringBuilderCache.release(sb);
        }
    }

    public static void e(String str, String str2) {
        if (sIsLogEnable) {
            StackTraceElement stackTraceElement = ThreadMethodProxy.currentThread().getStackTrace()[3];
            StringBuilder sb = StringBuilderCache.get();
            sb.append(stackTraceElement.getFileName());
            sb.append("(");
            sb.append(stackTraceElement.getLineNumber());
            sb.append(") ");
            sb.append(stackTraceElement.getMethodName());
            StringBuilderCache.release(sb);
        }
    }

    public static void i(String str, String str2) {
        if (sIsLogEnable) {
            StackTraceElement stackTraceElement = ThreadMethodProxy.currentThread().getStackTrace()[3];
            StringBuilder sb = StringBuilderCache.get();
            sb.append(stackTraceElement.getFileName());
            sb.append("(");
            sb.append(stackTraceElement.getLineNumber());
            sb.append(") ");
            sb.append(stackTraceElement.getMethodName());
            StringBuilderCache.release(sb);
        }
    }

    public static void v(String str, String str2) {
        if (sIsLogEnable) {
            StackTraceElement stackTraceElement = ThreadMethodProxy.currentThread().getStackTrace()[3];
            StringBuilder sb = StringBuilderCache.get();
            sb.append(stackTraceElement.getFileName());
            sb.append("(");
            sb.append(stackTraceElement.getLineNumber());
            sb.append(") ");
            sb.append(stackTraceElement.getMethodName());
            StringBuilderCache.release(sb);
        }
    }

    public static void w(String str, String str2) {
        if (sIsLogEnable) {
            StackTraceElement stackTraceElement = ThreadMethodProxy.currentThread().getStackTrace()[3];
            StringBuilder sb = StringBuilderCache.get();
            sb.append(stackTraceElement.getFileName());
            sb.append("(");
            sb.append(stackTraceElement.getLineNumber());
            sb.append(") ");
            sb.append(stackTraceElement.getMethodName());
            StringBuilderCache.release(sb);
        }
    }
}
