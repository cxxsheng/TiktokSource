package com.bytedance.common.jato.memory.gcblocker;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes21.dex */
public class DvmGcBlocker extends AbsGcBlocker {
    public static native void nativeDalvikStartBlockGc();

    public static native void nativeDalvikStopBlockGc();

    public static native void nativeInit();

    @Override // com.bytedance.common.jato.memory.gcblocker.AbsGcBlocker
    public void requestBlockGc(long j) {
    }

    @Override // com.bytedance.common.jato.memory.gcblocker.AbsGcBlocker
    public void setHeapLimit(boolean z, int i) {
    }

    @Override // com.bytedance.common.jato.memory.gcblocker.AbsGcBlocker
    public void setMaxGcBlockDuration(int i) {
    }

    public DvmGcBlocker() {
        try {
            nativeInit();
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.mem.gcblocker.DvmGcBlocker", "<i", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.common.jato.memory.gcblocker.AbsGcBlocker
    public void startBlockGc(String str) {
        try {
            nativeDalvikStartBlockGc();
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.mem.gcblocker.DvmGcBlocker", "startBlockGc", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.common.jato.memory.gcblocker.AbsGcBlocker
    public void stopBlockGc(String str) {
        try {
            nativeDalvikStopBlockGc();
        } catch (UnsatisfiedLinkError e) {
            CatcherTrace.reportThrowable(e, "c.b.com.jat5.mem.gcblocker.DvmGcBlocker", "stopBlockGc", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
        }
    }
}
