package com.ta.a.c;

import android.os.Process;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes3.dex */
public class g {
    public static boolean b;
    public static boolean c;

    public static void a(String str, Throwable th, Object... objArr) {
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m1044a(String str, Object... objArr) {
    }

    public static void b(String str, Throwable th, Object... objArr) {
    }

    public static void b(String str, Object... objArr) {
    }

    public static void e() {
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1045a() {
        return b;
    }

    public static StackTraceElement a() {
        try {
            for (StackTraceElement stackTraceElement : ThreadMethodProxy.currentThread().getStackTrace()) {
                if (!stackTraceElement.isNativeMethod() && !stackTraceElement.getClassName().equals(Thread.class.getName()) && !stackTraceElement.getClassName().equals(g.class.getName())) {
                    return stackTraceElement;
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static String g() {
        String methodName;
        String strSubstring;
        StackTraceElement stackTraceElementA = a();
        if (stackTraceElementA == null) {
            methodName = "";
            strSubstring = "";
        } else {
            String className = stackTraceElementA.getClassName();
            if (TextUtils.isEmpty(className)) {
                strSubstring = "";
            } else {
                strSubstring = className.substring(className.lastIndexOf(46) + 1);
            }
            methodName = stackTraceElementA.getMethodName();
        }
        String strValueOf = String.valueOf(Process.myPid());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ThreadMethodProxy.currentThread().getId());
        sb.append("");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Utdid.");
        sb2.append(strSubstring);
        sb2.append(".");
        sb2.append(methodName);
        sb2.append(".");
        sb2.append(strValueOf);
        sb2.append(".");
        sb2.append(strRelease);
        return StringBuilderCache.release(sb2);
    }

    public static String a(Object obj, Object obj2) {
        Object[] objArr = new Object[2];
        if (obj == null) {
            obj = "";
        }
        objArr[0] = obj;
        if (obj2 == null) {
            obj2 = "";
        }
        objArr[1] = obj2;
        return String.format("%s:%s", objArr);
    }

    public static String a(String str, Object... objArr) {
        if (str == null && objArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Object[] objArr2 = new Object[1];
        if (str == null) {
            str = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        }
        int i = 0;
        objArr2[0] = str;
        sb.append(String.format("[%s] ", objArr2));
        if (objArr != null) {
            int length = objArr.length;
            while (true) {
                int i2 = i + 1;
                if (i2 >= objArr.length) {
                    break;
                }
                sb.append(a(objArr[i], objArr[i2]));
                if (i2 < length - 1) {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                i = i2 + 1;
            }
            if (i == objArr.length - 1) {
                sb.append(objArr[i]);
            }
        }
        return sb.toString();
    }
}
