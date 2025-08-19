package com.ss.android.ugc.aweme.lvideo.theater.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class PageEntityType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PageEntityType[] $VALUES;
    public static final PageEntityType Channel;
    public static final PageEntityType Page;
    public final int value;

    public static EnumEntries<PageEntityType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PageEntityType[] values() {
        return (PageEntityType[]) $VALUES.clone();
    }

    static {
        PageEntityType pageEntityType = new PageEntityType("Channel", 0, 5);
        Channel = pageEntityType;
        PageEntityType pageEntityType2 = new PageEntityType("Page", 1, 6);
        Page = pageEntityType2;
        PageEntityType[] pageEntityTypeArr = {pageEntityType, pageEntityType2};
        $VALUES = pageEntityTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pageEntityTypeArr);
    }

    public static PageEntityType valueOf(String str) {
        return (PageEntityType) Enum.valueOf(PageEntityType.class, str);
    }

    public PageEntityType(String str, int i, int i2) {
        this.value = i2;
    }
}
