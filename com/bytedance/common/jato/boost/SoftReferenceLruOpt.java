package com.bytedance.common.jato.boost;

import com.bytedance.common.jato.JatoNativeLoader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes43.dex */
public class SoftReferenceLruOpt {
    public static volatile SoftReferenceLruOpt sInstance;
    public boolean isOpt;

    public static native int nEnable(long j, int i);

    static {
        JatoNativeLoader.loadLibrary();
        sInstance = null;
    }

    public static SoftReferenceLruOpt getInstance() {
        if (sInstance == null) {
            synchronized (SoftReferenceLruOpt.class) {
                if (sInstance == null) {
                    sInstance = new SoftReferenceLruOpt();
                }
            }
        }
        return sInstance;
    }

    public synchronized void enable(long j, int i) {
        if (this.isOpt) {
            return;
        }
        if (JatoNativeLoader.loadLibrary()) {
            try {
                if (nEnable(j, i) == 1) {
                    this.isOpt = true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.jat5.boo3.SoftReferenceLruOpt", "ena", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
