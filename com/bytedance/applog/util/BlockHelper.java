package com.bytedance.applog.util;

import X.C21668519kO;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes35.dex */
public class BlockHelper {
    public static long LIZ = 100;
    public static volatile boolean LIZIZ = false;
    public static volatile long LIZJ = -1;

    public static long getBlockInterval() {
        return LIZ;
    }

    public static void endBlock() {
        LIZIZ = false;
        LIZJ = -1L;
    }

    public static void beginBlock() {
        LIZIZ = true;
        LIZJ = SystemClock.elapsedRealtime();
    }

    public static void tryBlock() {
        while (LIZIZ) {
            if (LIZIZ) {
                try {
                    if (Math.abs(SystemClock.elapsedRealtime() - LIZJ) < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                        Thread.sleep(LIZ);
                    } else {
                        endBlock();
                    }
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.b.app1.uti.BlockHelper", "block", "java/lang/InterruptedException", ProfileManager.VERSION);
                    C21668519kO.LJIJJ().LJIILL("BlockHelper: block interrupted!", e, new Object[0]);
                }
            }
        }
    }

    public static void setBlockInterval(long j) {
        LIZ = Math.max(j, 1L);
    }
}
