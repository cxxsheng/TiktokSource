package com.bytedance.platform.ka;

import X.C0HZA;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class UnDeadLog {
    public static void d(String str) {
        C0HZA.LIZIZ("InstrKeepAlive", str);
    }

    public static void e(String str) {
        C0HZA.LJ("InstrKeepAlive", str);
    }

    public static void i(String str) {
        C0HZA.LJI("InstrKeepAlive", str);
    }

    public static void v(String str) {
        C0HZA.LJIIIIZZ("InstrKeepAlive", str);
    }

    public static void w(String str) {
        C0HZA.LJIIIZ("InstrKeepAlive", str);
    }

    public static void d(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("\t>>>\t");
        sb.append(str2);
        C0HZA.LIZIZ("InstrKeepAlive", StringBuilderCache.release(sb));
    }

    public static void e(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("\t>>>\t");
        sb.append(str2);
        C0HZA.LJ("InstrKeepAlive", StringBuilderCache.release(sb));
    }

    public static void i(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("\t>>>\t");
        sb.append(str2);
        C0HZA.LJI("InstrKeepAlive", StringBuilderCache.release(sb));
    }

    public static void v(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("\t>>>\t");
        sb.append(str2);
        C0HZA.LJIIIIZZ("InstrKeepAlive", StringBuilderCache.release(sb));
    }

    public static void w(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("\t>>>\t");
        sb.append(str2);
        C0HZA.LJIIIZ("InstrKeepAlive", StringBuilderCache.release(sb));
    }

    public static void e(String str, Throwable th) {
        String message;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("\t>>>\t");
        if (th == null) {
            message = "null";
        } else {
            message = th.getMessage();
        }
        sb.append(message);
        C0HZA.LJ("InstrKeepAlive", StringBuilderCache.release(sb));
    }

    public static void w(String str, Throwable th) {
        String message;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("\t>>>\t");
        if (th == null) {
            message = "null";
        } else {
            message = th.getMessage();
        }
        sb.append(message);
        C0HZA.LJIIIZ("InstrKeepAlive", StringBuilderCache.release(sb));
    }

    public static void e(String str, String str2, Throwable th) {
        String message;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("\t>>>\t");
        sb.append(str2);
        sb.append("\t>>>\t");
        if (th == null) {
            message = "null";
        } else {
            message = th.getMessage();
        }
        sb.append(message);
        C0HZA.LJ("InstrKeepAlive", StringBuilderCache.release(sb));
    }

    public static void w(String str, String str2, Throwable th) {
        String message;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("\t>>>\t");
        sb.append(str2);
        sb.append("\t>>>\t");
        if (th == null) {
            message = "null";
        } else {
            message = th.getMessage();
        }
        sb.append(message);
        C0HZA.LJIIIZ("InstrKeepAlive", StringBuilderCache.release(sb));
    }
}
