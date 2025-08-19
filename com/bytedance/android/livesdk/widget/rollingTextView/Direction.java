package com.bytedance.android.livesdk.widget.rollingTextView;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Direction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Direction[] $VALUES;
    public static final Direction SCROLL_DOWN;
    public static final Direction SCROLL_UP;
    public final int orientation = 1;
    public final int value;

    public static EnumEntries<Direction> getEntries() {
        return $ENTRIES;
    }

    public final int getOrientation() {
        return this.orientation;
    }

    public final int getValue() {
        return this.value;
    }

    public static Direction[] values() {
        return (Direction[]) $VALUES.clone();
    }

    static {
        Direction direction = new Direction("SCROLL_UP", 0, -1);
        SCROLL_UP = direction;
        Direction direction2 = new Direction("SCROLL_DOWN", 1, 1);
        SCROLL_DOWN = direction2;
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
