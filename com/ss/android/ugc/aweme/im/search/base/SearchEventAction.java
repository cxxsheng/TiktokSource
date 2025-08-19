package com.ss.android.ugc.aweme.im.search.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class SearchEventAction {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchEventAction[] $VALUES;
    public static final SearchEventAction CHANGE;
    public static final SearchEventAction INSERT;
    public static final SearchEventAction NONE;
    public final int value;

    public static EnumEntries<SearchEventAction> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SearchEventAction[] values() {
        return (SearchEventAction[]) $VALUES.clone();
    }

    static {
        SearchEventAction searchEventAction = new SearchEventAction("NONE", 0, -1);
        NONE = searchEventAction;
        SearchEventAction searchEventAction2 = new SearchEventAction("INSERT", 1, 0);
        INSERT = searchEventAction2;
        SearchEventAction searchEventAction3 = new SearchEventAction("CHANGE", 2, 1);
        CHANGE = searchEventAction3;
        SearchEventAction[] searchEventActionArr = {searchEventAction, searchEventAction2, searchEventAction3};
        $VALUES = searchEventActionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchEventActionArr);
    }

    public static SearchEventAction valueOf(String str) {
        return (SearchEventAction) Enum.valueOf(SearchEventAction.class, str);
    }

    public SearchEventAction(String str, int i, int i2) {
        this.value = i2;
    }
}
