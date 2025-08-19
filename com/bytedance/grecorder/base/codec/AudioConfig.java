package com.bytedance.grecorder.base.codec;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes30.dex */
public class AudioConfig {
    public int sampleRate = 44100;
    public int channelCount = 1;
    public final int LIZ = 2;
    public int bitRate = 576000;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioEncoderConfig{sampleRate=");
        sb.append(this.sampleRate);
        sb.append(", channelCount=");
        sb.append(this.channelCount);
        sb.append(", profile=");
        sb.append(this.LIZ);
        sb.append(", bitRate=");
        sb.append(this.bitRate);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
