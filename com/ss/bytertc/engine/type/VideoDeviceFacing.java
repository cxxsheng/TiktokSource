package com.ss.bytertc.engine.type;

/* loaded from: classes13.dex */
public enum VideoDeviceFacing {
    FRONT(0),
    BACK(1),
    UNKNOWN(2);

    public int value;

    public int value() {
        return this.value;
    }

    public static VideoDeviceFacing fromId(int i) {
        for (VideoDeviceFacing videoDeviceFacing : values()) {
            if (videoDeviceFacing.value() == i) {
                return videoDeviceFacing;
            }
        }
        return null;
    }

    VideoDeviceFacing(int i) {
        this.value = i;
    }
}
