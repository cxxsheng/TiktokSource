package com.bytedance.android.shopping.api.mall.categorytab;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class MallCategoryNativeContainerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MallCategoryNativeContainerType[] $VALUES;
    public static final MallCategoryNativeContainerType FOLLOW;
    public static final MallCategoryNativeContainerType GUANGGUANG;
    public static final MallCategoryNativeContainerType UNKNOWN;
    public final int value;

    public static EnumEntries<MallCategoryNativeContainerType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MallCategoryNativeContainerType[] values() {
        return (MallCategoryNativeContainerType[]) $VALUES.clone();
    }

    static {
        MallCategoryNativeContainerType mallCategoryNativeContainerType = new MallCategoryNativeContainerType("UNKNOWN", 0, -1);
        UNKNOWN = mallCategoryNativeContainerType;
        MallCategoryNativeContainerType mallCategoryNativeContainerType2 = new MallCategoryNativeContainerType("GUANGGUANG", 1, 1);
        GUANGGUANG = mallCategoryNativeContainerType2;
        MallCategoryNativeContainerType mallCategoryNativeContainerType3 = new MallCategoryNativeContainerType("FOLLOW", 2, 2);
        FOLLOW = mallCategoryNativeContainerType3;
        MallCategoryNativeContainerType[] mallCategoryNativeContainerTypeArr = {mallCategoryNativeContainerType, mallCategoryNativeContainerType2, mallCategoryNativeContainerType3};
        $VALUES = mallCategoryNativeContainerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mallCategoryNativeContainerTypeArr);
    }

    public static MallCategoryNativeContainerType valueOf(String str) {
        return (MallCategoryNativeContainerType) Enum.valueOf(MallCategoryNativeContainerType.class, str);
    }

    public MallCategoryNativeContainerType(String str, int i, int i2) {
        this.value = i2;
    }
}
