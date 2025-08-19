package com.lynx.canvas;

import java.nio.ByteBuffer;

/* loaded from: classes48.dex */
public abstract class KryptonLiveModule extends KryptonModule {

    public interface IAudioSampleListener {
        void onAudioSample(ByteBuffer byteBuffer, int i);
    }

    public interface IVideoFrameListener {
        void onVideoFrame(ByteBuffer byteBuffer, int i, int i2);
    }

    public static String moduleName() {
        return "live";
    }

    public abstract void flushCapture(IVideoFrameListener iVideoFrameListener, IAudioSampleListener iAudioSampleListener);

    public abstract void setBackgroundVolume(float f);

    public abstract void setEnableCaptureMicrophone(boolean z);

    public abstract void setMicrophoneVolume(float f);

    public abstract boolean startCapture(int i, int i2, int i3, String str, int i4, boolean z);

    public abstract void stopCapture();
}
