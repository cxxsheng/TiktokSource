package com.ss.android.ugc.aweme.search.visualsearch;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SearchButtonStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchButtonStyle[] $VALUES;
    public static final SearchButtonStyle ICON;
    public static final SearchButtonStyle ICON_INPUT;
    public static final SearchButtonStyle PIC_INPUT;
    public final String value;

    public static EnumEntries<SearchButtonStyle> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static SearchButtonStyle[] values() {
        return (SearchButtonStyle[]) $VALUES.clone();
    }

    static {
        SearchButtonStyle searchButtonStyle = new SearchButtonStyle("ICON", 0, "icon");
        ICON = searchButtonStyle;
        SearchButtonStyle searchButtonStyle2 = new SearchButtonStyle("PIC_INPUT", 1, "pic_input");
        PIC_INPUT = searchButtonStyle2;
        SearchButtonStyle searchButtonStyle3 = new SearchButtonStyle("ICON_INPUT", 2, "icon_input");
        ICON_INPUT = searchButtonStyle3;
        SearchButtonStyle[] searchButtonStyleArr = {searchButtonStyle, searchButtonStyle2, searchButtonStyle3};
        $VALUES = searchButtonStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchButtonStyleArr);
    }

    public static SearchButtonStyle valueOf(String str) {
        return (SearchButtonStyle) Enum.valueOf(SearchButtonStyle.class, str);
    }

    public SearchButtonStyle(String str, int i, String str2) {
        this.value = str2;
    }
}
