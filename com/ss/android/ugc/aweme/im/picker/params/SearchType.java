package com.ss.android.ugc.aweme.im.picker.params;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class SearchType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchType[] $VALUES;
    public static final SearchType NORMAL;
    public static final SearchType WIDEN;

    public static EnumEntries<SearchType> getEntries() {
        return $ENTRIES;
    }

    public static SearchType[] values() {
        return (SearchType[]) $VALUES.clone();
    }

    static {
        SearchType searchType = new SearchType("NORMAL", 0);
        NORMAL = searchType;
        SearchType searchType2 = new SearchType("WIDEN", 1);
        WIDEN = searchType2;
        SearchType[] searchTypeArr = {searchType, searchType2};
        $VALUES = searchTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchTypeArr);
    }

    public static SearchType valueOf(String str) {
        return (SearchType) Enum.valueOf(SearchType.class, str);
    }

    public SearchType(String str, int i) {
    }
}
