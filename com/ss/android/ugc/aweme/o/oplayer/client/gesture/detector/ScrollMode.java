package com.ss.android.ugc.aweme.o.oplayer.client.gesture.detector;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ScrollMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScrollMode[] $VALUES;
    public static final ScrollMode DOUBLE;
    public static final ScrollMode SINGLE_HORIZONTAL;
    public static final ScrollMode SINGLE_VERTICAL_LEFT;
    public static final ScrollMode SINGLE_VERTICAL_RIGHT;

    public static EnumEntries<ScrollMode> getEntries() {
        return $ENTRIES;
    }

    public final boolean isDoubleScroll() {
        if (this == DOUBLE) {
            return true;
        }
        return false;
    }

    public static ScrollMode[] values() {
        return (ScrollMode[]) $VALUES.clone();
    }

    static {
        ScrollMode scrollMode = new ScrollMode("SINGLE_HORIZONTAL", 0);
        SINGLE_HORIZONTAL = scrollMode;
        ScrollMode scrollMode2 = new ScrollMode("SINGLE_VERTICAL_LEFT", 1);
        SINGLE_VERTICAL_LEFT = scrollMode2;
        ScrollMode scrollMode3 = new ScrollMode("SINGLE_VERTICAL_RIGHT", 2);
        SINGLE_VERTICAL_RIGHT = scrollMode3;
        ScrollMode scrollMode4 = new ScrollMode("DOUBLE", 3);
        DOUBLE = scrollMode4;
        ScrollMode[] scrollModeArr = {scrollMode, scrollMode2, scrollMode3, scrollMode4};
        $VALUES = scrollModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(scrollModeArr);
    }

    public static ScrollMode valueOf(String str) {
        return (ScrollMode) Enum.valueOf(ScrollMode.class, str);
    }

    public ScrollMode(String str, int i) {
    }
}
