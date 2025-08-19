package com.ss.android.ugc.aweme.search.input.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class SearchInputMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchInputMode[] $VALUES;
    public static final SearchInputMode IdleBar;
    public static final SearchInputMode InputPanel;
    public static final SearchInputMode VoiceBar;

    public static EnumEntries<SearchInputMode> getEntries() {
        return $ENTRIES;
    }

    public static SearchInputMode[] values() {
        return (SearchInputMode[]) $VALUES.clone();
    }

    static {
        SearchInputMode searchInputMode = new SearchInputMode("InputPanel", 0);
        InputPanel = searchInputMode;
        SearchInputMode searchInputMode2 = new SearchInputMode("IdleBar", 1);
        IdleBar = searchInputMode2;
        SearchInputMode searchInputMode3 = new SearchInputMode("VoiceBar", 2);
        VoiceBar = searchInputMode3;
        SearchInputMode[] searchInputModeArr = {searchInputMode, searchInputMode2, searchInputMode3};
        $VALUES = searchInputModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchInputModeArr);
    }

    public static SearchInputMode valueOf(String str) {
        return (SearchInputMode) Enum.valueOf(SearchInputMode.class, str);
    }

    public SearchInputMode(String str, int i) {
    }
}
