package com.ss.android.ugc.aweme.poi.bean;

import X.C20830916Wq;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class SearchTab {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchTab[] $VALUES;
    public static final C20830916Wq Companion;
    public static final SearchTab Location;
    public static final SearchTab Mix;
    public static final SearchTab Store;
    public final int value;

    public static EnumEntries<SearchTab> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SearchTab[] values() {
        return (SearchTab[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.16Wq] */
    static {
        SearchTab searchTab = new SearchTab("Location", 0, 0);
        Location = searchTab;
        SearchTab searchTab2 = new SearchTab("Store", 1, 1);
        Store = searchTab2;
        SearchTab searchTab3 = new SearchTab("Mix", 2, 2);
        Mix = searchTab3;
        SearchTab[] searchTabArr = {searchTab, searchTab2, searchTab3};
        $VALUES = searchTabArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchTabArr);
        Companion = new Object() { // from class: X.16Wq
        };
    }

    @JvmStatic
    public static final SearchTab of(int i) {
        Companion.getClass();
        if (i == 0) {
            return Location;
        }
        return Store;
    }

    public static SearchTab valueOf(String str) {
        return (SearchTab) Enum.valueOf(SearchTab.class, str);
    }

    public SearchTab(String str, int i, int i2) {
        this.value = i2;
    }
}
