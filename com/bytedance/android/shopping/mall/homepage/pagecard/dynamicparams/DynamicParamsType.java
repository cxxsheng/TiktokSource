package com.bytedance.android.shopping.mall.homepage.pagecard.dynamicparams;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class DynamicParamsType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DynamicParamsType[] $VALUES;
    public static final DynamicParamsType API_PARAMS;
    public static final DynamicParamsType API_PARAMS_WITH_TAB;
    public static final DynamicParamsType COMMON_PARAMS;
    public final int value;

    public static EnumEntries<DynamicParamsType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static DynamicParamsType[] values() {
        return (DynamicParamsType[]) $VALUES.clone();
    }

    static {
        DynamicParamsType dynamicParamsType = new DynamicParamsType("API_PARAMS_WITH_TAB", 0, 0);
        API_PARAMS_WITH_TAB = dynamicParamsType;
        DynamicParamsType dynamicParamsType2 = new DynamicParamsType("API_PARAMS", 1, 1);
        API_PARAMS = dynamicParamsType2;
        DynamicParamsType dynamicParamsType3 = new DynamicParamsType("COMMON_PARAMS", 2, 2);
        COMMON_PARAMS = dynamicParamsType3;
        DynamicParamsType[] dynamicParamsTypeArr = {dynamicParamsType, dynamicParamsType2, dynamicParamsType3};
        $VALUES = dynamicParamsTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dynamicParamsTypeArr);
    }

    public static DynamicParamsType valueOf(String str) {
        return (DynamicParamsType) Enum.valueOf(DynamicParamsType.class, str);
    }

    public DynamicParamsType(String str, int i, int i2) {
        this.value = i2;
    }
}
