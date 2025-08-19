package com.bytedance.ies.ugc.aweme.dito.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes32.dex */
public final class LinearOrientation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LinearOrientation[] $VALUES;
    public static final LinearOrientation ORIENTATION_BOTTOM;
    public static final LinearOrientation ORIENTATION_LEFT;
    public static final LinearOrientation ORIENTATION_LEFT_BOTTOM;
    public static final LinearOrientation ORIENTATION_LEFT_TOP;
    public static final LinearOrientation ORIENTATION_RIGHT;
    public static final LinearOrientation ORIENTATION_RIGHT_BOTTOM;
    public static final LinearOrientation ORIENTATION_RIGHT_TOP;
    public static final LinearOrientation ORIENTATION_TOP;
    public final String orientation;

    public static EnumEntries<LinearOrientation> getEntries() {
        return $ENTRIES;
    }

    public final String getOrientation() {
        return this.orientation;
    }

    public static LinearOrientation[] values() {
        return (LinearOrientation[]) $VALUES.clone();
    }

    static {
        LinearOrientation linearOrientation = new LinearOrientation("ORIENTATION_LEFT", 0, "to left");
        ORIENTATION_LEFT = linearOrientation;
        LinearOrientation linearOrientation2 = new LinearOrientation("ORIENTATION_RIGHT", 1, "to right");
        ORIENTATION_RIGHT = linearOrientation2;
        LinearOrientation linearOrientation3 = new LinearOrientation("ORIENTATION_BOTTOM", 2, "to bottom");
        ORIENTATION_BOTTOM = linearOrientation3;
        LinearOrientation linearOrientation4 = new LinearOrientation("ORIENTATION_TOP", 3, "to top");
        ORIENTATION_TOP = linearOrientation4;
        LinearOrientation linearOrientation5 = new LinearOrientation("ORIENTATION_RIGHT_BOTTOM", 4, "to right bottom");
        ORIENTATION_RIGHT_BOTTOM = linearOrientation5;
        LinearOrientation linearOrientation6 = new LinearOrientation("ORIENTATION_RIGHT_TOP", 5, "to right top");
        ORIENTATION_RIGHT_TOP = linearOrientation6;
        LinearOrientation linearOrientation7 = new LinearOrientation("ORIENTATION_LEFT_BOTTOM", 6, "to left bottom");
        ORIENTATION_LEFT_BOTTOM = linearOrientation7;
        LinearOrientation linearOrientation8 = new LinearOrientation("ORIENTATION_LEFT_TOP", 7, "to left top");
        ORIENTATION_LEFT_TOP = linearOrientation8;
        LinearOrientation[] linearOrientationArr = {linearOrientation, linearOrientation2, linearOrientation3, linearOrientation4, linearOrientation5, linearOrientation6, linearOrientation7, linearOrientation8};
        $VALUES = linearOrientationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(linearOrientationArr);
    }

    public static LinearOrientation valueOf(String str) {
        return (LinearOrientation) Enum.valueOf(LinearOrientation.class, str);
    }

    public LinearOrientation(String str, int i, String str2) {
        this.orientation = str2;
    }
}
