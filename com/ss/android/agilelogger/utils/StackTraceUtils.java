package com.ss.android.agilelogger.utils;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;

/* loaded from: classes20.dex */
public class StackTraceUtils {
    public static String getStackTraceString(Throwable th) {
        if (th == null) {
            return "";
        }
        for (Throwable cause = th; cause != null; cause = cause.getCause()) {
            if (cause instanceof UnknownHostException) {
                return "ALOG:UnknownHostException";
            }
        }
        StringWriter stringWriter = new StringWriter() { // from class: X.0hkB
            public int a;
            public boolean b;

            @Override // java.io.StringWriter, java.io.Writer
            public final void write(String str, int i, int i2) {
                if (this.b) {
                    return;
                }
                int i3 = this.a;
                if (i3 + i2 > 4000) {
                    this.b = true;
                } else {
                    this.a = i3 + i2;
                    super.write(str, i, i2);
                }
            }
        };
        PrintWriter printWriter = new PrintWriter(stringWriter);
        try {
            th.printStackTrace(printWriter);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.agilelogger.ut.StackTraceUtils", "gsta4tra1str", "java/lang/Throwable", ProfileManager.VERSION);
        }
        printWriter.flush();
        return stringWriter.toString();
    }
}
