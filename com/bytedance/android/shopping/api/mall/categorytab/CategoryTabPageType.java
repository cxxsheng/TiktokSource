package com.bytedance.android.shopping.api.mall.categorytab;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class CategoryTabPageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CategoryTabPageType[] $VALUES;
    public static final CategoryTabPageType HYBRID;
    public static final CategoryTabPageType LYNX;
    public static final CategoryTabPageType NATIVE;
    public static final CategoryTabPageType UNKNOWN;
    public static final CategoryTabPageType WEB;
    public final int type;

    public static EnumEntries<CategoryTabPageType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static CategoryTabPageType[] values() {
        return (CategoryTabPageType[]) $VALUES.clone();
    }

    static {
        CategoryTabPageType categoryTabPageType = new CategoryTabPageType("UNKNOWN", 0, -1);
        UNKNOWN = categoryTabPageType;
        CategoryTabPageType categoryTabPageType2 = new CategoryTabPageType("NATIVE", 1, 1);
        NATIVE = categoryTabPageType2;
        CategoryTabPageType categoryTabPageType3 = new CategoryTabPageType("LYNX", 2, 2);
        LYNX = categoryTabPageType3;
        CategoryTabPageType categoryTabPageType4 = new CategoryTabPageType("WEB", 3, 3);
        WEB = categoryTabPageType4;
        CategoryTabPageType categoryTabPageType5 = new CategoryTabPageType("HYBRID", 4, 4);
        HYBRID = categoryTabPageType5;
        CategoryTabPageType[] categoryTabPageTypeArr = {categoryTabPageType, categoryTabPageType2, categoryTabPageType3, categoryTabPageType4, categoryTabPageType5};
        $VALUES = categoryTabPageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(categoryTabPageTypeArr);
    }

    public static CategoryTabPageType valueOf(String str) {
        return (CategoryTabPageType) Enum.valueOf(CategoryTabPageType.class, str);
    }

    public CategoryTabPageType(String str, int i, int i2) {
        this.type = i2;
    }
}
