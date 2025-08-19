package com.ss.avframework.livestreamv2;

import com.ss.avframework.mixer.VideoMixer;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public interface IInputVideoStream {
    void disableDropFrame(boolean z);

    int fps();

    int getHeight();

    VideoMixer.CropRegion getMixerCropRegion();

    VideoMixer.VideoMixerDescription getMixerDescription();

    int getRealFps();

    int getWidth();

    String name();

    int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j);

    int pushVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j);

    void release();

    void setInputCropRegion(VideoMixer.CropRegion cropRegion);

    void setMixerDescription(VideoMixer.VideoMixerDescription videoMixerDescription);

    int start();

    int stop();
}
