package com.ss.android.ugc.gamora.editor.filter.core;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes24.dex */
public final class FilterItemIconStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FilterItemIconStyle[] $VALUES;
    public static final FilterItemIconStyle Circle;
    public static final FilterItemIconStyle Rect;

    public static EnumEntries<FilterItemIconStyle> getEntries() {
        return $ENTRIES;
    }

    public static FilterItemIconStyle[] values() {
        return (FilterItemIconStyle[]) $VALUES.clone();
    }

    static {
        FilterItemIconStyle filterItemIconStyle = new FilterItemIconStyle("Circle", 0);
        Circle = filterItemIconStyle;
        FilterItemIconStyle filterItemIconStyle2 = new FilterItemIconStyle("Rect", 1);
        Rect = filterItemIconStyle2;
        FilterItemIconStyle[] filterItemIconStyleArr = {filterItemIconStyle, filterItemIconStyle2};
        $VALUES = filterItemIconStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(filterItemIconStyleArr);
    }

    public static FilterItemIconStyle valueOf(String str) {
        return (FilterItemIconStyle) Enum.valueOf(FilterItemIconStyle.class, str);
    }

    public FilterItemIconStyle(String str, int i) {
    }
}
