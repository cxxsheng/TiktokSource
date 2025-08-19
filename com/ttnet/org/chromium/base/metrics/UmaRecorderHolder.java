package com.ttnet.org.chromium.base.metrics;

/* loaded from: classes48.dex */
public class UmaRecorderHolder {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static boolean sNativeInitialized;
    public static CachingUmaRecorder sRecorder = new CachingUmaRecorder();
    public static boolean sSetUpNativeUmaRecorder = true;

    public static UmaRecorder get() {
        return sRecorder;
    }

    public static void resetForTesting() {
        if (!sNativeInitialized) {
            sRecorder = new CachingUmaRecorder();
        }
    }

    public static void onLibraryLoaded() {
        if (!sSetUpNativeUmaRecorder) {
            return;
        }
        sNativeInitialized = true;
        sRecorder.setDelegate(new NativeUmaRecorder());
    }

    public static void setUpNativeUmaRecorder(boolean z) {
        sSetUpNativeUmaRecorder = z;
    }

    public static void setNonNativeDelegate(UmaRecorder umaRecorder) {
        sRecorder.setDelegate(umaRecorder);
    }
}
