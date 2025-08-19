package com.ss.avframework.livestreamv2.filter;

import com.ss.avframework.engine.AudioDeviceModule;

/* loaded from: classes8.dex */
public interface IKaraokFilterForAudioEffect {
    void enableAudioStrangPlayerMode(boolean z);

    void enableAudioStrangeVoice(boolean z);

    void initAudioDrivePicture();

    void pauseAudioDrivePicture(boolean z);

    void startAudioDrivePicture(AudioDeviceModule.AudioRenderSink audioRenderSink, boolean z, boolean z2, boolean z3, boolean z4, float f, float f2);

    void stopAudioDrivePicture();

    void updateAudioStrange(boolean z, boolean z2, boolean z3, boolean z4, float f, float f2);
}
