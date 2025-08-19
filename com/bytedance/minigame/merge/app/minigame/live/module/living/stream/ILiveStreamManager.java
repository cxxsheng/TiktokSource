package com.bytedance.minigame.merge.app.minigame.live.module.living.stream;

/* loaded from: classes4.dex */
public interface ILiveStreamManager {
    void setBgmVolume(Float f);

    void setMicVolume(Float f);

    void startMicrophoneCapture();

    void startStreaming();

    void stopMicrophoneCapture();

    void stopStreaming();
}
