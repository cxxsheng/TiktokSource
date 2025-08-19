package com.lynx.tasm.utils;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;

/* loaded from: classes21.dex */
public class CallStackUtil {
    public static String getStackTraceStringTrimmed(Throwable th) {
        String stackTraceString = Log.getStackTraceString(th);
        if (stackTraceString.length() > 900) {
            return stackTraceString.substring(0, 900);
        }
        return stackTraceString;
    }

    public static String getStackTraceStringWithLineTrimmed(Throwable th) {
        if (th == null) {
            return "";
        }
        try {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            printStackTraceWithLineTrimmed(th, printWriter);
            printWriter.flush();
            return stringWriter.toString();
        } catch (Throwable unused) {
            return getStackTraceStringTrimmed(th);
        }
    }

    public static String getMessageOfCauseChain(Throwable th) {
        if (th == null) {
            return "";
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(th);
            int i = 5;
            for (Throwable cause = th.getCause(); cause != null && i > 0; cause = cause.getCause()) {
                i--;
                sb.append(": ");
                sb.append(cause);
            }
            return sb.toString();
        } catch (Throwable unused) {
            return th.toString();
        }
    }

    public static void printStackTraceWithLineTrimmed(Throwable th, PrintWriter printWriter) {
        printStackTraceWithLineTrimmed(th, Collections.newSetFromMap(new IdentityHashMap()), printWriter);
    }

    public static void printStackTraceWithLineTrimmed(Throwable th, Set<Throwable> set, PrintWriter printWriter) {
        if (th != null && printWriter != null && set != null && !set.contains(th)) {
            if (!set.isEmpty()) {
                printWriter.print("Caused by: ");
            }
            printWriter.println(th);
            set.add(th);
            StackTraceElement[] stackTrace = th.getStackTrace();
            int length = 9;
            if (stackTrace.length < 9) {
                length = stackTrace.length;
            }
            for (int i = 0; i < length; i++) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("\tat ");
                sb.append(stackTrace[i]);
                printWriter.println(StringBuilderCache.release(sb));
            }
            printStackTraceWithLineTrimmed(th.getCause(), set, printWriter);
        }
    }
}
