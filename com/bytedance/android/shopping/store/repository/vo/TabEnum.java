package com.bytedance.android.shopping.store.repository.vo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class TabEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TabEnum[] $VALUES;
    public static final TabEnum ACTIVITY_TAB;
    public static final TabEnum BIGSALE_TAB;
    public static final TabEnum BIGSALE_TAB_WHITE;
    public static final TabEnum CATEGORY_TAB;
    public static final TabEnum CENTER_PROFILE_TAB;
    public static final TabEnum CONFIGURED_SELECTION_TAB;
    public static final TabEnum CUSTOM_SERVICE_TAB;
    public static final TabEnum HOMEPAGE_TAB;
    public static final TabEnum ISV_PLUS_TAB;
    public static final TabEnum ISV_TAB;
    public static final TabEnum LIST_TAB;
    public static final TabEnum LIVE_TAB;
    public static final TabEnum MEMBER_TAB;
    public static final TabEnum MIXED_SELECTION_TAB;
    public static final TabEnum MOMENTS_TAB;
    public static final TabEnum NEW_PRODUCT;
    public static final TabEnum PRODUCT_NESTED_TAB;
    public static final TabEnum PRODUCT_SHEET_TAB;
    public static final TabEnum PRODUCT_TAB;
    public static final TabEnum PRODUCT_WHITE_BRAND;
    public static final TabEnum SELECTION_TAB;
    public static final TabEnum SHEET_TAB;
    public static final TabEnum SHOP_FLOW_PAGE;
    public static final TabEnum SHOP_MOMENT_FLOW_PAGE;
    public static final TabEnum STRATEGY_SELECTION_TAB;
    public final int type;

    public static EnumEntries<TabEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static TabEnum[] values() {
        return (TabEnum[]) $VALUES.clone();
    }

    static {
        TabEnum tabEnum = new TabEnum("SELECTION_TAB", 0, 1);
        SELECTION_TAB = tabEnum;
        TabEnum tabEnum2 = new TabEnum("CATEGORY_TAB", 1, 2);
        CATEGORY_TAB = tabEnum2;
        TabEnum tabEnum3 = new TabEnum("PRODUCT_TAB", 2, 3);
        PRODUCT_TAB = tabEnum3;
        TabEnum tabEnum4 = new TabEnum("PRODUCT_NESTED_TAB", 3, 10);
        PRODUCT_NESTED_TAB = tabEnum4;
        TabEnum tabEnum5 = new TabEnum("BIGSALE_TAB", 4, 4);
        BIGSALE_TAB = tabEnum5;
        TabEnum tabEnum6 = new TabEnum("ISV_TAB", 5, 5);
        ISV_TAB = tabEnum6;
        TabEnum tabEnum7 = new TabEnum("MEMBER_TAB", 6, 6);
        MEMBER_TAB = tabEnum7;
        TabEnum tabEnum8 = new TabEnum("ISV_PLUS_TAB", 7, 7);
        ISV_PLUS_TAB = tabEnum8;
        TabEnum tabEnum9 = new TabEnum("CUSTOM_SERVICE_TAB", 8, 8);
        CUSTOM_SERVICE_TAB = tabEnum9;
        TabEnum tabEnum10 = new TabEnum("MOMENTS_TAB", 9, 9);
        MOMENTS_TAB = tabEnum10;
        TabEnum tabEnum11 = new TabEnum("NEW_PRODUCT", 10, 11);
        NEW_PRODUCT = tabEnum11;
        TabEnum tabEnum12 = new TabEnum("ACTIVITY_TAB", 11, 12);
        ACTIVITY_TAB = tabEnum12;
        TabEnum tabEnum13 = new TabEnum("LIST_TAB", 12, 13);
        LIST_TAB = tabEnum13;
        TabEnum tabEnum14 = new TabEnum("MIXED_SELECTION_TAB", 13, 14);
        MIXED_SELECTION_TAB = tabEnum14;
        TabEnum tabEnum15 = new TabEnum("STRATEGY_SELECTION_TAB", 14, 15);
        STRATEGY_SELECTION_TAB = tabEnum15;
        TabEnum tabEnum16 = new TabEnum("CONFIGURED_SELECTION_TAB", 15, 16);
        CONFIGURED_SELECTION_TAB = tabEnum16;
        TabEnum tabEnum17 = new TabEnum("CENTER_PROFILE_TAB", 16, 17);
        CENTER_PROFILE_TAB = tabEnum17;
        TabEnum tabEnum18 = new TabEnum("HOMEPAGE_TAB", 17, 100);
        HOMEPAGE_TAB = tabEnum18;
        TabEnum tabEnum19 = new TabEnum("SHEET_TAB", 18, 18);
        SHEET_TAB = tabEnum19;
        TabEnum tabEnum20 = new TabEnum("BIGSALE_TAB_WHITE", 19, 21);
        BIGSALE_TAB_WHITE = tabEnum20;
        TabEnum tabEnum21 = new TabEnum("LIVE_TAB", 20, 25);
        LIVE_TAB = tabEnum21;
        TabEnum tabEnum22 = new TabEnum("SHOP_FLOW_PAGE", 21, 201);
        SHOP_FLOW_PAGE = tabEnum22;
        TabEnum tabEnum23 = new TabEnum("SHOP_MOMENT_FLOW_PAGE", 22, 202);
        SHOP_MOMENT_FLOW_PAGE = tabEnum23;
        TabEnum tabEnum24 = new TabEnum("PRODUCT_SHEET_TAB", 23, 300);
        PRODUCT_SHEET_TAB = tabEnum24;
        TabEnum tabEnum25 = new TabEnum("PRODUCT_WHITE_BRAND", 24, 301);
        PRODUCT_WHITE_BRAND = tabEnum25;
        TabEnum[] tabEnumArr = {tabEnum, tabEnum2, tabEnum3, tabEnum4, tabEnum5, tabEnum6, tabEnum7, tabEnum8, tabEnum9, tabEnum10, tabEnum11, tabEnum12, tabEnum13, tabEnum14, tabEnum15, tabEnum16, tabEnum17, tabEnum18, tabEnum19, tabEnum20, tabEnum21, tabEnum22, tabEnum23, tabEnum24, tabEnum25};
        $VALUES = tabEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tabEnumArr);
    }

    public static TabEnum valueOf(String str) {
        return (TabEnum) Enum.valueOf(TabEnum.class, str);
    }

    public TabEnum(String str, int i, int i2) {
        this.type = i2;
    }
}
