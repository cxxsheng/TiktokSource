package com.ss.bytertc.engine.live;

/* loaded from: classes8.dex */
public enum MixedStreamAudioCodecType {
    MIXED_STREAM_AUDIO_CODEC_TYPE_AAC("AAC");

    public String audioCodecType;

    public String getValue() {
        return this.audioCodecType;
    }

    MixedStreamAudioCodecType(String str) {
        this.audioCodecType = str;
    }
}
