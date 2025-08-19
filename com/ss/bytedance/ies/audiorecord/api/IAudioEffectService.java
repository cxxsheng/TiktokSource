package com.ss.bytedance.ies.audiorecord.api;

import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public interface IAudioEffectService {
    ByteBuffer processAudioPCM(ByteBuffer byteBuffer, int i, int i2, int i3);

    void release();

    void setTuningEffect(String str);
}
