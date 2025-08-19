package com.ss.bytertc.engine.data;

/* loaded from: classes30.dex */
public enum VideoOrientation {
    ADAPTIVE(0),
    PORTRAIT(1),
    LANDSCAPE(2);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        int i = this.value;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return "";
                }
                return "kVideoOrientationLandscape";
            }
            return "kVideoOrientationPortrait";
        }
        return "kVideoOrientationAdaptive";
    }

    public static VideoOrientation fromId(int i) {
        for (VideoOrientation videoOrientation : values()) {
            if (videoOrientation.value() == i) {
                return videoOrientation;
            }
        }
        return null;
    }

    VideoOrientation(int i) {
        this.value = i;
    }
}
