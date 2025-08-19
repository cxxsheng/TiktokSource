package com.ss.bytertc.engine.data;

/* loaded from: classes31.dex */
public enum VideoCodecType {
    VIDEO_CODEC_TYPE_AUTO(0),
    VIDEO_CODEC_TYPE_H264(1),
    VIDEO_CODEC_TYPE_BYTEVC1(2),
    VIDEO_CODEC_TYPE_VP8(3);

    public int value;

    public int value() {
        return this.value;
    }

    public static VideoCodecType fromId(int i) {
        for (VideoCodecType videoCodecType : values()) {
            if (videoCodecType.value() == i) {
                return videoCodecType;
            }
        }
        return null;
    }

    VideoCodecType(int i) {
        this.value = i;
    }
}
