package com.bytedance.timon.log.trace;

import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class HashTraceHolder {
    public static long LJ;
    public static final HashTraceHolder LJIIIZ = new HashTraceHolder();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(294));
    public static final Map<Integer, Integer> LIZIZ = new LinkedHashMap();
    public static final Map<Integer, String> LIZJ = new LinkedHashMap();
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(295));
    public static int LJFF = 200000;
    public static double LJI = 0.01d;
    public static int LJII = 7;
    public static int LJIIIIZZ = 1;

    public static String LIZ(StackTraceElement[] stackTraceElementArr) {
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            String className = stackTraceElement.getClassName();
            Intrinsics.checkExpressionValueIsNotNull(className, "it.className");
            if (!StringsKt__StringsKt.contains$default((CharSequence) className, (CharSequence) "timonbase.pipeline", false, 2, (Object) null)) {
                arrayList.add(stackTraceElement);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            StackTraceElement stackTraceElement2 = (StackTraceElement) it.next();
            sb.append("at ");
            sb.append(stackTraceElement2.getClassName());
            sb.append(".");
            sb.append(stackTraceElement2.getMethodName());
            if (stackTraceElement2.isNativeMethod()) {
                sb.append("(Native Method)");
            } else if (stackTraceElement2.getFileName() != null) {
                if (stackTraceElement2.getLineNumber() >= 0) {
                    sb.append("(");
                    sb.append(stackTraceElement2.getFileName());
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(stackTraceElement2.getLineNumber());
                    sb.append(")");
                } else {
                    sb.append("(");
                    sb.append(stackTraceElement2.getFileName());
                    sb.append(")");
                }
            } else if (stackTraceElement2.getLineNumber() >= 0) {
                sb.append("(Unknown Source:");
                sb.append(stackTraceElement2.getLineNumber());
                sb.append(")");
            } else {
                sb.append("(Unknown Source)");
            }
            if (Intrinsics.areEqual(stackTraceElement2.getClassName(), "android.os.Looper") && Intrinsics.areEqual(stackTraceElement2.getMethodName(), "loop")) {
                String string = sb.toString();
                Intrinsics.checkExpressionValueIsNotNull(string, "result.toString()");
                return string;
            }
            sb.append("\n");
        }
        String string2 = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string2, "result.toString()");
        return string2;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0102 A[LOOP:0: B:53:0x0100->B:54:0x0102, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x011e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZIZ(java.lang.Throwable r52) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.log.trace.HashTraceHolder.LIZIZ(java.lang.Throwable):int");
    }
}
