package com.bytedance.android.shopping.store.home.preload.resource;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class PageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PageType[] $VALUES;
    public static final PageType DEFAULT;
    public static final PageType FEATURED;
    public static final PageType ISV;
    public static final PageType TAB_KIT;
    public final int pageType;

    public static EnumEntries<PageType> getEntries() {
        return $ENTRIES;
    }

    public final int getPageType() {
        return this.pageType;
    }

    public static PageType[] values() {
        return (PageType[]) $VALUES.clone();
    }

    static {
        PageType pageType = new PageType("DEFAULT", 0, 0);
        DEFAULT = pageType;
        PageType pageType2 = new PageType("ISV", 1, 1);
        ISV = pageType2;
        PageType pageType3 = new PageType("FEATURED", 2, 2);
        FEATURED = pageType3;
        PageType pageType4 = new PageType("TAB_KIT", 3, 3);
        TAB_KIT = pageType4;
        PageType[] pageTypeArr = {pageType, pageType2, pageType3, pageType4};
        $VALUES = pageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pageTypeArr);
    }

    public static PageType valueOf(String str) {
        return (PageType) Enum.valueOf(PageType.class, str);
    }

    public PageType(String str, int i, int i2) {
        this.pageType = i2;
    }
}
