package com.bytedance.android.window.shop.widget;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class SubCategoryTypes {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SubCategoryTypes[] $VALUES;
    public static final SubCategoryTypes SUB_LIVE_APPOINT;
    public static final SubCategoryTypes SUB_LIVE_EQUAL_PRICE;
    public static final SubCategoryTypes SUB_LIVE_HOT;
    public final String type;

    public static EnumEntries<SubCategoryTypes> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static SubCategoryTypes[] values() {
        return (SubCategoryTypes[]) $VALUES.clone();
    }

    static {
        SubCategoryTypes subCategoryTypes = new SubCategoryTypes("SUB_LIVE_HOT", 0, "112002");
        SUB_LIVE_HOT = subCategoryTypes;
        SubCategoryTypes subCategoryTypes2 = new SubCategoryTypes("SUB_LIVE_APPOINT", 1, "112001");
        SUB_LIVE_APPOINT = subCategoryTypes2;
        SubCategoryTypes subCategoryTypes3 = new SubCategoryTypes("SUB_LIVE_EQUAL_PRICE", 2, "112003");
        SUB_LIVE_EQUAL_PRICE = subCategoryTypes3;
        SubCategoryTypes[] subCategoryTypesArr = {subCategoryTypes, subCategoryTypes2, subCategoryTypes3};
        $VALUES = subCategoryTypesArr;
        $ENTRIES = EnumEntriesKt.enumEntries(subCategoryTypesArr);
    }

    public static SubCategoryTypes valueOf(String str) {
        return (SubCategoryTypes) Enum.valueOf(SubCategoryTypes.class, str);
    }

    public SubCategoryTypes(String str, int i, String str2) {
        this.type = str2;
    }
}
