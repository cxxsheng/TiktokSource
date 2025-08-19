package com.ss.android.ugc.aweme.base.vm;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class SearchDescAreaClick {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchDescAreaClick[] $VALUES;
    public static final SearchDescAreaClick CLICK_DESC;

    public static EnumEntries<SearchDescAreaClick> getEntries() {
        return $ENTRIES;
    }

    public static SearchDescAreaClick[] values() {
        return (SearchDescAreaClick[]) $VALUES.clone();
    }

    static {
        SearchDescAreaClick searchDescAreaClick = new SearchDescAreaClick();
        CLICK_DESC = searchDescAreaClick;
        SearchDescAreaClick[] searchDescAreaClickArr = {searchDescAreaClick};
        $VALUES = searchDescAreaClickArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchDescAreaClickArr);
    }

    public static SearchDescAreaClick valueOf(String str) {
        return (SearchDescAreaClick) Enum.valueOf(SearchDescAreaClick.class, str);
    }
}
