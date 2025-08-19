package com.bytedance.skity.graphics;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Direction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Direction[] $VALUES;
    public static final Direction kCCW;
    public static final Direction kCW;

    public static EnumEntries<Direction> getEntries() {
        return $ENTRIES;
    }

    public static Direction[] values() {
        return (Direction[]) $VALUES.clone();
    }

    static {
        Direction direction = new Direction("kCW", 0);
        kCW = direction;
        Direction direction2 = new Direction("kCCW", 1);
        kCCW = direction2;
        Direction[] directionArr = {direction, direction2};
        $VALUES = directionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(directionArr);
    }

    public static Direction valueOf(String str) {
        return (Direction) Enum.valueOf(Direction.class, str);
    }

    public Direction(String str, int i) {
    }
}
