package com.bytedance.locallife.dito.utils;

/* loaded from: classes32.dex */
public enum LinearOrientation {
    ORIENTATION_LEFT("to left"),
    ORIENTATION_RIGHT("to right"),
    ORIENTATION_BOTTOM("to bottom"),
    ORIENTATION_TOP("to top"),
    ORIENTATION_RIGHT_BOTTOM("to right bottom"),
    ORIENTATION_RIGHT_TOP("to right top"),
    ORIENTATION_LEFT_BOTTOM("to left bottom"),
    ORIENTATION_LEFT_TOP("to left top");

    public final String orientation;

    public final String getOrientation() {
        return this.orientation;
    }

    LinearOrientation(String str) {
        this.orientation = str;
    }
}
