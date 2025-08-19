package com.ss.avframework.transport;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.velivepusher.engine.NativeObject;
import com.ss.avframework.utils.AVLog;

/* loaded from: classes8.dex */
public class BandwidthCoordinator extends NativeObject {
    public Listener mListener;

    public interface Listener {
        void onMessage(int i, int i2, long j, String str);
    }

    private native int nativeCreate();

    private native void nativeSetParameter(String str);

    private native void nativeSetValid(boolean z);

    private native void nativeUpdateLiveResolutionStats(int i, int i2, int i3, int i4, int i5, int i6);

    private native void nativeUpdateRtcBusinessId(String str);

    private native void nativeUpdateRtcNetStats(int i, int i2, int i3, float f, int i4);

    private native void nativeUpdateRtcResolutionStats(int i, int i2, int i3, int i4, int i5);

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        this.mListener = null;
        super.release();
    }

    public void setParameter(String str) {
        nativeSetParameter(str);
    }

    public void setValid(boolean z) {
        nativeSetValid(z);
    }

    public void updateRtcBusinessId(String str) {
        nativeUpdateRtcBusinessId(str);
    }

    public BandwidthCoordinator(Listener listener) {
        this.mListener = listener;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BandwidthCoordinator <init>: listener ");
        sb.append(listener);
        AVLog.ioi("BandwidthCoordinator", StringBuilderCache.release(sb));
        nativeCreate();
    }

    private void onMessage(int i, int i2, long j, String str) {
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onMessage(i, i2, j, str);
        }
    }

    public void updateRtcNetStats(int i, int i2, int i3, float f, int i4) {
        nativeUpdateRtcNetStats(i, i2, i3, f, i4);
    }

    public void updateRtcResolutionStats(int i, int i2, int i3, int i4, int i5) {
        nativeUpdateRtcResolutionStats(i, i2, i3, i4, i5);
    }

    public void updateLiveResolutionStats(int i, int i2, int i3, int i4, int i5, int i6) {
        nativeUpdateLiveResolutionStats(i, i2, i3, i4, i5, i6);
    }
}
