package com.ss.android.ugc.aweme.search.ai.commonbiz.sse.thread;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class SearchAiJatoTrigger {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchAiJatoTrigger[] $VALUES;
    public static final SearchAiJatoTrigger ON_REQUEST_QUERY;
    public static final SearchAiJatoTrigger PAGE_LAUNCH;

    public static EnumEntries<SearchAiJatoTrigger> getEntries() {
        return $ENTRIES;
    }

    public static SearchAiJatoTrigger[] values() {
        return (SearchAiJatoTrigger[]) $VALUES.clone();
    }

    static {
        SearchAiJatoTrigger searchAiJatoTrigger = new SearchAiJatoTrigger("PAGE_LAUNCH", 0);
        PAGE_LAUNCH = searchAiJatoTrigger;
        SearchAiJatoTrigger searchAiJatoTrigger2 = new SearchAiJatoTrigger("ON_REQUEST_QUERY", 1);
        ON_REQUEST_QUERY = searchAiJatoTrigger2;
        SearchAiJatoTrigger[] searchAiJatoTriggerArr = {searchAiJatoTrigger, searchAiJatoTrigger2};
        $VALUES = searchAiJatoTriggerArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchAiJatoTriggerArr);
    }

    public static SearchAiJatoTrigger valueOf(String str) {
        return (SearchAiJatoTrigger) Enum.valueOf(SearchAiJatoTrigger.class, str);
    }

    public SearchAiJatoTrigger(String str, int i) {
    }
}
