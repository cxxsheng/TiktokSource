package com.bytedance.common.jato.db;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public class CursorWindowSize {
    public static int status;

    public static native boolean nativeInit(Method method);

    public static native void nativeUpdateCursorWindowSize(String str, int i);

    public static void updateCursorWindowSize(String str, int i) {
        int i2;
        if (status == 0) {
            try {
                if (nativeInit(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.database.CursorWindow").getDeclaredMethod("nativeCreate", String.class, Integer.TYPE))) {
                    i2 = 1;
                } else {
                    i2 = -1;
                }
                status = i2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.jat5.db.CursorWindowSize", "updateCursorWindowSize", "java/lang/Throwable", ProfileManager.VERSION);
                status = -1;
            }
        }
        if (status != 1) {
            return;
        }
        nativeUpdateCursorWindowSize(str, i);
    }
}
