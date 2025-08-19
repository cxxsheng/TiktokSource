package com.bytedance.android.shopping.api.mall.categorytab;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class CategoryTabName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CategoryTabName[] $VALUES;
    public static final CategoryTabName HOME;
    public final String value = "tab_recommend";

    public static EnumEntries<CategoryTabName> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CategoryTabName[] values() {
        return (CategoryTabName[]) $VALUES.clone();
    }

    static {
        CategoryTabName categoryTabName = new CategoryTabName();
        HOME = categoryTabName;
        CategoryTabName[] categoryTabNameArr = {categoryTabName};
        $VALUES = categoryTabNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(categoryTabNameArr);
    }

    public static CategoryTabName valueOf(String str) {
        return (CategoryTabName) Enum.valueOf(CategoryTabName.class, str);
    }
}
