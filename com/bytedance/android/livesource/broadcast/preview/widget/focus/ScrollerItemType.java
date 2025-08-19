package com.bytedance.android.livesource.broadcast.preview.widget.focus;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class ScrollerItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ScrollerItemType[] $VALUES;
    public static final ScrollerItemType Empty;
    public static final ScrollerItemType Stick;
    public final String logName;
    public final String title;

    public static EnumEntries<ScrollerItemType> getEntries() {
        return $ENTRIES;
    }

    public final String getLogName() {
        return this.logName;
    }

    public final String getTitle() {
        return this.title;
    }

    public static ScrollerItemType[] values() {
        return (ScrollerItemType[]) $VALUES.clone();
    }

    static {
        ScrollerItemType scrollerItemType = new ScrollerItemType("Empty", 0, "", "none");
        Empty = scrollerItemType;
        ScrollerItemType scrollerItemType2 = new ScrollerItemType("Stick", 1, "特效", "sticker");
        Stick = scrollerItemType2;
        ScrollerItemType[] scrollerItemTypeArr = {scrollerItemType, scrollerItemType2};
        $VALUES = scrollerItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(scrollerItemTypeArr);
    }

    public static ScrollerItemType valueOf(String str) {
        return (ScrollerItemType) Enum.valueOf(ScrollerItemType.class, str);
    }

    public ScrollerItemType(String str, int i, String str2, String str3) {
        this.title = str2;
        this.logName = str3;
    }
}
