package com.ss.android.ugc.aweme.tools.infini.effect.panel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class CategoryInfoType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CategoryInfoType[] $VALUES;
    public static final CategoryInfoType ChildrenCategories;
    public static final CategoryInfoType ChildrenCategoriesAndTemplateList;
    public static final CategoryInfoType TemplateList;
    public final int value;

    public static EnumEntries<CategoryInfoType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CategoryInfoType[] values() {
        return (CategoryInfoType[]) $VALUES.clone();
    }

    static {
        CategoryInfoType categoryInfoType = new CategoryInfoType("TemplateList", 0, 0);
        TemplateList = categoryInfoType;
        CategoryInfoType categoryInfoType2 = new CategoryInfoType("ChildrenCategories", 1, 1);
        ChildrenCategories = categoryInfoType2;
        CategoryInfoType categoryInfoType3 = new CategoryInfoType("ChildrenCategoriesAndTemplateList", 2, 2);
        ChildrenCategoriesAndTemplateList = categoryInfoType3;
        CategoryInfoType[] categoryInfoTypeArr = {categoryInfoType, categoryInfoType2, categoryInfoType3};
        $VALUES = categoryInfoTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(categoryInfoTypeArr);
    }

    public static CategoryInfoType valueOf(String str) {
        return (CategoryInfoType) Enum.valueOf(CategoryInfoType.class, str);
    }

    public CategoryInfoType(String str, int i, int i2) {
        this.value = i2;
    }
}
