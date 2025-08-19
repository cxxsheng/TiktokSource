package com.bytedance.sonic.base.utils;

import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class LoggerUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(99));

    public static String LIZ(String messages) {
        int lineNumber;
        String methodName;
        StackTraceElement stackTraceElement;
        Intrinsics.checkNotNullParameter(messages, "messages");
        StringBuilder sb = new StringBuilder();
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        String str = "unknown";
        if (stackTrace.length > 2 && (stackTraceElement = stackTrace[2]) != null) {
            methodName = stackTraceElement.getMethodName();
            Intrinsics.checkNotNullExpressionValue(methodName, "stackTraceElement.methodName");
            lineNumber = stackTraceElement.getLineNumber();
            String fileName = stackTraceElement.getFileName();
            if (fileName != null) {
                str = fileName;
            }
        } else {
            lineNumber = -1;
            methodName = "unknown";
            str = "";
        }
        sb.append(str);
        sb.append(" (");
        sb.append(((Number) LIZ.getValue()).intValue());
        sb.append('-');
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkNotNullExpressionValue(threadCurrentThread, "Thread.currentThread()");
        sb.append(threadCurrentThread.getName());
        sb.append(") [");
        sb.append(methodName);
        sb.append(':');
        sb.append(lineNumber);
        sb.append("] ");
        sb.append(messages);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "buffer.toString()");
        return string;
    }
}
