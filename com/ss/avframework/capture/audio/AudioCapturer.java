package com.ss.avframework.capture.audio;

import android.media.AudioManager;
import com.ss.avframework.engine.AudioSource;
import java.util.concurrent.Executor;

/* loaded from: classes8.dex */
public abstract class AudioCapturer extends AudioSource {
    public int mMode = 1;
    public boolean mMute;

    public interface AudioCaptureObserver {
        void onAudioCaptureError(int i, Exception exc);
    }

    public float getVolume() {
        return 1.0f;
    }

    public void pause() {
    }

    public void registerAudioRecordingCallback(Executor executor, AudioManager.AudioRecordingCallback audioRecordingCallback) {
    }

    public void resume() {
    }

    public abstract void start();

    public abstract void stop();

    public void unRegisterAudioRecordingCallback(AudioManager.AudioRecordingCallback audioRecordingCallback) {
    }

    public abstract int updateChannel();

    public int getMode() {
        return this.mMode;
    }

    public boolean isMute() {
        return this.mMute;
    }

    @Override // com.ss.avframework.engine.AudioSource, com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        super.release();
    }

    public void setAudioQuantizeGapPeriod(long j) {
        nativeSetAudioQuantizeGapPeriod(j);
    }

    public void setMode(int i) {
        this.mMode = i;
    }

    public void setVolume(double d) {
        nativeSetVolume(d);
    }

    public void mute(boolean z) {
        this.mMute = z;
        nativeSetMute(z);
    }

    public void setOutputFormat(int i, int i2, int i3) {
        nativeAdaptedOutputFormat(i, i2, i3);
    }
}
