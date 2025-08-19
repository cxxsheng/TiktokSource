package com.bytedance.bdp.bdpbase.util;

import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class StackUtil {
    public static final StackUtil INSTANCE = new StackUtil();

    @JvmStatic
    public static final String getStackInfoFromThrowable(Throwable throwable, int i, int i2) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        StackTraceElement[] stackTrace = throwable.getStackTrace();
        StringBuilder sb = new StringBuilder();
        int length = i2 + i;
        if (length > stackTrace.length) {
            length = stackTrace.length;
        }
        if (i < length) {
            sb.append(stackTrace[i]);
            while (true) {
                i++;
                if (i >= length) {
                    break;
                }
                sb.append(" ");
                sb.append(stackTrace[i]);
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "stackInfoBuilder.toString()");
        return string;
    }
}
