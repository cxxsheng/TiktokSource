package com.ss.avframework.engine;

import X.C625990OaA;
import android.util.AndroidRuntimeException;
import com.ss.avframework.buffer.WrapperNativeAudioBuffer;
import com.ss.avframework.statics.StaticsReport;
import java.nio.Buffer;

/* loaded from: classes8.dex */
public abstract class AudioSource extends MediaSource {
    public AudioDeviceModule mADM;
    public PowerObserver mObserver;

    public interface PowerObserver {
        void onCalculatePcmPowerEvent(int i);
    }

    @Override // com.ss.avframework.statics.StaticsReport.StaticReportInterface
    public boolean getStaticsReport(StaticsReport staticsReport) {
        return false;
    }

    public native void nativeAdaptedOutputFormat(int i, int i2, int i3);

    public native void nativeOnData(Buffer buffer, int i, int i2, int i3, long j);

    public native void nativeSetAudioQuantizeGapPeriod(long j);

    public native void nativeSetMute(boolean z);

    public native void nativeSetVolume(double d);

    public AudioDeviceModule getAudioDeviceModule() {
        return this.mADM;
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        this.mADM = null;
        super.release();
    }

    public void setAudioDeviceModule(AudioDeviceModule audioDeviceModule) {
        this.mADM = audioDeviceModule;
    }

    public void setCalculatePcmPowerEventObserver(PowerObserver powerObserver) {
        this.mObserver = powerObserver;
    }

    private void onEvent(int i) {
        PowerObserver powerObserver = this.mObserver;
        if (powerObserver != null) {
            powerObserver.onCalculatePcmPowerEvent(i);
        }
    }

    public void setCaptureMonitor(C625990OaA c625990OaA) {
        AudioDeviceModule audioDeviceModule = this.mADM;
        if (audioDeviceModule != null) {
            audioDeviceModule.setCaptureMonitor(c625990OaA);
        }
    }

    public void nativeOnData(WrapperNativeAudioBuffer wrapperNativeAudioBuffer, int i, int i2, int i3, long j) {
        throw new AndroidRuntimeException("Not should be here.");
    }
}
