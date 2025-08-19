package com.taobao.accs.utl;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes3.dex */
public class ALog {
    public static volatile boolean isPrintLog;

    public enum Level {
        V,
        D,
        I,
        W,
        E,
        L
    }

    public static String getPreTag() {
        return "NAccs.";
    }

    public static boolean isPrintLog() {
        return isPrintLog;
    }

    public static boolean isPrintLog(Level level) {
        return isPrintLog;
    }

    public static void setPrintLog(boolean z) {
        isPrintLog = z;
    }

    public static String buildLogTag(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getPreTag());
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static String formatKv(Object obj, Object obj2) {
        StringBuilder sb = StringBuilderCache.get();
        if (obj == null) {
            obj = "";
        }
        sb.append(obj);
        sb.append(Constants.COLON_SEPARATOR);
        if (obj2 == null) {
            obj2 = "";
        }
        sb.append(obj2);
        return StringBuilderCache.release(sb);
    }

    public static String buildLogMsg(String str, Object... objArr) {
        if (str == null && objArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        if (str != null) {
            sb.append(" ");
            sb.append(str);
        }
        if (objArr != null) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (i2 >= objArr.length) {
                    break;
                }
                sb.append(" ");
                sb.append(formatKv(objArr[i], objArr[i2]));
                i = i2 + 1;
            }
            if (i == objArr.length - 1) {
                sb.append(" ");
                sb.append(objArr[i]);
            }
        }
        return sb.toString();
    }

    public static void d(String str, String str2, Object... objArr) {
        isPrintLog(Level.D);
    }

    public static void i(String str, String str2, Object... objArr) {
        isPrintLog(Level.I);
    }

    public static void v(String str, String str2, Object... objArr) {
        isPrintLog(Level.V);
    }

    public static void e(String str, String str2, Object... objArr) {
        isPrintLog(Level.E);
    }

    public static void w(String str, String str2, Object... objArr) {
        isPrintLog(Level.W);
    }

    public static void e(String str, String str2, Throwable th, Object... objArr) {
        isPrintLog(Level.E);
    }

    public static void w(String str, String str2, Throwable th, Object... objArr) {
        isPrintLog(Level.W);
    }
}
