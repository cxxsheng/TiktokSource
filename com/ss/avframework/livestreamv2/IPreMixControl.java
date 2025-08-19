package com.ss.avframework.livestreamv2;

import com.ss.avframework.mixer.VideoMixer;

/* loaded from: classes8.dex */
public interface IPreMixControl {
    int createPreMixTrack(VideoMixer.VideoMixerDescription videoMixerDescription);

    void enablePreMix(boolean z);

    void enablePreMixAlpha(boolean z);

    int getPreMixOriginVideoTrack();

    boolean isEnablePreMix();

    void pushVideoFrame(int i, int i2, boolean z, int i3, int i4, int i5, float[] fArr, long j);

    void release();

    void removePreMixTrack(int i);

    void setPreMixOriginVideoTrack(int i);

    void updatePreMixTrackDescription(int i, VideoMixer.VideoMixerDescription videoMixerDescription);
}
