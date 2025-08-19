package com.bytedance.codecx.video;

/* loaded from: classes8.dex */
public enum CodecXVideoRotation {
    VIDEO_ROTATION_0(0),
    VIDEO_ROTATION_90(90),
    VIDEO_ROTATION_180(180),
    VIDEO_ROTATION_270(270);

    public int value;

    public int value() {
        return this.value;
    }

    public static CodecXVideoRotation fromId(int i) {
        if (i != 0) {
            if (i != 90) {
                if (i != 180) {
                    if (i != 270) {
                        return null;
                    }
                    return VIDEO_ROTATION_270;
                }
                return VIDEO_ROTATION_180;
            }
            return VIDEO_ROTATION_90;
        }
        return VIDEO_ROTATION_0;
    }

    CodecXVideoRotation(int i) {
        this.value = i;
    }
}
