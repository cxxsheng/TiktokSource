package com.bytedance.android.shopping.api.mall.categorytab;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class CategoryTabId {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CategoryTabId[] $VALUES;
    public static final CategoryTabId FASHION;
    public static final CategoryTabId FOLLOW;
    public static final CategoryTabId FOOD;
    public static final CategoryTabId HOME;
    public static final CategoryTabId HOUR;
    public static final CategoryTabId UNKNOWN;
    public static final CategoryTabId YEAR_END_PROMOTION;
    public final String id;

    public static EnumEntries<CategoryTabId> getEntries() {
        return $ENTRIES;
    }

    public final String getId() {
        return this.id;
    }

    public static CategoryTabId[] values() {
        return (CategoryTabId[]) $VALUES.clone();
    }

    static {
        CategoryTabId categoryTabId = new CategoryTabId("UNKNOWN", 0, "");
        UNKNOWN = categoryTabId;
        CategoryTabId categoryTabId2 = new CategoryTabId("HOME", 1, "0");
        HOME = categoryTabId2;
        CategoryTabId categoryTabId3 = new CategoryTabId("YEAR_END_PROMOTION", 2, "100");
        YEAR_END_PROMOTION = categoryTabId3;
        CategoryTabId categoryTabId4 = new CategoryTabId("HOUR", 3, "200");
        HOUR = categoryTabId4;
        CategoryTabId categoryTabId5 = new CategoryTabId("FOLLOW", 4, "202");
        FOLLOW = categoryTabId5;
        CategoryTabId categoryTabId6 = new CategoryTabId("FOOD", 5, "1000");
        FOOD = categoryTabId6;
        CategoryTabId categoryTabId7 = new CategoryTabId("FASHION", 6, "1001");
        FASHION = categoryTabId7;
        CategoryTabId[] categoryTabIdArr = {categoryTabId, categoryTabId2, categoryTabId3, categoryTabId4, categoryTabId5, categoryTabId6, categoryTabId7};
        $VALUES = categoryTabIdArr;
        $ENTRIES = EnumEntriesKt.enumEntries(categoryTabIdArr);
    }

    public static CategoryTabId valueOf(String str) {
        return (CategoryTabId) Enum.valueOf(CategoryTabId.class, str);
    }

    public CategoryTabId(String str, int i, String str2) {
        this.id = str2;
    }
}
