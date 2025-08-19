package com.ss.android.ugc.aweme.feed.bottombar.operation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class Side {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Side[] $VALUES;
    public static final Side LEFT;
    public static final Side RIGHT;

    public static EnumEntries<Side> getEntries() {
        return $ENTRIES;
    }

    public static Side[] values() {
        return (Side[]) $VALUES.clone();
    }

    static {
        Side side = new Side("RIGHT", 0);
        RIGHT = side;
        Side side2 = new Side("LEFT", 1);
        LEFT = side2;
        Side[] sideArr = {side, side2};
        $VALUES = sideArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sideArr);
    }

    public static Side valueOf(String str) {
        return (Side) Enum.valueOf(Side.class, str);
    }

    public Side(String str, int i) {
    }
}
