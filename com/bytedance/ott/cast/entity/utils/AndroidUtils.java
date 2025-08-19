package com.bytedance.ott.cast.entity.utils;

import java.io.PrintWriter;
import java.io.StringWriter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class AndroidUtils {
    public static final AndroidUtils LIZ = new AndroidUtils();

    public static String LIZ(Throwable th) {
        if (th == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        String string = stringWriter.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "stringWriter.toString()");
        return string;
    }
}
