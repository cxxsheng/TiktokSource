package com.ss.android.ugc.aweme.rank.api.search.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SearchAdOutFeedRankStatusEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchAdOutFeedRankStatusEnum[] $VALUES;
    public static final SearchAdOutFeedRankStatusEnum CANCEL;
    public static final SearchAdOutFeedRankStatusEnum FAILED;
    public static final SearchAdOutFeedRankStatusEnum NO_TRIGGER;
    public static final SearchAdOutFeedRankStatusEnum RUNNING;
    public static final SearchAdOutFeedRankStatusEnum SUCCESS;

    public static EnumEntries<SearchAdOutFeedRankStatusEnum> getEntries() {
        return $ENTRIES;
    }

    public static SearchAdOutFeedRankStatusEnum[] values() {
        return (SearchAdOutFeedRankStatusEnum[]) $VALUES.clone();
    }

    static {
        SearchAdOutFeedRankStatusEnum searchAdOutFeedRankStatusEnum = new SearchAdOutFeedRankStatusEnum("NO_TRIGGER", 0);
        NO_TRIGGER = searchAdOutFeedRankStatusEnum;
        SearchAdOutFeedRankStatusEnum searchAdOutFeedRankStatusEnum2 = new SearchAdOutFeedRankStatusEnum("RUNNING", 1);
        RUNNING = searchAdOutFeedRankStatusEnum2;
        SearchAdOutFeedRankStatusEnum searchAdOutFeedRankStatusEnum3 = new SearchAdOutFeedRankStatusEnum("CANCEL", 2);
        CANCEL = searchAdOutFeedRankStatusEnum3;
        SearchAdOutFeedRankStatusEnum searchAdOutFeedRankStatusEnum4 = new SearchAdOutFeedRankStatusEnum("SUCCESS", 3);
        SUCCESS = searchAdOutFeedRankStatusEnum4;
        SearchAdOutFeedRankStatusEnum searchAdOutFeedRankStatusEnum5 = new SearchAdOutFeedRankStatusEnum("FAILED", 4);
        FAILED = searchAdOutFeedRankStatusEnum5;
        SearchAdOutFeedRankStatusEnum[] searchAdOutFeedRankStatusEnumArr = {searchAdOutFeedRankStatusEnum, searchAdOutFeedRankStatusEnum2, searchAdOutFeedRankStatusEnum3, searchAdOutFeedRankStatusEnum4, searchAdOutFeedRankStatusEnum5};
        $VALUES = searchAdOutFeedRankStatusEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchAdOutFeedRankStatusEnumArr);
    }

    public static SearchAdOutFeedRankStatusEnum valueOf(String str) {
        return (SearchAdOutFeedRankStatusEnum) Enum.valueOf(SearchAdOutFeedRankStatusEnum.class, str);
    }

    public SearchAdOutFeedRankStatusEnum(String str, int i) {
    }
}
