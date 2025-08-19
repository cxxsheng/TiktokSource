package com.ss.bytertc.engine.utils;

import com.ss.bytertc.engine.data.AudioChannel;
import com.ss.bytertc.engine.data.AudioFrameType;
import com.ss.bytertc.engine.data.AudioSampleRate;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public interface IAudioFrame {
    AudioChannel channel();

    int data_size();

    int extraInfoSize();

    AudioFrameType frame_type();

    ByteBuffer getDataBuffer();

    ByteBuffer getExtraInfo();

    void release();

    AudioSampleRate sample_rate();

    int setExtraInfo(ByteBuffer byteBuffer);

    long timestamp_us();
}
