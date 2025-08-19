package com.bytedance.avframework.live.pusher;

import X.C2396451Ikq;
import X.C2396491Iku;
import X.C2396521Ikx;
import X.C2396561Il1;
import X.InterfaceC2396421Ikn;
import X.InterfaceC2396431Iko;
import X.InterfaceC2396441Ikp;
import X.InterfaceC2396461Ikr;
import X.InterfaceC2396471Iks;
import X.InterfaceC2396481Ikt;
import X.InterfaceC2396501Ikv;
import X.InterfaceC2396531Iky;
import X.InterfaceC2396541Ikz;
import X.InterfaceC2396551Il0;
import X.InterfaceC2396571Il2;
import X.InterfaceC2396591Il4;
import X.InterfaceC2396601Il5;
import android.content.Intent;
import android.graphics.Bitmap;
import android.util.AndroidRuntimeException;
import android.view.View;
import com.bytedance.avframework.live.VeLivePusher;
import com.bytedance.avframework.live.VeLivePusherConfiguration;
import com.bytedance.avframework.live.VeLivePusherDef$VeLiveAudioCaptureType;
import com.bytedance.avframework.live.VeLivePusherDef$VeLiveOrientation;
import com.bytedance.avframework.live.VeLivePusherDef$VeLivePusherRenderMode;
import com.bytedance.avframework.live.VeLivePusherDef$VeLiveVideoCaptureType;
import com.bytedance.avframework.live.VeLivePusherDef$VeLiveVideoMirrorType;
import com.bytedance.avframework.live.VeLiveVideoFrame;
import com.bytedance.velivepusher.engine.NativeObject;

/* loaded from: classes50.dex */
public class VeLivePusherImpl extends NativeObject implements VeLivePusher {
    public VeLivePusherDef$VeLiveAudioCaptureType mAudioCaptureType;
    public C2396491Iku mAudioEncoderConfiguration;
    public final VeLivePusherConfiguration mConfiguration;
    public int mStatus;
    public final VeLiveFrameListenerWrapper mVeLiveFrameListenerWrapper = new VeLiveFrameListenerWrapper();
    public VeLivePusherDef$VeLiveVideoCaptureType mVideoCaptureType;
    public C2396561Il1 mVideoEncoderConfiguration;

    private native void nativeCreate(VeLivePusherConfiguration veLivePusherConfiguration);

    private native int nativePushExternalVideoFrame(VeLiveVideoFrame veLiveVideoFrame);

    private native void nativeRelease();

    private native int nativeSetLongProperty(String str, long j);

    private native void nativeSetNativeVeLivePusherObserver(long j);

    private native void nativeSetNativeVeLivePusherStatisticsObserver(long j, int i);

    private native void nativeSetNativeVeLivePusherStatus(int i, String str);

    private native void nativeSetRenderFillMode(int i);

    private native void nativeSetRenderView(View view);

    private native int nativeSetStringProperty(String str, String str2);

    private native void nativeSetVideoMirror(int i, boolean z);

    private native void nativeStartAudioCapture(int i);

    private native void nativeStartPush(String str);

    private native void nativeStartPushWithUrls(String[] strArr);

    private native void nativeStartVideoCapture(int i);

    private native void nativeStopAudioCapture();

    private native void nativeStopPush();

    private native void nativeStopVideoCapture();

    private native void nativeSwitchAudioCapture(int i);

    private native void nativeSwitchVideoCapture(int i);

    public InterfaceC2396471Iks createPlayer() {
        return null;
    }

    public InterfaceC2396441Ikp getAudioDevice() {
        return null;
    }

    public C2396491Iku getAudioEncoderConfiguration() {
        return null;
    }

    public InterfaceC2396481Ikt getMixerManager() {
        return null;
    }

    public InterfaceC2396601Il5 getVideoEffectManager() {
        return null;
    }

    public C2396561Il1 getVideoEncoderConfiguration() {
        return null;
    }

    public boolean isMute() {
        return false;
    }

    public boolean isScreenRecording() {
        return false;
    }

    public int pushExternalAudioFrame(C2396451Ikq c2396451Ikq) {
        return 0;
    }

    public int sendSeiMessage(String str, Object obj, int i, boolean z, boolean z2) {
        return 0;
    }

    public void setAudioEncoderConfiguration(C2396491Iku c2396491Iku) {
    }

    public void setAudioFrameFilter(InterfaceC2396501Ikv interfaceC2396501Ikv) {
    }

    public void setMute(boolean z) {
    }

    public void setObserver(InterfaceC2396591Il4 interfaceC2396591Il4) {
    }

    public void setOrientation(VeLivePusherDef$VeLiveOrientation veLivePusherDef$VeLiveOrientation) {
    }

    public void setStatisticsObserver(InterfaceC2396541Ikz interfaceC2396541Ikz, int i) {
    }

    public void setVideoEncoderConfiguration(C2396561Il1 c2396561Il1) {
    }

    public void setVideoFrameFilter(InterfaceC2396571Il2 interfaceC2396571Il2) {
    }

    public int setWatermark(Bitmap bitmap, float f, float f2, float f3) {
        return 0;
    }

    public void snapshot(InterfaceC2396551Il0 interfaceC2396551Il0) {
    }

    public void startFileRecording(String str, C2396521Ikx c2396521Ikx, InterfaceC2396531Iky interfaceC2396531Iky) {
    }

    public void startScreenRecording(boolean z, Intent intent) {
    }

    public void stopFileRecording() {
    }

    public void stopScreenRecording() {
    }

    public VeLivePusherDef$VeLiveAudioCaptureType getCurrentAudioCaptureType() {
        return this.mAudioCaptureType;
    }

    public VeLivePusherDef$VeLiveVideoCaptureType getCurrentVideoCaptureType() {
        return this.mVideoCaptureType;
    }

    @Override // com.bytedance.avframework.live.VeLivePusher
    public long getNativeHandler() {
        return this.mNativeObj;
    }

    public void stopAudioCapture() {
        nativeStopAudioCapture();
    }

    public void stopVideoCapture() {
        nativeStopVideoCapture();
    }

    public InterfaceC2396461Ikr getCameraDevice() {
        throw new AndroidRuntimeException("Not Implement!");
    }

    public void stopPush() {
        this.mStatus = 3;
        nativeStopPush();
    }

    public boolean isPushing() {
        if (this.mStatus == 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public void release() {
        if (this.mNativeObj != 0) {
            nativeRelease();
            this.mNativeObj = 0L;
        }
    }

    @Override // com.bytedance.avframework.live.VeLivePusher
    public void setNativeVeLivePusherObserver(long j) {
        nativeSetNativeVeLivePusherObserver(j);
    }

    public void setRenderView(View view) {
        nativeSetRenderView(view);
    }

    public int addAudioFrameListener(InterfaceC2396421Ikn interfaceC2396421Ikn) {
        return this.mVeLiveFrameListenerWrapper.addAudioFrameListener(interfaceC2396421Ikn);
    }

    public int addVideoFrameListener(InterfaceC2396431Iko interfaceC2396431Iko) {
        return this.mVeLiveFrameListenerWrapper.addVideoFrameListener(interfaceC2396431Iko);
    }

    public int pushExternalVideoFrame(VeLiveVideoFrame veLiveVideoFrame) {
        return nativePushExternalVideoFrame(veLiveVideoFrame);
    }

    public int removeAudioFrameListener(InterfaceC2396421Ikn interfaceC2396421Ikn) {
        return this.mVeLiveFrameListenerWrapper.removeAudioFrameListener(interfaceC2396421Ikn);
    }

    public int removeVideoFrameListener(InterfaceC2396431Iko interfaceC2396431Iko) {
        return this.mVeLiveFrameListenerWrapper.removeVideoFrameListener(interfaceC2396431Iko);
    }

    public void setRenderFillMode(VeLivePusherDef$VeLivePusherRenderMode veLivePusherDef$VeLivePusherRenderMode) {
        nativeSetRenderFillMode(veLivePusherDef$VeLivePusherRenderMode.ordinal());
    }

    public void startAudioCapture(VeLivePusherDef$VeLiveAudioCaptureType veLivePusherDef$VeLiveAudioCaptureType) {
        nativeStartAudioCapture(veLivePusherDef$VeLiveAudioCaptureType.ordinal());
    }

    public void startPush(String str) {
        this.mStatus = 1;
        nativeStartPush(str);
    }

    public void startPushWithUrls(String[] strArr) {
        this.mStatus = 1;
        nativeStartPushWithUrls(strArr);
    }

    public void startVideoCapture(VeLivePusherDef$VeLiveVideoCaptureType veLivePusherDef$VeLiveVideoCaptureType) {
        nativeStartVideoCapture(veLivePusherDef$VeLiveVideoCaptureType.ordinal());
    }

    public void updateCustomImage(Bitmap bitmap) {
        throw new AndroidRuntimeException("Not Implement!");
    }

    public VeLivePusherImpl(VeLivePusherConfiguration veLivePusherConfiguration) {
        this.mConfiguration = veLivePusherConfiguration;
        nativeCreate(veLivePusherConfiguration);
    }

    public void switchAudioCapture(VeLivePusherDef$VeLiveAudioCaptureType veLivePusherDef$VeLiveAudioCaptureType) {
        this.mAudioCaptureType = veLivePusherDef$VeLiveAudioCaptureType;
        nativeSwitchAudioCapture(veLivePusherDef$VeLiveAudioCaptureType.ordinal());
    }

    public void switchVideoCapture(VeLivePusherDef$VeLiveVideoCaptureType veLivePusherDef$VeLiveVideoCaptureType) {
        this.mVideoCaptureType = veLivePusherDef$VeLiveVideoCaptureType;
        nativeSwitchVideoCapture(veLivePusherDef$VeLiveVideoCaptureType.ordinal());
    }

    @Override // com.bytedance.avframework.live.VeLivePusher
    public void setNativeVeLivePusherStatisticsObserver(long j, int i) {
        nativeSetNativeVeLivePusherStatisticsObserver(j, i);
    }

    @Override // com.bytedance.avframework.live.VeLivePusher
    public void setNativeVeLivePusherStatus(int i, String str) {
        nativeSetNativeVeLivePusherStatus(i, str);
    }

    public void setVideoMirror(VeLivePusherDef$VeLiveVideoMirrorType veLivePusherDef$VeLiveVideoMirrorType, boolean z) {
        nativeSetVideoMirror(veLivePusherDef$VeLiveVideoMirrorType.ordinal(), z);
    }

    public int setProperty(String str, Object obj) {
        if (obj instanceof String) {
            return nativeSetStringProperty(str, (String) obj);
        }
        if (obj instanceof Long) {
            return nativeSetLongProperty(str, ((Long) obj).longValue());
        }
        return -1;
    }
}
