package com.bytedance.android.shopping.store.aggregate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class CustomIdTypes {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CustomIdTypes[] $VALUES;
    public static final CustomIdTypes ActivityId;
    public static final CustomIdTypes CategoryId;
    public static final CustomIdTypes CouponMetaId;
    public static final CustomIdTypes LiveAuthorId;
    public static final CustomIdTypes MaterialId;
    public static final CustomIdTypes NewDecorationCategory;
    public static final CustomIdTypes TargetCouponMetaId;
    public static final CustomIdTypes TargetProductId;
    public static final CustomIdTypes TargetPromotionId;
    public final int type;

    public static EnumEntries<CustomIdTypes> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static CustomIdTypes[] values() {
        return (CustomIdTypes[]) $VALUES.clone();
    }

    static {
        CustomIdTypes customIdTypes = new CustomIdTypes("CouponMetaId", 0, 1);
        CouponMetaId = customIdTypes;
        CustomIdTypes customIdTypes2 = new CustomIdTypes("CategoryId", 1, 2);
        CategoryId = customIdTypes2;
        CustomIdTypes customIdTypes3 = new CustomIdTypes("NewDecorationCategory", 2, 3);
        NewDecorationCategory = customIdTypes3;
        CustomIdTypes customIdTypes4 = new CustomIdTypes("TargetProductId", 3, 4);
        TargetProductId = customIdTypes4;
        CustomIdTypes customIdTypes5 = new CustomIdTypes("TargetCouponMetaId", 4, 5);
        TargetCouponMetaId = customIdTypes5;
        CustomIdTypes customIdTypes6 = new CustomIdTypes("TargetPromotionId", 5, 6);
        TargetPromotionId = customIdTypes6;
        CustomIdTypes customIdTypes7 = new CustomIdTypes("MaterialId", 6, 7);
        MaterialId = customIdTypes7;
        CustomIdTypes customIdTypes8 = new CustomIdTypes("ActivityId", 7, 8);
        ActivityId = customIdTypes8;
        CustomIdTypes customIdTypes9 = new CustomIdTypes("LiveAuthorId", 8, 9);
        LiveAuthorId = customIdTypes9;
        CustomIdTypes[] customIdTypesArr = {customIdTypes, customIdTypes2, customIdTypes3, customIdTypes4, customIdTypes5, customIdTypes6, customIdTypes7, customIdTypes8, customIdTypes9};
        $VALUES = customIdTypesArr;
        $ENTRIES = EnumEntriesKt.enumEntries(customIdTypesArr);
    }

    public static CustomIdTypes valueOf(String str) {
        return (CustomIdTypes) Enum.valueOf(CustomIdTypes.class, str);
    }

    public CustomIdTypes(String str, int i, int i2) {
        this.type = i2;
    }
}
