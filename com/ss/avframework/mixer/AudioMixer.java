package com.ss.avframework.mixer;

import com.ss.avframework.engine.AudioSink;

/* loaded from: classes8.dex */
public class AudioMixer extends NativeMixer {
    private native void nativeAddAudioSink(long j, AudioSink audioSink);

    private native void nativeAudioMixerRelease(long j);

    private native void nativeRemoveAudioSink(long j, AudioSink audioSink);

    @Override // com.ss.avframework.mixer.Mixer
    public boolean isAudioMixer() {
        return true;
    }

    public static class AudioMixerDescription {
        public float volumeCoeff;

        public float getColumeCoeff() {
            return this.volumeCoeff;
        }

        public AudioMixerDescription() {
            this.volumeCoeff = 1.0f;
        }

        public AudioMixerDescription(float f) {
            this.volumeCoeff = f;
        }
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        long j = this.mNativeObj;
        if (j != 0) {
            nativeAudioMixerRelease(j);
        }
        this.mNativeObj = 0L;
    }

    public AudioMixer(long j) {
        setNativeObj(j);
    }

    public void addAudioSink(AudioSink audioSink) {
        if (audioSink != null) {
            nativeAddAudioSink(this.mNativeObj, audioSink);
        }
    }

    public int createTrack(AudioMixerDescription audioMixerDescription) {
        return super.nativeCreateTrack(audioMixerDescription);
    }

    public AudioMixerDescription getDescription(int i) {
        return (AudioMixerDescription) super.nativeGetDescription(i);
    }

    public void removeAudioSink(AudioSink audioSink) {
        if (audioSink != null) {
            nativeRemoveAudioSink(this.mNativeObj, audioSink);
        }
    }

    public void updateDescription(int i, AudioMixerDescription audioMixerDescription) {
        super.nativeUpdateDescription(i, audioMixerDescription);
    }
}
