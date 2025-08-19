package com.ss.android.ugc.aweme.discover.ui.status;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class SearchStatusName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchStatusName[] $VALUES;
    public static final SearchStatusName EMPTY;
    public static final SearchStatusName HIT_CORE_TABLE;
    public static final SearchStatusName LIMIT;
    public static final SearchStatusName NEED_LOGIN;
    public static final SearchStatusName NETWORK_ERROR;
    public static final SearchStatusName SENSITIVE;
    public final int type;

    public static EnumEntries<SearchStatusName> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static SearchStatusName[] values() {
        return (SearchStatusName[]) $VALUES.clone();
    }

    static {
        SearchStatusName searchStatusName = new SearchStatusName("NEED_LOGIN", 0, 1);
        NEED_LOGIN = searchStatusName;
        SearchStatusName searchStatusName2 = new SearchStatusName("LIMIT", 1, 2);
        LIMIT = searchStatusName2;
        SearchStatusName searchStatusName3 = new SearchStatusName("EMPTY", 2, 3);
        EMPTY = searchStatusName3;
        SearchStatusName searchStatusName4 = new SearchStatusName("SENSITIVE", 3, 4);
        SENSITIVE = searchStatusName4;
        SearchStatusName searchStatusName5 = new SearchStatusName("HIT_CORE_TABLE", 4, 5);
        HIT_CORE_TABLE = searchStatusName5;
        SearchStatusName searchStatusName6 = new SearchStatusName("NETWORK_ERROR", 5, 6);
        NETWORK_ERROR = searchStatusName6;
        SearchStatusName[] searchStatusNameArr = {searchStatusName, searchStatusName2, searchStatusName3, searchStatusName4, searchStatusName5, searchStatusName6};
        $VALUES = searchStatusNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchStatusNameArr);
    }

    public static SearchStatusName valueOf(String str) {
        return (SearchStatusName) Enum.valueOf(SearchStatusName.class, str);
    }

    public SearchStatusName(String str, int i, int i2) {
        this.type = i2;
    }
}
