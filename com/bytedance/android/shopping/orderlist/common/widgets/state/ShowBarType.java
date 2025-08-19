package com.bytedance.android.shopping.orderlist.common.widgets.state;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class ShowBarType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShowBarType[] $VALUES;
    public static final ShowBarType ALL;
    public static final ShowBarType NONE;
    public static final ShowBarType ONLY_BACK;
    public static final ShowBarType ONLY_SEARCH_BAR;

    public static EnumEntries<ShowBarType> getEntries() {
        return $ENTRIES;
    }

    public static ShowBarType[] values() {
        return (ShowBarType[]) $VALUES.clone();
    }

    static {
        ShowBarType showBarType = new ShowBarType("ALL", 0);
        ALL = showBarType;
        ShowBarType showBarType2 = new ShowBarType("ONLY_BACK", 1);
        ONLY_BACK = showBarType2;
        ShowBarType showBarType3 = new ShowBarType("ONLY_SEARCH_BAR", 2);
        ONLY_SEARCH_BAR = showBarType3;
        ShowBarType showBarType4 = new ShowBarType("NONE", 3);
        NONE = showBarType4;
        ShowBarType[] showBarTypeArr = {showBarType, showBarType2, showBarType3, showBarType4};
        $VALUES = showBarTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(showBarTypeArr);
    }

    public static ShowBarType valueOf(String str) {
        return (ShowBarType) Enum.valueOf(ShowBarType.class, str);
    }

    public ShowBarType(String str, int i) {
    }
}
