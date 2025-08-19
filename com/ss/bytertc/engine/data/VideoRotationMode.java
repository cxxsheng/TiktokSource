package com.ss.bytertc.engine.data;

/* loaded from: classes45.dex */
public enum VideoRotationMode {
    FOLLOW_APP(0),
    FOLLOW_GSENSOR(1);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        if (this == FOLLOW_GSENSOR) {
            return "kVideoRotationModeFollowGSensor";
        }
        return "kVideoRotationModeFollowApp";
    }

    public static VideoRotationMode fromId(int i) {
        for (VideoRotationMode videoRotationMode : values()) {
            if (videoRotationMode.value() == i) {
                return videoRotationMode;
            }
        }
        return null;
    }

    VideoRotationMode(int i) {
        this.value = i;
    }
}
