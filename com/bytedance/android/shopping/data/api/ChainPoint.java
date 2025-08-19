package com.bytedance.android.shopping.data.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class ChainPoint {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ChainPoint[] $VALUES;
    public static final ChainPoint AUTO_COUPON_END;
    public static final ChainPoint AUTO_COUPON_START;
    public static final ChainPoint CREATE_SCHEMA_END;
    public static final ChainPoint CREATE_SCHEMA_START;
    public static final ChainPoint DELAY_END;
    public static final ChainPoint DELAY_START;
    public static final ChainPoint PAGE_INIT;
    public static final ChainPoint PAGE_START;
    public static final ChainPoint PARSE_SCHEMA_END;
    public static final ChainPoint PARSE_SCHEMA_START;
    public static final ChainPoint SKU_CHECK_END;
    public static final ChainPoint SKU_CHECK_START;
    public static final ChainPoint SKU_PARAM_END;
    public static final ChainPoint SKU_PARAM_START;
    public final String value;

    public static EnumEntries<ChainPoint> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ChainPoint[] values() {
        return (ChainPoint[]) $VALUES.clone();
    }

    static {
        ChainPoint chainPoint = new ChainPoint("PAGE_INIT", 0, "C_PAGE_INIT");
        PAGE_INIT = chainPoint;
        ChainPoint chainPoint2 = new ChainPoint("SKU_CHECK_START", 1, "C_SKU_CHECK_START");
        SKU_CHECK_START = chainPoint2;
        ChainPoint chainPoint3 = new ChainPoint("SKU_CHECK_END", 2, "C_SKU_CHECK_END");
        SKU_CHECK_END = chainPoint3;
        ChainPoint chainPoint4 = new ChainPoint("AUTO_COUPON_START", 3, "C_AUTO_COUPON_START");
        AUTO_COUPON_START = chainPoint4;
        ChainPoint chainPoint5 = new ChainPoint("PAGE_START", 4, "C_PAGE_START");
        PAGE_START = chainPoint5;
        ChainPoint chainPoint6 = new ChainPoint("AUTO_COUPON_END", 5, "C_AUTO_COUPON_END");
        AUTO_COUPON_END = chainPoint6;
        ChainPoint chainPoint7 = new ChainPoint("CREATE_SCHEMA_START", 6, "C_SCHEMA_CREATE_START");
        CREATE_SCHEMA_START = chainPoint7;
        ChainPoint chainPoint8 = new ChainPoint("CREATE_SCHEMA_END", 7, "C_SCHEMA_CREATE_END");
        CREATE_SCHEMA_END = chainPoint8;
        ChainPoint chainPoint9 = new ChainPoint("SKU_PARAM_START", 8, "C_SKU_PARAM_START");
        SKU_PARAM_START = chainPoint9;
        ChainPoint chainPoint10 = new ChainPoint("SKU_PARAM_END", 9, "C_SKU_PARAM_END");
        SKU_PARAM_END = chainPoint10;
        ChainPoint chainPoint11 = new ChainPoint("DELAY_START", 10, "C_DELAY_START");
        DELAY_START = chainPoint11;
        ChainPoint chainPoint12 = new ChainPoint("DELAY_END", 11, "C_DELAY_END");
        DELAY_END = chainPoint12;
        ChainPoint chainPoint13 = new ChainPoint("PARSE_SCHEMA_START", 12, "C_PARSE_SCHEMA_START");
        PARSE_SCHEMA_START = chainPoint13;
        ChainPoint chainPoint14 = new ChainPoint("PARSE_SCHEMA_END", 13, "C_PARSE_SCHEMA_END");
        PARSE_SCHEMA_END = chainPoint14;
        ChainPoint[] chainPointArr = {chainPoint, chainPoint2, chainPoint3, chainPoint4, chainPoint5, chainPoint6, chainPoint7, chainPoint8, chainPoint9, chainPoint10, chainPoint11, chainPoint12, chainPoint13, chainPoint14};
        $VALUES = chainPointArr;
        $ENTRIES = EnumEntriesKt.enumEntries(chainPointArr);
    }

    public static ChainPoint valueOf(String str) {
        return (ChainPoint) Enum.valueOf(ChainPoint.class, str);
    }

    public ChainPoint(String str, int i, String str2) {
        this.value = str2;
    }
}
