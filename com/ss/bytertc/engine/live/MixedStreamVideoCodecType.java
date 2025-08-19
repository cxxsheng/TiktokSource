package com.ss.bytertc.engine.live;

/* loaded from: classes8.dex */
public enum MixedStreamVideoCodecType {
    MIXED_STREAM_VIDEO_CODEC_TYPE_H264("H264"),
    MIXED_STREAM_VIDEO_CODEC_TYPE_BYTEVC1("ByteVC1");

    public String videoCodecType;

    public String getValue() {
        return this.videoCodecType;
    }

    MixedStreamVideoCodecType(String str) {
        this.videoCodecType = str;
    }
}
