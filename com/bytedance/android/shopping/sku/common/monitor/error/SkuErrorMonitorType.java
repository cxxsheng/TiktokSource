package com.bytedance.android.shopping.sku.common.monitor.error;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class SkuErrorMonitorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SkuErrorMonitorType[] $VALUES;
    public static final SkuErrorMonitorType ADD_CART_API_ERROR;
    public static final SkuErrorMonitorType AUTO_COUPON_API_ERROR;
    public static final SkuErrorMonitorType CACHE_TRIGGER_INTERCEPTED;
    public static final SkuErrorMonitorType CRASH;
    public static final SkuErrorMonitorType MINOR_BUSINESS_ERROR;
    public static final SkuErrorMonitorType SELF_FUN_ERROR;
    public static final SkuErrorMonitorType SERIOUS_BUSINESS_ERROR;
    public static final SkuErrorMonitorType SERVER_BUSINESS_ERROR;
    public static final SkuErrorMonitorType SKU_QUERY_API_ERROR;
    public static final SkuErrorMonitorType SKU_UPDATE_API_ERROR;
    public static final SkuErrorMonitorType TRIGGER_INTERCEPTED;
    public static final SkuErrorMonitorType UPLINK_ROLLBACK;
    public static final SkuErrorMonitorType YATA_REQUEST_ERROR;
    public final String value;

    public static EnumEntries<SkuErrorMonitorType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static SkuErrorMonitorType[] values() {
        return (SkuErrorMonitorType[]) $VALUES.clone();
    }

    static {
        SkuErrorMonitorType skuErrorMonitorType = new SkuErrorMonitorType("CRASH", 0, "CRASH");
        CRASH = skuErrorMonitorType;
        SkuErrorMonitorType skuErrorMonitorType2 = new SkuErrorMonitorType("SERIOUS_BUSINESS_ERROR", 1, "SERIOUS_BUSINESS_ERROR");
        SERIOUS_BUSINESS_ERROR = skuErrorMonitorType2;
        SkuErrorMonitorType skuErrorMonitorType3 = new SkuErrorMonitorType("MINOR_BUSINESS_ERROR", 2, "MINOR_BUSINESS_ERROR");
        MINOR_BUSINESS_ERROR = skuErrorMonitorType3;
        SkuErrorMonitorType skuErrorMonitorType4 = new SkuErrorMonitorType("SERVER_BUSINESS_ERROR", 3, "SERVER_BUSINESS_ERROR");
        SERVER_BUSINESS_ERROR = skuErrorMonitorType4;
        SkuErrorMonitorType skuErrorMonitorType5 = new SkuErrorMonitorType("SELF_FUN_ERROR", 4, "SELF_FUN_ERROR");
        SELF_FUN_ERROR = skuErrorMonitorType5;
        SkuErrorMonitorType skuErrorMonitorType6 = new SkuErrorMonitorType("SKU_QUERY_API_ERROR", 5, "SKU_QUERY_API_ERROR");
        SKU_QUERY_API_ERROR = skuErrorMonitorType6;
        SkuErrorMonitorType skuErrorMonitorType7 = new SkuErrorMonitorType("SKU_UPDATE_API_ERROR", 6, "SKU_UPDATE_API_ERROR");
        SKU_UPDATE_API_ERROR = skuErrorMonitorType7;
        SkuErrorMonitorType skuErrorMonitorType8 = new SkuErrorMonitorType("AUTO_COUPON_API_ERROR", 7, "AUTO_COUPON_API_ERROR");
        AUTO_COUPON_API_ERROR = skuErrorMonitorType8;
        SkuErrorMonitorType skuErrorMonitorType9 = new SkuErrorMonitorType("ADD_CART_API_ERROR", 8, "ADD_CART_API_ERROR");
        ADD_CART_API_ERROR = skuErrorMonitorType9;
        SkuErrorMonitorType skuErrorMonitorType10 = new SkuErrorMonitorType("TRIGGER_INTERCEPTED", 9, "TRIGGER_INTERCEPTED");
        TRIGGER_INTERCEPTED = skuErrorMonitorType10;
        SkuErrorMonitorType skuErrorMonitorType11 = new SkuErrorMonitorType("CACHE_TRIGGER_INTERCEPTED", 10, "CACHE_TRIGGER_INTERCEPTED");
        CACHE_TRIGGER_INTERCEPTED = skuErrorMonitorType11;
        SkuErrorMonitorType skuErrorMonitorType12 = new SkuErrorMonitorType("UPLINK_ROLLBACK", 11, "UPLINK_ROLLBACK");
        UPLINK_ROLLBACK = skuErrorMonitorType12;
        SkuErrorMonitorType skuErrorMonitorType13 = new SkuErrorMonitorType("YATA_REQUEST_ERROR", 12, "yata_request_error");
        YATA_REQUEST_ERROR = skuErrorMonitorType13;
        SkuErrorMonitorType[] skuErrorMonitorTypeArr = {skuErrorMonitorType, skuErrorMonitorType2, skuErrorMonitorType3, skuErrorMonitorType4, skuErrorMonitorType5, skuErrorMonitorType6, skuErrorMonitorType7, skuErrorMonitorType8, skuErrorMonitorType9, skuErrorMonitorType10, skuErrorMonitorType11, skuErrorMonitorType12, skuErrorMonitorType13};
        $VALUES = skuErrorMonitorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(skuErrorMonitorTypeArr);
    }

    public static SkuErrorMonitorType valueOf(String str) {
        return (SkuErrorMonitorType) Enum.valueOf(SkuErrorMonitorType.class, str);
    }

    public SkuErrorMonitorType(String str, int i, String str2) {
        this.value = str2;
    }
}
