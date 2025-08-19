package com.ss.android.ugc.aweme.search.input.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SearchInputTheme {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchInputTheme[] $VALUES;
    public static final SearchInputTheme AUTO;
    public static final SearchInputTheme DARK;

    public static EnumEntries<SearchInputTheme> getEntries() {
        return $ENTRIES;
    }

    public static SearchInputTheme[] values() {
        return (SearchInputTheme[]) $VALUES.clone();
    }

    static {
        SearchInputTheme searchInputTheme = new SearchInputTheme("DARK", 0);
        DARK = searchInputTheme;
        SearchInputTheme searchInputTheme2 = new SearchInputTheme("AUTO", 1);
        AUTO = searchInputTheme2;
        SearchInputTheme[] searchInputThemeArr = {searchInputTheme, searchInputTheme2};
        $VALUES = searchInputThemeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchInputThemeArr);
    }

    public static SearchInputTheme valueOf(String str) {
        return (SearchInputTheme) Enum.valueOf(SearchInputTheme.class, str);
    }

    public SearchInputTheme(String str, int i) {
    }
}
