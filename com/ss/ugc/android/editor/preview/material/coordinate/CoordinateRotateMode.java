package com.ss.ugc.android.editor.preview.material.coordinate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class CoordinateRotateMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CoordinateRotateMode[] $VALUES;
    public static final CoordinateRotateMode ANTICLOCKWISE;
    public static final CoordinateRotateMode CLOCKWISE;

    public static EnumEntries<CoordinateRotateMode> getEntries() {
        return $ENTRIES;
    }

    public static CoordinateRotateMode[] values() {
        return (CoordinateRotateMode[]) $VALUES.clone();
    }

    static {
        CoordinateRotateMode coordinateRotateMode = new CoordinateRotateMode("CLOCKWISE", 0);
        CLOCKWISE = coordinateRotateMode;
        CoordinateRotateMode coordinateRotateMode2 = new CoordinateRotateMode("ANTICLOCKWISE", 1);
        ANTICLOCKWISE = coordinateRotateMode2;
        CoordinateRotateMode[] coordinateRotateModeArr = {coordinateRotateMode, coordinateRotateMode2};
        $VALUES = coordinateRotateModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(coordinateRotateModeArr);
    }

    public static CoordinateRotateMode valueOf(String str) {
        return (CoordinateRotateMode) Enum.valueOf(CoordinateRotateMode.class, str);
    }

    public CoordinateRotateMode(String str, int i) {
    }
}
