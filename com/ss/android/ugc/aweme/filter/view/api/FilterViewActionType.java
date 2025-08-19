package com.ss.android.ugc.aweme.filter.view.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class FilterViewActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FilterViewActionType[] $VALUES;
    public static final FilterViewActionType APPLY_TO_ALL_CLICK;
    public static final FilterViewActionType CLEAR_MODE_CLICK;
    public static final FilterViewActionType CUSTOM_BOTTOM_RIGHT_BTN_CLICK;
    public static final FilterViewActionType FILTER_BOX_ENTRANCE_CLICK;
    public static final FilterViewActionType FILTER_CLICK;
    public static final FilterViewActionType FILTER_SHOW;
    public static final FilterViewActionType OUTSIDE_TOUCH;
    public static final FilterViewActionType TAB_CLICK;
    public static final FilterViewActionType TITLE_BAR_ADJUSTMENT_CLICK;
    public static final FilterViewActionType TITLE_BAR_CANCEL_CLICK;
    public static final FilterViewActionType TITLE_BAR_CONFIRM_CLICK;

    public static EnumEntries<FilterViewActionType> getEntries() {
        return $ENTRIES;
    }

    public static FilterViewActionType[] values() {
        return (FilterViewActionType[]) $VALUES.clone();
    }

    static {
        FilterViewActionType filterViewActionType = new FilterViewActionType("FILTER_BOX_ENTRANCE_CLICK", 0);
        FILTER_BOX_ENTRANCE_CLICK = filterViewActionType;
        FilterViewActionType filterViewActionType2 = new FilterViewActionType("CLEAR_MODE_CLICK", 1);
        CLEAR_MODE_CLICK = filterViewActionType2;
        FilterViewActionType filterViewActionType3 = new FilterViewActionType("OUTSIDE_TOUCH", 2);
        OUTSIDE_TOUCH = filterViewActionType3;
        FilterViewActionType filterViewActionType4 = new FilterViewActionType("TAB_CLICK", 3);
        TAB_CLICK = filterViewActionType4;
        FilterViewActionType filterViewActionType5 = new FilterViewActionType("FILTER_CLICK", 4);
        FILTER_CLICK = filterViewActionType5;
        FilterViewActionType filterViewActionType6 = new FilterViewActionType("APPLY_TO_ALL_CLICK", 5);
        APPLY_TO_ALL_CLICK = filterViewActionType6;
        FilterViewActionType filterViewActionType7 = new FilterViewActionType("CUSTOM_BOTTOM_RIGHT_BTN_CLICK", 6);
        CUSTOM_BOTTOM_RIGHT_BTN_CLICK = filterViewActionType7;
        FilterViewActionType filterViewActionType8 = new FilterViewActionType("TITLE_BAR_CANCEL_CLICK", 7);
        TITLE_BAR_CANCEL_CLICK = filterViewActionType8;
        FilterViewActionType filterViewActionType9 = new FilterViewActionType("TITLE_BAR_CONFIRM_CLICK", 8);
        TITLE_BAR_CONFIRM_CLICK = filterViewActionType9;
        FilterViewActionType filterViewActionType10 = new FilterViewActionType("TITLE_BAR_ADJUSTMENT_CLICK", 9);
        TITLE_BAR_ADJUSTMENT_CLICK = filterViewActionType10;
        FilterViewActionType filterViewActionType11 = new FilterViewActionType("FILTER_SHOW", 10);
        FILTER_SHOW = filterViewActionType11;
        FilterViewActionType[] filterViewActionTypeArr = {filterViewActionType, filterViewActionType2, filterViewActionType3, filterViewActionType4, filterViewActionType5, filterViewActionType6, filterViewActionType7, filterViewActionType8, filterViewActionType9, filterViewActionType10, filterViewActionType11};
        $VALUES = filterViewActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(filterViewActionTypeArr);
    }

    public static FilterViewActionType valueOf(String str) {
        return (FilterViewActionType) Enum.valueOf(FilterViewActionType.class, str);
    }

    public FilterViewActionType(String str, int i) {
    }
}
