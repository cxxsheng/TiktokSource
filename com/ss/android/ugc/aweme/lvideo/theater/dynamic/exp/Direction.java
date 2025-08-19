package com.ss.android.ugc.aweme.lvideo.theater.dynamic.exp;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class Direction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Direction[] $VALUES;
    public static final Direction BOTTOM;
    public static final Direction LEFT;
    public static final Direction RIGHT;
    public static final Direction TOP;

    public static EnumEntries<Direction> getEntries() {
        return $ENTRIES;
    }

    public static Direction[] values() {
        return (Direction[]) $VALUES.clone();
    }

    static {
        Direction direction = new Direction("LEFT", 0);
        LEFT = direction;
        Direction direction2 = new Direction("TOP", 1);
        TOP = direction2;
        Direction direction3 = new Direction("RIGHT", 2);
        RIGHT = direction3;
        Direction direction4 = new Direction("BOTTOM", 3);
        BOTTOM = direction4;
        Direction[] directionArr = {direction, direction2, direction3, direction4};
        $VALUES = directionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(directionArr);
    }

    public static Direction valueOf(String str) {
        return (Direction) Enum.valueOf(Direction.class, str);
    }

    public Direction(String str, int i) {
    }
}
