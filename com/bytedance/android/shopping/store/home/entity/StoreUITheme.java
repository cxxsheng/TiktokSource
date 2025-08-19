package com.bytedance.android.shopping.store.home.entity;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class StoreUITheme {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StoreUITheme[] $VALUES;
    public static final StoreUITheme DefaultDark;
    public static final StoreUITheme Light;
    public static final StoreUITheme OLD;

    public static EnumEntries<StoreUITheme> getEntries() {
        return $ENTRIES;
    }

    public static StoreUITheme[] values() {
        return (StoreUITheme[]) $VALUES.clone();
    }

    static {
        StoreUITheme storeUITheme = new StoreUITheme("DefaultDark", 0);
        DefaultDark = storeUITheme;
        StoreUITheme storeUITheme2 = new StoreUITheme("Light", 1);
        Light = storeUITheme2;
        StoreUITheme storeUITheme3 = new StoreUITheme("OLD", 2);
        OLD = storeUITheme3;
        StoreUITheme[] storeUIThemeArr = {storeUITheme, storeUITheme2, storeUITheme3};
        $VALUES = storeUIThemeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(storeUIThemeArr);
    }

    public static StoreUITheme valueOf(String str) {
        return (StoreUITheme) Enum.valueOf(StoreUITheme.class, str);
    }

    public StoreUITheme(String str, int i) {
    }
}
