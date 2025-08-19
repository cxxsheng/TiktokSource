package com.ss.android.ugc.aweme.homepage.caption;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ExpansionDirection {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExpansionDirection[] $VALUES;
    public static final ExpansionDirection LEFT_TO_RIGHT;
    public static final ExpansionDirection RIGHT_TO_LEFT;

    public static EnumEntries<ExpansionDirection> getEntries() {
        return $ENTRIES;
    }

    public static ExpansionDirection[] values() {
        return (ExpansionDirection[]) $VALUES.clone();
    }

    static {
        ExpansionDirection expansionDirection = new ExpansionDirection("LEFT_TO_RIGHT", 0);
        LEFT_TO_RIGHT = expansionDirection;
        ExpansionDirection expansionDirection2 = new ExpansionDirection("RIGHT_TO_LEFT", 1);
        RIGHT_TO_LEFT = expansionDirection2;
        ExpansionDirection[] expansionDirectionArr = {expansionDirection, expansionDirection2};
        $VALUES = expansionDirectionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(expansionDirectionArr);
    }

    public static ExpansionDirection valueOf(String str) {
        return (ExpansionDirection) Enum.valueOf(ExpansionDirection.class, str);
    }

    public ExpansionDirection(String str, int i) {
    }
}
