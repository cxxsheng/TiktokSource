package com.bytedance.common.jato.boost;

import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes14.dex */
public class GCThreadOpt {
    public static volatile GCThreadOpt sInstance;
    public boolean isPriorityIncreased;

    public static native int nIncreaseGCThreadPrio(int i, int i2);

    static {
        JatoNativeLoader.loadLibrary();
        sInstance = null;
    }

    public static GCThreadOpt getInstance() {
        if (sInstance == null) {
            synchronized (GCThreadOpt.class) {
                if (sInstance == null) {
                    sInstance = new GCThreadOpt();
                }
            }
        }
        return sInstance;
    }

    public synchronized void increaseGCThreadPrio(int i, int i2) {
        if (this.isPriorityIncreased) {
            return;
        }
        if (JatoNativeLoader.loadLibrary() && i2 >= -20 && i2 <= 19) {
            try {
                if (nIncreaseGCThreadPrio(i, i2) == 1) {
                    this.isPriorityIncreased = true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.boo3.GCThreadOpt", "increaseGCThreadPrio", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
