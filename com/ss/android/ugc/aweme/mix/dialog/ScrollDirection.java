package com.ss.android.ugc.aweme.mix.dialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ScrollDirection {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScrollDirection[] $VALUES;
    public static final ScrollDirection DOWN;
    public static final ScrollDirection NONE;
    public static final ScrollDirection UP;
    public final String value;

    public static EnumEntries<ScrollDirection> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ScrollDirection[] values() {
        return (ScrollDirection[]) $VALUES.clone();
    }

    static {
        ScrollDirection scrollDirection = new ScrollDirection("NONE", 0, "");
        NONE = scrollDirection;
        ScrollDirection scrollDirection2 = new ScrollDirection("UP", 1, "up");
        UP = scrollDirection2;
        ScrollDirection scrollDirection3 = new ScrollDirection("DOWN", 2, "down");
        DOWN = scrollDirection3;
        ScrollDirection[] scrollDirectionArr = {scrollDirection, scrollDirection2, scrollDirection3};
        $VALUES = scrollDirectionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(scrollDirectionArr);
    }

    public static ScrollDirection valueOf(String str) {
        return (ScrollDirection) Enum.valueOf(ScrollDirection.class, str);
    }

    public ScrollDirection(String str, int i, String str2) {
        this.value = str2;
    }
}
