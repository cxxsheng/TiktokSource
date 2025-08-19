package com.ss.ugc.android.editor.base.theme.resource;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class Position {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Position[] $VALUES;
    public static final Position DOWN;
    public static final Position UP;

    public static EnumEntries<Position> getEntries() {
        return $ENTRIES;
    }

    public static Position[] values() {
        return (Position[]) $VALUES.clone();
    }

    static {
        Position position = new Position("UP", 0);
        UP = position;
        Position position2 = new Position("DOWN", 1);
        DOWN = position2;
        Position[] positionArr = {position, position2};
        $VALUES = positionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(positionArr);
    }

    public static Position valueOf(String str) {
        return (Position) Enum.valueOf(Position.class, str);
    }

    public Position(String str, int i) {
    }
}
