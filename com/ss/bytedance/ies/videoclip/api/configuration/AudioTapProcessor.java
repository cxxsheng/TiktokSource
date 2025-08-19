package com.ss.bytedance.ies.videoclip.api.configuration;

import com.ss.bytedance.ies.videoclip.api.decoder.AudioInfo;
import com.ss.bytedance.ies.videoclip.base.CMTime;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public interface AudioTapProcessor {
    ByteBuffer processAudioPCM(CMTime cMTime, ByteBuffer byteBuffer, AudioInfo audioInfo);

    void release();
}
