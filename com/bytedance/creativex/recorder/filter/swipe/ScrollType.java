package com.bytedance.creativex.recorder.filter.swipe;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class ScrollType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScrollType[] $VALUES;
    public static final ScrollType LEFT;
    public static final ScrollType RIGHT;

    public static EnumEntries<ScrollType> getEntries() {
        return $ENTRIES;
    }

    public static ScrollType[] values() {
        return (ScrollType[]) $VALUES.clone();
    }

    static {
        ScrollType scrollType = new ScrollType("LEFT", 0);
        LEFT = scrollType;
        ScrollType scrollType2 = new ScrollType("RIGHT", 1);
        RIGHT = scrollType2;
        ScrollType[] scrollTypeArr = {scrollType, scrollType2};
        $VALUES = scrollTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(scrollTypeArr);
    }

    public static ScrollType valueOf(String str) {
        return (ScrollType) Enum.valueOf(ScrollType.class, str);
    }

    public ScrollType(String str, int i) {
    }
}
