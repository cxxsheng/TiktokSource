package com.ss.android.ugc.aweme.tools.infini.cover.selector.views;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class ScrollDirection {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScrollDirection[] $VALUES;
    public static final ScrollDirection SLIDE_DOWN;
    public static final ScrollDirection SLIDE_LEFT;
    public static final ScrollDirection SLIDE_RIGHT;
    public static final ScrollDirection SLIDE_UP;
    public static final ScrollDirection TOUCH_DOWN;

    public static EnumEntries<ScrollDirection> getEntries() {
        return $ENTRIES;
    }

    public static ScrollDirection[] values() {
        return (ScrollDirection[]) $VALUES.clone();
    }

    static {
        ScrollDirection scrollDirection = new ScrollDirection("SLIDE_UP", 0);
        SLIDE_UP = scrollDirection;
        ScrollDirection scrollDirection2 = new ScrollDirection("SLIDE_DOWN", 1);
        SLIDE_DOWN = scrollDirection2;
        ScrollDirection scrollDirection3 = new ScrollDirection("SLIDE_LEFT", 2);
        SLIDE_LEFT = scrollDirection3;
        ScrollDirection scrollDirection4 = new ScrollDirection("SLIDE_RIGHT", 3);
        SLIDE_RIGHT = scrollDirection4;
        ScrollDirection scrollDirection5 = new ScrollDirection("TOUCH_DOWN", 4);
        TOUCH_DOWN = scrollDirection5;
        ScrollDirection[] scrollDirectionArr = {scrollDirection, scrollDirection2, scrollDirection3, scrollDirection4, scrollDirection5};
        $VALUES = scrollDirectionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(scrollDirectionArr);
    }

    public static ScrollDirection valueOf(String str) {
        return (ScrollDirection) Enum.valueOf(ScrollDirection.class, str);
    }

    public ScrollDirection(String str, int i) {
    }
}
