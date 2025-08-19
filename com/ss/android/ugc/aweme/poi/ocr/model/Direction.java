package com.ss.android.ugc.aweme.poi.ocr.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class Direction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Direction[] $VALUES;
    public static final Direction LANDSCAPE;
    public static final Direction PORTRAIT;
    public final int value;

    public static EnumEntries<Direction> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static Direction[] values() {
        return (Direction[]) $VALUES.clone();
    }

    static {
        Direction direction = new Direction("PORTRAIT", 0, 0);
        PORTRAIT = direction;
        Direction direction2 = new Direction("LANDSCAPE", 1, 1);
        LANDSCAPE = direction2;
        Direction[] directionArr = {direction, direction2};
        $VALUES = directionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(directionArr);
    }

    public static Direction valueOf(String str) {
        return (Direction) Enum.valueOf(Direction.class, str);
    }

    public Direction(String str, int i, int i2) {
        this.value = i2;
    }
}
