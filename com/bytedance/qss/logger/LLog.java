package com.bytedance.qss.logger;

import X.C856860Xcf;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class LLog {
    public static boolean LIZIZ;
    public static final C856860Xcf LIZJ;
    public static final String LIZLLL;
    public static final LLog LJ = new LLog();
    public static final Gson LIZ = new Gson();

    private final native void nativePrintCompleteLog(String str, String str2);

    static {
        new AtomicBoolean(false);
        new AtomicBoolean(false);
        LIZJ = new C856860Xcf();
        LIZLLL = System.getProperty("line.separator");
    }

    @JvmStatic
    public static final void LIZIZ(String str, String str2, Object... objArr) {
        C856860Xcf c856860Xcf = LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QSS_");
        sb.append(str);
        StringBuilderCache.release(sb);
        c856860Xcf.LIZ(str2, Arrays.copyOf(objArr, objArr.length));
    }

    @JvmStatic
    public static final void LIZ(String str, String str2, Object... objArr) {
        if (LIZIZ) {
            C856860Xcf c856860Xcf = LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("QSS_");
            sb.append(str);
            StringBuilderCache.release(sb);
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            c856860Xcf.getClass();
            LJ.getClass();
            if (LIZIZ && objArrCopyOf.length != 0) {
                Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, objArrCopyOf.length);
                Intrinsics.checkExpressionValueIsNotNull(String.format(str2, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length)), "java.lang.String.format(format, *args)");
            }
        }
    }

    public static void LIZJ(String str, String str2, Object... objArr) {
        C856860Xcf c856860Xcf = LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QSS_");
        sb.append(str);
        StringBuilderCache.release(sb);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        c856860Xcf.getClass();
        if (objArrCopyOf.length != 0) {
            Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, objArrCopyOf.length);
            Intrinsics.checkExpressionValueIsNotNull(String.format(str2, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length)), "java.lang.String.format(format, *args)");
        }
    }

    public static void LJ(String str, String str2, Object... objArr) {
        C856860Xcf c856860Xcf = LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QSS_");
        sb.append(str);
        StringBuilderCache.release(sb);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        c856860Xcf.getClass();
        if (objArrCopyOf.length != 0) {
            Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, objArrCopyOf.length);
            Intrinsics.checkExpressionValueIsNotNull(String.format(str2, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length)), "java.lang.String.format(format, *args)");
        }
    }

    public static void LIZLLL(String str, Throwable th, String str2, Object... objArr) {
        C856860Xcf c856860Xcf = LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QSS_");
        sb.append(str);
        StringBuilderCache.release(sb);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        c856860Xcf.getClass();
        if (objArrCopyOf.length != 0) {
            Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, objArrCopyOf.length);
            Intrinsics.checkExpressionValueIsNotNull(String.format(str2, Arrays.copyOf(objArrCopyOf2, objArrCopyOf2.length)), "java.lang.String.format(format, *args)");
        }
        Log.getStackTraceString(th);
    }
}
