package com.bytedance.codecx.video;

/* loaded from: classes43.dex */
public enum CodecXVideoCodecStandard {
    H264(0),
    ByteVC1(1),
    Unknown(2),
    VP8(8),
    VP9(9),
    AV1(10);

    public final int value;

    public int toInt() {
        return this.value;
    }

    public String mimeType() {
        int i = this.value;
        if (i != 1) {
            if (i != 8) {
                if (i != 10) {
                    return "video/avc";
                }
                return "video/av01";
            }
            return "video/x-vnd.on2.vp8";
        }
        return "video/hevc";
    }

    public static CodecXVideoCodecStandard fromValue(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 8) {
                    if (i != 10) {
                        return H264;
                    }
                    return AV1;
                }
                return VP8;
            }
            return ByteVC1;
        }
        return H264;
    }

    CodecXVideoCodecStandard(int i) {
        this.value = i;
    }
}
