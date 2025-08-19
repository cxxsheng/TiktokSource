package com.bytedance.unisus.uniservice.logger;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class LoggerUtil {
    public static final LoggerUtil INSTANCE = new LoggerUtil();
    public static final int LOG_SPLIT_LENGTH = 3800;
    public static final String UNKNOWN = "unknown";
    public static final char BLANK_TAG = ' ';
    public static final char S_LEFT_TAG = '(';
    public static final char S_RIGHT_TAG = ')';
    public static final char M_LEFT_TAG = '[';
    public static final char M_RIGHT_TAG = ']';
    public static final char TWO_POINT_TAG = ':';
    public static final Lazy processId$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(108));

    private final int getProcessId() {
        return ((Number) processId$delegate.getValue()).intValue();
    }

    public final String createLog(Object... objArr) {
        int lineNumber;
        String fileName;
        StackTraceElement stackTraceElement;
        StringBuilder sb = new StringBuilder();
        String methodName = UNKNOWN;
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        if (stackTrace.length > 3 && (stackTraceElement = stackTrace[3]) != null) {
            methodName = stackTraceElement.getMethodName();
            Intrinsics.checkExpressionValueIsNotNull(methodName, "stackTraceElement.methodName");
            lineNumber = stackTraceElement.getLineNumber();
            fileName = stackTraceElement.getFileName();
            Intrinsics.checkExpressionValueIsNotNull(fileName, "stackTraceElement.fileName");
        } else {
            lineNumber = -1;
            fileName = "";
        }
        sb.append(fileName);
        char c = BLANK_TAG;
        sb.append(c);
        sb.append(S_LEFT_TAG);
        sb.append(getProcessId());
        sb.append(S_RIGHT_TAG);
        sb.append(c);
        sb.append(M_LEFT_TAG);
        sb.append(methodName);
        sb.append(TWO_POINT_TAG);
        sb.append(lineNumber);
        sb.append(M_RIGHT_TAG);
        for (Object obj : objArr) {
            sb.append(BLANK_TAG);
            sb.append(obj);
        }
        String string = sb.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "buffer.toString()");
        return string;
    }

    public final void splitLog(String str, Function1<? super String, Unit> function1) {
        int length = str.length();
        int i = LOG_SPLIT_LENGTH;
        if (length <= i) {
            function1.invoke(str);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("<continue_");
        sb.append((System.nanoTime() / 100) % 100000);
        sb.append(">");
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = new StringBuilder((strRelease.length() * 2) + i);
        ArrayList arrayList = new ArrayList((length / i) + 1);
        int i2 = 0;
        while (i2 < length) {
            sb2.setLength(0);
            if (i2 > 0) {
                sb2.append(strRelease);
            }
            int i3 = LOG_SPLIT_LENGTH;
            if (i2 + i3 >= length) {
                sb2.append((CharSequence) str, i2, length);
            } else {
                sb2.append((CharSequence) str, i2, i2 + i3);
                sb2.append(strRelease);
            }
            arrayList.add(sb2.toString());
            i2 += i3;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object s = it.next();
            Intrinsics.checkExpressionValueIsNotNull(s, "s");
            function1.invoke(s);
        }
    }
}
