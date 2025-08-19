package com.bytedance.ug.sdk.luckydog.service;

import android.content.Context;
import android.os.Process;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes19.dex */
public final class DeviceUtils {
    public static final DeviceUtils INSTANCE = new DeviceUtils();
    public static boolean LIZ;
    public static boolean LIZIZ;

    public final boolean is32Bit(Context context) {
        boolean z;
        if (LIZ) {
            return LIZIZ;
        }
        try {
            if (!Process.is64Bit()) {
                z = true;
            } else {
                z = false;
            }
            LIZIZ = z;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.se.dev30", "is32Bit", "java/lang/Throwable", ProfileManager.VERSION);
        }
        LIZ = true;
        return LIZIZ;
    }
}
