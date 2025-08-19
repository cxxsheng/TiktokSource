package com.bytedance.android.shopping.api.mall.categorytab;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class MallCategoryTabType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MallCategoryTabType[] $VALUES;
    public static final MallCategoryTabType Activity;
    public static final MallCategoryTabType Channel;
    public static final MallCategoryTabType ForceInsert;
    public static final MallCategoryTabType Home;
    public static final MallCategoryTabType Industry;
    public static final MallCategoryTabType UNKNOWN;
    public final int value;

    public static EnumEntries<MallCategoryTabType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MallCategoryTabType[] values() {
        return (MallCategoryTabType[]) $VALUES.clone();
    }

    static {
        MallCategoryTabType mallCategoryTabType = new MallCategoryTabType("UNKNOWN", 0, 0);
        UNKNOWN = mallCategoryTabType;
        MallCategoryTabType mallCategoryTabType2 = new MallCategoryTabType("Home", 1, 1);
        Home = mallCategoryTabType2;
        MallCategoryTabType mallCategoryTabType3 = new MallCategoryTabType("Activity", 2, 2);
        Activity = mallCategoryTabType3;
        MallCategoryTabType mallCategoryTabType4 = new MallCategoryTabType("Channel", 3, 3);
        Channel = mallCategoryTabType4;
        MallCategoryTabType mallCategoryTabType5 = new MallCategoryTabType("ForceInsert", 4, 4);
        ForceInsert = mallCategoryTabType5;
        MallCategoryTabType mallCategoryTabType6 = new MallCategoryTabType("Industry", 5, 5);
        Industry = mallCategoryTabType6;
        MallCategoryTabType[] mallCategoryTabTypeArr = {mallCategoryTabType, mallCategoryTabType2, mallCategoryTabType3, mallCategoryTabType4, mallCategoryTabType5, mallCategoryTabType6};
        $VALUES = mallCategoryTabTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mallCategoryTabTypeArr);
    }

    public static MallCategoryTabType valueOf(String str) {
        return (MallCategoryTabType) Enum.valueOf(MallCategoryTabType.class, str);
    }

    public MallCategoryTabType(String str, int i, int i2) {
        this.value = i2;
    }
}
