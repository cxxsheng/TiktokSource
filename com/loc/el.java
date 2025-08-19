package com.loc;

import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;

/* loaded from: classes41.dex */
public final class el {
    public static void a(Throwable th) {
        if (ea.a) {
            b(th);
        }
    }

    public static String b(Throwable th) {
        if (th == null) {
            return "";
        }
        Throwable cause = th;
        while (!(cause instanceof UnknownHostException)) {
            cause = cause.getCause();
            if (cause == null) {
                StringWriter stringWriter = new StringWriter();
                PrintWriter printWriter = new PrintWriter(stringWriter);
                th.printStackTrace(printWriter);
                printWriter.flush();
                return stringWriter.toString();
            }
        }
        return "";
    }
}
