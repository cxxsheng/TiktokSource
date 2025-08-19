package com.bytedance.android.shopping.store.hybridproduct.dto;

import X.C0ULL;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Position {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Position[] $VALUES;
    public static final Position BOTTOM;
    public static final C0ULL Companion;
    public static final Position LEFT;
    public static final Position RIGHT;
    public static final Position TOP;
    public final int direction;

    public static EnumEntries<Position> getEntries() {
        return $ENTRIES;
    }

    public final int getDirection() {
        return this.direction;
    }

    public static Position[] values() {
        return (Position[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0ULL] */
    static {
        Position position = new Position("LEFT", 0, 1);
        LEFT = position;
        Position position2 = new Position("RIGHT", 1, 2);
        RIGHT = position2;
        Position position3 = new Position("TOP", 2, 3);
        TOP = position3;
        Position position4 = new Position("BOTTOM", 3, 4);
        BOTTOM = position4;
        Position[] positionArr = {position, position2, position3, position4};
        $VALUES = positionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(positionArr);
        Companion = new Object() { // from class: X.0ULL
        };
    }

    public static Position valueOf(String str) {
        return (Position) Enum.valueOf(Position.class, str);
    }

    public Position(String str, int i, int i2) {
        this.direction = i2;
    }
}
