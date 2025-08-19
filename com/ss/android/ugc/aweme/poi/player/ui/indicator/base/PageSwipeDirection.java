package com.ss.android.ugc.aweme.poi.player.ui.indicator.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PageSwipeDirection {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PageSwipeDirection[] $VALUES;
    public static final PageSwipeDirection PAGE_SWIPE_DIRECTION_IDLE;
    public static final PageSwipeDirection PAGE_SWIPE_DIRECTION_LEFT;
    public static final PageSwipeDirection PAGE_SWIPE_DIRECTION_RIGHT;
    public final int direction;

    public static EnumEntries<PageSwipeDirection> getEntries() {
        return $ENTRIES;
    }

    public final int getDirection() {
        return this.direction;
    }

    public static PageSwipeDirection[] values() {
        return (PageSwipeDirection[]) $VALUES.clone();
    }

    static {
        PageSwipeDirection pageSwipeDirection = new PageSwipeDirection("PAGE_SWIPE_DIRECTION_IDLE", 0, -1);
        PAGE_SWIPE_DIRECTION_IDLE = pageSwipeDirection;
        PageSwipeDirection pageSwipeDirection2 = new PageSwipeDirection("PAGE_SWIPE_DIRECTION_LEFT", 1, 0);
        PAGE_SWIPE_DIRECTION_LEFT = pageSwipeDirection2;
        PageSwipeDirection pageSwipeDirection3 = new PageSwipeDirection("PAGE_SWIPE_DIRECTION_RIGHT", 2, 1);
        PAGE_SWIPE_DIRECTION_RIGHT = pageSwipeDirection3;
        PageSwipeDirection[] pageSwipeDirectionArr = {pageSwipeDirection, pageSwipeDirection2, pageSwipeDirection3};
        $VALUES = pageSwipeDirectionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pageSwipeDirectionArr);
    }

    public static PageSwipeDirection valueOf(String str) {
        return (PageSwipeDirection) Enum.valueOf(PageSwipeDirection.class, str);
    }

    public PageSwipeDirection(String str, int i, int i2) {
        this.direction = i2;
    }
}
