package com.ss.avframework.engine;

import X.InterfaceC627390OcQ;
import com.bytedance.live.pipenode.VeLiveAudioFrame;
import com.bytedance.live.pipenode.VeLiveFrame;
import com.bytedance.live.pipenode.VeLivePipeNode;
import com.bytedance.live.pipenode.VeLiveVideoFrame;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.NodeDataListener;
import com.ss.avframework.utils.NodeShare;
import com.ss.avframework.utils.TEBundle;

/* loaded from: classes8.dex */
public class VeLivePusherNode extends VeLivePipeNode implements NodeDataListener.BitrateRaditoListener {
    public InterfaceC627390OcQ mObserver;
    public long mSharedNativeObj;

    private native int nativeAddSeiField(String str, Object obj, int i, boolean z, boolean z2);

    private native long nativeCreateNode(String str);

    private native long nativeGetNode(long j);

    private native void nativePushExternalAudioFrame(VeLiveAudioFrame veLiveAudioFrame);

    private native void nativePushExternalVideoFrame(VeLiveVideoFrame veLiveVideoFrame);

    private native void nativeReleaseNode(long j);

    private native void nativeSetProperty(TEBundle tEBundle);

    private native void nativeStartAudioCapture(int i);

    private native void nativeStartPush(String str);

    private native void nativeStartVideoCapture(int i);

    private native void nativeStartVideoEncoder();

    private native void nativeStopAudioCapture();

    private native void nativeStopAudioEncoder();

    private native void nativeStopPush();

    private native void nativeStopVideoCapture();

    private native void nativeStopVideoEncoder();

    public void onFirstAudioFrame(int i, long j) {
    }

    public void onFirstVideoFrame(int i, long j) {
    }

    public void onNetworkQuality(int i) {
    }

    @Override // com.bytedance.live.pipenode.VeLivePipeNode
    public boolean onProcess(VeLiveFrame veLiveFrame, boolean z) {
        return false;
    }

    @Override // com.bytedance.live.pipenode.VeLivePipeNode
    public boolean onSetStatus(int i) {
        return false;
    }

    public void onStatusChange(int i) {
    }

    public void stopAudioCapture() {
        nativeStopAudioCapture();
    }

    public void stopPush() {
        nativeStopPush();
    }

    public void stopVideoCapture() {
        nativeStopVideoCapture();
    }

    public void startAudioCapture() {
        nativeStartAudioCapture(4);
    }

    public void startVideoCapture() {
        nativeStartVideoCapture(5);
    }

    @Override // com.bytedance.live.pipenode.VeLivePipeNode
    public synchronized void release() {
        if (!this.mReleased) {
            stopPush();
            synchronized (this.mReleaseFence) {
                this.mReleased = true;
                this.mNativeNode = 0L;
                nativeReleaseNode(this.mSharedNativeObj);
                this.mSharedNativeObj = 0L;
            }
        }
    }

    public void pushExternalAudioFrame(VeLiveAudioFrame veLiveAudioFrame) {
        nativePushExternalAudioFrame(veLiveAudioFrame);
    }

    public void pushExternalVideoFrame(VeLiveVideoFrame veLiveVideoFrame) {
        nativePushExternalVideoFrame(veLiveVideoFrame);
    }

    public void setObserver(InterfaceC627390OcQ interfaceC627390OcQ) {
        this.mObserver = interfaceC627390OcQ;
    }

    public void setProperty(TEBundle tEBundle) {
        nativeSetProperty(tEBundle);
    }

    public void startPush(String str) {
        nativeStartPush(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.avframework.utils.NodeDataListener.BitrateRaditoListener
    public <T> void onBitrateRatioChange(T t2) {
        if (t2 instanceof Float) {
            float fFloatValue = ((Float) t2).floatValue();
            TEBundle tEBundle = new TEBundle();
            tEBundle.setDouble("audioBitrateRatio", fFloatValue);
            tEBundle.release();
        }
    }

    public VeLivePusherNode(NodeShare nodeShare, String str) {
        super("VeLivePusherNode", true);
        long jNativeCreateNode = nativeCreateNode(str);
        this.mSharedNativeObj = jNativeCreateNode;
        setupNode(nativeGetNode(jNativeCreateNode));
        nodeShare.getDataListener().registerBitrateChange(this);
    }

    private void onError(int i, int i2, String str) {
        String str2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError ");
        sb.append(i);
        sb.append(i2);
        if (str != null) {
            str2 = str;
        } else {
            str2 = "";
        }
        sb.append(str2);
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onError:");
        sb2.append(i);
        sb2.append(";");
        sb2.append(i2);
        sb2.append(";");
        sb2.append(str);
        AVLog.logKibana(4, "VeLivePusherNode", StringBuilderCache.release(sb2), null);
        InterfaceC627390OcQ interfaceC627390OcQ = this.mObserver;
        if (interfaceC627390OcQ != null) {
            interfaceC627390OcQ.onError(i, i2, str);
        }
    }

    private void onEvent(int i, int i2, int i3, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEvent:");
        sb.append(i);
        sb.append(";");
        sb.append(i2);
        sb.append(";");
        sb.append(i3);
        sb.append(";");
        sb.append(str);
        AVLog.logKibana(4, "VeLivePusherNode", StringBuilderCache.release(sb), null);
        InterfaceC627390OcQ interfaceC627390OcQ = this.mObserver;
        if (interfaceC627390OcQ != null) {
            interfaceC627390OcQ.onEvent(i, i2, i3, str);
        }
    }

    public int addSeiField(String str, Object obj, int i, boolean z, boolean z2, int i2) {
        return nativeAddSeiField(str, obj, i, z, z2);
    }
}
