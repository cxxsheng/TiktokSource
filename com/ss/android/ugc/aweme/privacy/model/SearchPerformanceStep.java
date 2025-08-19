package com.ss.android.ugc.aweme.privacy.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class SearchPerformanceStep {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchPerformanceStep[] $VALUES;
    public static final SearchPerformanceStep LOAD_SEARCH_RESULT;
    public static final SearchPerformanceStep LOAD_SEARCH_START;

    public static EnumEntries<SearchPerformanceStep> getEntries() {
        return $ENTRIES;
    }

    public static SearchPerformanceStep[] values() {
        return (SearchPerformanceStep[]) $VALUES.clone();
    }

    static {
        SearchPerformanceStep searchPerformanceStep = new SearchPerformanceStep("LOAD_SEARCH_START", 0);
        LOAD_SEARCH_START = searchPerformanceStep;
        SearchPerformanceStep searchPerformanceStep2 = new SearchPerformanceStep("LOAD_SEARCH_RESULT", 1);
        LOAD_SEARCH_RESULT = searchPerformanceStep2;
        SearchPerformanceStep[] searchPerformanceStepArr = {searchPerformanceStep, searchPerformanceStep2};
        $VALUES = searchPerformanceStepArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchPerformanceStepArr);
    }

    public static SearchPerformanceStep valueOf(String str) {
        return (SearchPerformanceStep) Enum.valueOf(SearchPerformanceStep.class, str);
    }

    public SearchPerformanceStep(String str, int i) {
    }
}
