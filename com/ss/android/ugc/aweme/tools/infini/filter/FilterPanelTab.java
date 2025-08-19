package com.ss.android.ugc.aweme.tools.infini.filter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class FilterPanelTab {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FilterPanelTab[] $VALUES;
    public static final FilterPanelTab ADJUSTMENT;
    public static final FilterPanelTab FILTER;

    public static EnumEntries<FilterPanelTab> getEntries() {
        return $ENTRIES;
    }

    public static FilterPanelTab[] values() {
        return (FilterPanelTab[]) $VALUES.clone();
    }

    static {
        FilterPanelTab filterPanelTab = new FilterPanelTab("FILTER", 0);
        FILTER = filterPanelTab;
        FilterPanelTab filterPanelTab2 = new FilterPanelTab("ADJUSTMENT", 1);
        ADJUSTMENT = filterPanelTab2;
        FilterPanelTab[] filterPanelTabArr = {filterPanelTab, filterPanelTab2};
        $VALUES = filterPanelTabArr;
        $ENTRIES = EnumEntriesKt.enumEntries(filterPanelTabArr);
    }

    public static FilterPanelTab valueOf(String str) {
        return (FilterPanelTab) Enum.valueOf(FilterPanelTab.class, str);
    }

    public FilterPanelTab(String str, int i) {
    }
}
