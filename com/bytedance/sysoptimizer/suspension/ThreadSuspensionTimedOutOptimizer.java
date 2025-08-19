package com.bytedance.sysoptimizer.suspension;

import X.C1278600jGh;
import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.shadowhook.ShadowHook;
import com.bytedance.sysoptimizer.SysOptimizer;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes21.dex */
public class ThreadSuspensionTimedOutOptimizer {
    public static final AtomicBoolean mInitFlag = new AtomicBoolean(false);

    public static native void abortBlackListNative();

    public static native boolean addBlackListItemNative(String str, String str2);

    public static native boolean applyFakeThreadGetStackTraceNative(boolean z);

    public static synchronized boolean processBlackList(String str) {
        if (!str.endsWith(";")) {
            return false;
        }
        for (String str2 : str.split(";")) {
            String[] strArrSplit = str2.split(Constants.COLON_SEPARATOR);
            if (strArrSplit.length != 2) {
                return false;
            }
            addBlackListItemNative(strArrSplit[0], strArrSplit[1]);
        }
        return true;
    }

    public static synchronized boolean applyFakeThreadGetStackTrace(Context context, String str) {
        return applyFakeThreadGetStackTrace(context, str, false);
    }

    public static synchronized boolean applyFakeThreadGetStackTrace(Context context, String str, boolean z) {
        if (str != null) {
            if (!str.isEmpty()) {
                if (mInitFlag.get()) {
                    return true;
                }
                if (Build.VERSION.SDK_INT < 29) {
                    return false;
                }
                try {
                    if (SysOptimizer.loadOptimizerLibrary(context)) {
                        C1278600jGh c1278600jGh = new C1278600jGh();
                        c1278600jGh.LIZIZ(ShadowHook.Mode.SHARED);
                        c1278600jGh.LIZIZ = true;
                        if (ShadowHook.init(c1278600jGh.LIZ()) == 0) {
                            try {
                                if (!processBlackList(str)) {
                                    abortBlackListNative();
                                    return false;
                                }
                                return applyFakeThreadGetStackTraceNative(z);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.sys2.suspension.ThreadSuspensionTimedOutOptimizer", "applyFakeThreadGetStackTrace", "java/lang/Throwable", ProfileManager.VERSION);
                                return false;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.sys2.suspension.ThreadSuspensionTimedOutOptimizer", "applyFakeThreadGetStackTrace", "java/lang/Throwable", ProfileManager.VERSION);
                }
                return false;
            }
        }
        return false;
    }
}
