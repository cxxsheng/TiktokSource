package com.ss.android.ugc.aweme.tools.infini.filter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class FilterApplyMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FilterApplyMode[] $VALUES;
    public static final FilterApplyMode ALL;
    public static final FilterApplyMode SEPARATE;

    public static EnumEntries<FilterApplyMode> getEntries() {
        return $ENTRIES;
    }

    public static FilterApplyMode[] values() {
        return (FilterApplyMode[]) $VALUES.clone();
    }

    static {
        FilterApplyMode filterApplyMode = new FilterApplyMode("ALL", 0);
        ALL = filterApplyMode;
        FilterApplyMode filterApplyMode2 = new FilterApplyMode("SEPARATE", 1);
        SEPARATE = filterApplyMode2;
        FilterApplyMode[] filterApplyModeArr = {filterApplyMode, filterApplyMode2};
        $VALUES = filterApplyModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(filterApplyModeArr);
    }

    public static FilterApplyMode valueOf(String str) {
        return (FilterApplyMode) Enum.valueOf(FilterApplyMode.class, str);
    }

    public FilterApplyMode(String str, int i) {
    }
}
