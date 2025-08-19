package com.bytedance.android.shopping.new_cart.eventcenter.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class ScrollMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScrollMode[] $VALUES;
    public static final ScrollMode BOTTOM;
    public static final ScrollMode CENTER;
    public static final ScrollMode TOP;

    public static EnumEntries<ScrollMode> getEntries() {
        return $ENTRIES;
    }

    public static ScrollMode[] values() {
        return (ScrollMode[]) $VALUES.clone();
    }

    static {
        ScrollMode scrollMode = new ScrollMode("TOP", 0);
        TOP = scrollMode;
        ScrollMode scrollMode2 = new ScrollMode("CENTER", 1);
        CENTER = scrollMode2;
        ScrollMode scrollMode3 = new ScrollMode("BOTTOM", 2);
        BOTTOM = scrollMode3;
        ScrollMode[] scrollModeArr = {scrollMode, scrollMode2, scrollMode3};
        $VALUES = scrollModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(scrollModeArr);
    }

    public static ScrollMode valueOf(String str) {
        return (ScrollMode) Enum.valueOf(ScrollMode.class, str);
    }

    public ScrollMode(String str, int i) {
    }
}
