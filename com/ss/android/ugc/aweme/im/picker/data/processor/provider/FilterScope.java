package com.ss.android.ugc.aweme.im.picker.data.processor.provider;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class FilterScope {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FilterScope[] $VALUES;
    public static final FilterScope PAGE;
    public static final FilterScope SEGMENT;

    public static EnumEntries<FilterScope> getEntries() {
        return $ENTRIES;
    }

    public static FilterScope[] values() {
        return (FilterScope[]) $VALUES.clone();
    }

    static {
        FilterScope filterScope = new FilterScope("PAGE", 0);
        PAGE = filterScope;
        FilterScope filterScope2 = new FilterScope("SEGMENT", 1);
        SEGMENT = filterScope2;
        FilterScope[] filterScopeArr = {filterScope, filterScope2};
        $VALUES = filterScopeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(filterScopeArr);
    }

    public static FilterScope valueOf(String str) {
        return (FilterScope) Enum.valueOf(FilterScope.class, str);
    }

    public FilterScope(String str, int i) {
    }
}
