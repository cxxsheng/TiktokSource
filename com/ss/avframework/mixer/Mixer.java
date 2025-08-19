package com.ss.avframework.mixer;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.velivepusher.engine.NativeObject;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TEBundle;

/* loaded from: classes8.dex */
public abstract class Mixer extends NativeObject {
    private native boolean nativeEnable();

    private native int nativeGetOriginTrackIndex();

    private native int[] nativeGetTracks();

    public static native void nativeReleaseAllThread();

    private native boolean nativeRemoveTrack(int i);

    private native void nativeSetEnable(boolean z);

    private native void nativeSetOriginTrackIndex(int i);

    public static native void nativeSetThreadPoolMode(boolean z);

    public abstract boolean getParameter(TEBundle tEBundle);

    public abstract boolean isAudioMixer();

    public boolean isEnable(int i) {
        return false;
    }

    public boolean isNativeMixer() {
        return false;
    }

    public native int nativeCreateTrack(Object obj);

    public native Object nativeGetDescription(int i);

    public native void nativeUpdateDescription(int i, Object obj);

    public void setEnable(int i, boolean z) {
    }

    public abstract boolean setParameter(TEBundle tEBundle);

    public boolean enable() {
        return nativeEnable();
    }

    public int getOriginTrackIndex() {
        return nativeGetOriginTrackIndex();
    }

    public int[] getTracks() {
        return nativeGetTracks();
    }

    public static void releaseAllThread() {
        AVLog.logKibana(6, "Mixer", "releaseAllThread:", null);
        nativeReleaseAllThread();
    }

    public void removeTrack(int i) {
        nativeRemoveTrack(i);
    }

    public void setEnable(boolean z) {
        nativeSetEnable(z);
    }

    public void setOriginTrackIndex(int i) {
        nativeSetOriginTrackIndex(i);
    }

    public static void setThreadPoolMode(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setThreadPoolMode:");
        sb.append(z);
        AVLog.logKibana(6, "Mixer", StringBuilderCache.release(sb), new Throwable());
        nativeSetThreadPoolMode(z);
    }
}
