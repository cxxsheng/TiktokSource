package com.ss.bytertc.engine.live;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public class MixedStreamAudioConfig {
    public MixedStreamAudioCodecType audioCodec = MixedStreamAudioCodecType.MIXED_STREAM_AUDIO_CODEC_TYPE_AAC;
    public int bitrate = 64;
    public int sampleRate = 48000;
    public int channels = 2;
    public MixedStreamAudioProfile audioProfile = MixedStreamAudioProfile.MIXED_STREAM_AUDIO_PROFILE_LC;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MixedStreamAudioConfig{audioProfile='");
        sb.append(this.audioProfile);
        sb.append('\'');
        sb.append(", channels=");
        sb.append(this.channels);
        sb.append(", sampleRate=");
        sb.append(this.sampleRate);
        sb.append(", bitrate=");
        sb.append(this.bitrate);
        sb.append(", audioCodec=");
        sb.append(this.audioCodec);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
