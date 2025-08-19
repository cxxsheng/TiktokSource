package com.bytedance.minigame.merge.app.minigame.live.module.living.stream;

import java.nio.ByteBuffer;

/* loaded from: classes48.dex */
public interface ILiveCoreFunctionHook {

    public interface ILiveCoreParams {
        int getCaptureHeight();

        int getCaptureWidth();

        int getFps();
    }

    ILiveCoreParams getLiveCoreParams();

    int pushAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, long j);

    int pushVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j);

    void startStreaming();

    void stopStreaming();
}
