package com.bytedance.vcloud.vctrace;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes3.dex */
public class VCTrace {
    public boolean mLoaded;

    private native void _setIOManager(long j, long j2);

    private native void _setStringValue(int i, String str);

    public boolean isLoadLibrarySucceed() {
        return this.mLoaded;
    }

    public void setIOManager(long j, long j2) {
        _setIOManager(j, j2);
    }

    public void create(Context context, boolean z) {
        if (!isLoadLibrarySucceed() && z) {
            JNILoader.loadLibrary(context);
            if (JNILoader.isLibraryLoaded) {
                this.mLoaded = true;
            }
        }
    }

    public void setStringValue(int i, String str) {
        if (!this.mLoaded) {
            return;
        }
        try {
            _setStringValue(i, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.vcloud.vctrace.VCTrace", "sestrva", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
