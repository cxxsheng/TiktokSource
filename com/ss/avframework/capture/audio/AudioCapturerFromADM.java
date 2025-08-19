package com.ss.avframework.capture.audio;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.capture.audio.AudioCapturer;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.utils.TEBundle;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class AudioCapturerFromADM extends AudioCapturer {
    public AudioDeviceModule mAdm;
    public int mMode;
    public AudioCapturer.AudioCaptureObserver mObserver;
    public int mStat;

    @Override // com.ss.avframework.engine.MediaSource
    public int status() {
        return this.mStat;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void pause() {
        super.pause();
        AudioDeviceModule audioDeviceModule = this.mAdm;
        if (audioDeviceModule != null) {
            audioDeviceModule.pause();
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer, com.ss.avframework.engine.AudioSource, com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        super.release();
        this.mAdm = null;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void resume() {
        super.resume();
        AudioDeviceModule audioDeviceModule = this.mAdm;
        if (audioDeviceModule != null) {
            audioDeviceModule.resume();
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void stop() {
        this.mAdm.stopRecording();
        this.mStat = 2;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public int updateChannel() {
        return this.mAdm.getParameter().getInt("audio_channels");
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void start() {
        int iStartRecording = this.mAdm.startRecording();
        if (iStartRecording == 0) {
            this.mStat = 1;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Start adm audio record failure (");
        sb.append(iStartRecording);
        sb.append(")");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void mute(boolean z) throws JSONException {
        this.mMute = z;
        AudioDeviceModule audioDeviceModule = this.mAdm;
        if (audioDeviceModule != null) {
            audioDeviceModule.setMicMute(z);
        }
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer
    public void setOutputFormat(int i, int i2, int i3) {
        AudioDeviceModule audioDeviceModule = this.mAdm;
        if (audioDeviceModule != null) {
            TEBundle parameter = audioDeviceModule.getParameter();
            parameter.setInt("audio_channels", i2);
            parameter.setInt("audio_sample", i);
            this.mAdm.setParameter(parameter);
        }
    }

    public AudioCapturerFromADM(int i, AudioDeviceModule audioDeviceModule, int i2, int i3, AudioCapturer.AudioCaptureObserver audioCaptureObserver) {
        this.mAdm = audioDeviceModule;
        this.mObserver = audioCaptureObserver;
        this.mAdm.setAudioCaptureObserver(this.mObserver);
        this.mAdm.setParameter(this.mAdm.getParameter());
        setMode(i);
    }
}
