package com.ss.android.ugc.aweme.shortvideo.scan.record.orientation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes21.dex */
public final class ScreenDirection {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScreenDirection[] $VALUES;
    public static final ScreenDirection LEFT_HORIZONTAL;
    public static final ScreenDirection RIGHT_HORIZONTAL;
    public static final ScreenDirection UNKNOWN;
    public static final ScreenDirection VERTICAL;
    public static final ScreenDirection VERTICAL_INVERSE;
    public final int degree;

    public static EnumEntries<ScreenDirection> getEntries() {
        return $ENTRIES;
    }

    public final int getDegree() {
        return this.degree;
    }

    public static ScreenDirection[] values() {
        return (ScreenDirection[]) $VALUES.clone();
    }

    static {
        ScreenDirection screenDirection = new ScreenDirection("VERTICAL", 0, 0);
        VERTICAL = screenDirection;
        ScreenDirection screenDirection2 = new ScreenDirection("LEFT_HORIZONTAL", 1, 270);
        LEFT_HORIZONTAL = screenDirection2;
        ScreenDirection screenDirection3 = new ScreenDirection("RIGHT_HORIZONTAL", 2, 90);
        RIGHT_HORIZONTAL = screenDirection3;
        ScreenDirection screenDirection4 = new ScreenDirection("VERTICAL_INVERSE", 3, 180);
        VERTICAL_INVERSE = screenDirection4;
        ScreenDirection screenDirection5 = new ScreenDirection("UNKNOWN", 4, 0);
        UNKNOWN = screenDirection5;
        ScreenDirection[] screenDirectionArr = {screenDirection, screenDirection2, screenDirection3, screenDirection4, screenDirection5};
        $VALUES = screenDirectionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(screenDirectionArr);
    }

    public static ScreenDirection valueOf(String str) {
        return (ScreenDirection) Enum.valueOf(ScreenDirection.class, str);
    }

    public ScreenDirection(String str, int i, int i2) {
        this.degree = i2;
    }
}
