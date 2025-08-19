package com.bytedance.android.shopping.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class ClickArea {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ClickArea[] $VALUES;
    public static final ClickArea ADD_CART;
    public static final ClickArea BUY;
    public static final ClickArea COLLECT;
    public static final ClickArea COMMENT;
    public static final ClickArea ENTER_SHOP;
    public static final ClickArea OTHER;
    public static final ClickArea SHARE;

    public static EnumEntries<ClickArea> getEntries() {
        return $ENTRIES;
    }

    public static ClickArea[] values() {
        return (ClickArea[]) $VALUES.clone();
    }

    static {
        ClickArea clickArea = new ClickArea("ENTER_SHOP", 0);
        ENTER_SHOP = clickArea;
        ClickArea clickArea2 = new ClickArea("COMMENT", 1);
        COMMENT = clickArea2;
        ClickArea clickArea3 = new ClickArea("SHARE", 2);
        SHARE = clickArea3;
        ClickArea clickArea4 = new ClickArea("COLLECT", 3);
        COLLECT = clickArea4;
        ClickArea clickArea5 = new ClickArea("ADD_CART", 4);
        ADD_CART = clickArea5;
        ClickArea clickArea6 = new ClickArea("BUY", 5);
        BUY = clickArea6;
        ClickArea clickArea7 = new ClickArea("OTHER", 6);
        OTHER = clickArea7;
        ClickArea[] clickAreaArr = {clickArea, clickArea2, clickArea3, clickArea4, clickArea5, clickArea6, clickArea7};
        $VALUES = clickAreaArr;
        $ENTRIES = EnumEntriesKt.enumEntries(clickAreaArr);
    }

    public static ClickArea valueOf(String str) {
        return (ClickArea) Enum.valueOf(ClickArea.class, str);
    }

    public ClickArea(String str, int i) {
    }
}
