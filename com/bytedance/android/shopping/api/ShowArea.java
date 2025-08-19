package com.bytedance.android.shopping.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class ShowArea {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShowArea[] $VALUES;
    public static final ShowArea ADD_CART;
    public static final ShowArea COLLECT;
    public static final ShowArea COMMENT;
    public static final ShowArea SHARE;
    public static final ShowArea SHOP;

    public static EnumEntries<ShowArea> getEntries() {
        return $ENTRIES;
    }

    public static ShowArea[] values() {
        return (ShowArea[]) $VALUES.clone();
    }

    static {
        ShowArea showArea = new ShowArea("SHOP", 0);
        SHOP = showArea;
        ShowArea showArea2 = new ShowArea("COMMENT", 1);
        COMMENT = showArea2;
        ShowArea showArea3 = new ShowArea("SHARE", 2);
        SHARE = showArea3;
        ShowArea showArea4 = new ShowArea("COLLECT", 3);
        COLLECT = showArea4;
        ShowArea showArea5 = new ShowArea("ADD_CART", 4);
        ADD_CART = showArea5;
        ShowArea[] showAreaArr = {showArea, showArea2, showArea3, showArea4, showArea5};
        $VALUES = showAreaArr;
        $ENTRIES = EnumEntriesKt.enumEntries(showAreaArr);
    }

    public static ShowArea valueOf(String str) {
        return (ShowArea) Enum.valueOf(ShowArea.class, str);
    }

    public ShowArea(String str, int i) {
    }
}
