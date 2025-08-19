package com.bytedance.android.shopping.inflow.common.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class Contants$InflowType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Contants$InflowType[] $VALUES;
    public static final Contants$InflowType INFEED_PRODUCT;
    public static final Contants$InflowType MIXED_INFLOW_PRODUCT;
    public static final Contants$InflowType ORIGIN;

    public static EnumEntries<Contants$InflowType> getEntries() {
        return $ENTRIES;
    }

    public static Contants$InflowType[] values() {
        return (Contants$InflowType[]) $VALUES.clone();
    }

    static {
        Contants$InflowType contants$InflowType = new Contants$InflowType("ORIGIN", 0);
        ORIGIN = contants$InflowType;
        Contants$InflowType contants$InflowType2 = new Contants$InflowType("MIXED_INFLOW_PRODUCT", 1);
        MIXED_INFLOW_PRODUCT = contants$InflowType2;
        Contants$InflowType contants$InflowType3 = new Contants$InflowType("INFEED_PRODUCT", 2);
        INFEED_PRODUCT = contants$InflowType3;
        Contants$InflowType[] contants$InflowTypeArr = {contants$InflowType, contants$InflowType2, contants$InflowType3};
        $VALUES = contants$InflowTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(contants$InflowTypeArr);
    }

    public static Contants$InflowType valueOf(String str) {
        return (Contants$InflowType) Enum.valueOf(Contants$InflowType.class, str);
    }

    public Contants$InflowType(String str, int i) {
    }
}
