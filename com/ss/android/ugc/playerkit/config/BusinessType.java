package com.ss.android.ugc.playerkit.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class BusinessType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BusinessType[] $VALUES;
    public static final BusinessType DEFAULT;
    public static final BusinessType D_FEED;
    public static final BusinessType T_FEED;
    public static final BusinessType T_LITE_FEED;

    public static EnumEntries<BusinessType> getEntries() {
        return $ENTRIES;
    }

    public static BusinessType[] values() {
        return (BusinessType[]) $VALUES.clone();
    }

    static {
        BusinessType businessType = new BusinessType("DEFAULT", 0);
        DEFAULT = businessType;
        BusinessType businessType2 = new BusinessType("D_FEED", 1);
        D_FEED = businessType2;
        BusinessType businessType3 = new BusinessType("T_FEED", 2);
        T_FEED = businessType3;
        BusinessType businessType4 = new BusinessType("T_LITE_FEED", 3);
        T_LITE_FEED = businessType4;
        BusinessType[] businessTypeArr = {businessType, businessType2, businessType3, businessType4};
        $VALUES = businessTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(businessTypeArr);
    }

    public static BusinessType valueOf(String str) {
        return (BusinessType) Enum.valueOf(BusinessType.class, str);
    }

    public BusinessType(String str, int i) {
    }
}
