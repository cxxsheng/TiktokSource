package com.ss.android.ugc.aweme.commerce_challenge_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PageType[] $VALUES;
    public static final PageType TYPE_COMMERCE;
    public static final PageType TYPE_NORMAL;

    public static EnumEntries<PageType> getEntries() {
        return $ENTRIES;
    }

    public static PageType[] values() {
        return (PageType[]) $VALUES.clone();
    }

    static {
        PageType pageType = new PageType("TYPE_NORMAL", 0);
        TYPE_NORMAL = pageType;
        PageType pageType2 = new PageType("TYPE_COMMERCE", 1);
        TYPE_COMMERCE = pageType2;
        PageType[] pageTypeArr = {pageType, pageType2};
        $VALUES = pageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(pageTypeArr);
    }

    public static PageType valueOf(String str) {
        return (PageType) Enum.valueOf(PageType.class, str);
    }

    public PageType(String str, int i) {
    }
}
