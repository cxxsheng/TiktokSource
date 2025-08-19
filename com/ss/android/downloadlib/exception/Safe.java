package com.ss.android.downloadlib.exception;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes35.dex */
public class Safe {

    public interface Run<T> {
        T run();
    }

    public static <T> T noCatch(Run<T> run) {
        return (T) tryCatch(true, (String) null, (Run) run);
    }

    public static void noCatch(final Runnable runnable) {
        noCatch(new Run<Void>() { // from class: com.ss.android.downloadlib.exception.Safe.1
            @Override // com.ss.android.downloadlib.exception.Safe.Run
            public Void run() {
                runnable.run();
                return null;
            }
        });
    }

    public static void tryCatch(String str, Runnable runnable) {
        tryCatch(true, str, runnable);
    }

    public static <T> T tryCatch(String str, Run<T> run) {
        return (T) tryCatch(true, str, (Run) run);
    }

    public static void tryCatch(boolean z, String str, final Runnable runnable) {
        tryCatch(z, str, new Run<Void>() { // from class: com.ss.android.downloadlib.exception.Safe.2
            @Override // com.ss.android.downloadlib.exception.Safe.Run
            public Void run() {
                runnable.run();
                return null;
            }
        });
    }

    public static <T> T tryCatch(boolean z, String str, Run<T> run) {
        try {
            return run.run();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.exc8.Safe", "trcat1", "java/lang/Throwable", ProfileManager.VERSION);
            if (!(th instanceof MonitorException)) {
                TTDownloaderMonitor.inst().monitorException(z, th, str);
                if (!TextUtils.isEmpty(str)) {
                    return null;
                }
                throw th;
            }
            throw th;
        }
    }
}
