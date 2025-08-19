package com.bytedance.android.shopping.collect.monitor.error;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class CollectErrorMonitorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CollectErrorMonitorType[] $VALUES;
    public static final CollectErrorMonitorType ADD_CART_API_ERROR;
    public static final CollectErrorMonitorType AUTO_COUPON_API_ERROR;
    public static final CollectErrorMonitorType CACHE_TRIGGER_INTERCEPTED;
    public static final CollectErrorMonitorType COLLECT_QUERY_API_ERROR;
    public static final CollectErrorMonitorType COLLECT_UPDATE_API_ERROR;
    public static final CollectErrorMonitorType CRASH;
    public static final CollectErrorMonitorType MINOR_BUSINESS_ERROR;
    public static final CollectErrorMonitorType SELF_FUN_ERROR;
    public static final CollectErrorMonitorType SERIOUS_BUSINESS_ERROR;
    public static final CollectErrorMonitorType SERVER_BUSINESS_ERROR;
    public static final CollectErrorMonitorType TRIGGER_INTERCEPTED;
    public static final CollectErrorMonitorType UPLINK_ROLLBACK;
    public static final CollectErrorMonitorType YATA_REQUEST_ERROR;
    public final String value;

    public static EnumEntries<CollectErrorMonitorType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static CollectErrorMonitorType[] values() {
        return (CollectErrorMonitorType[]) $VALUES.clone();
    }

    static {
        CollectErrorMonitorType collectErrorMonitorType = new CollectErrorMonitorType("CRASH", 0, "CRASH");
        CRASH = collectErrorMonitorType;
        CollectErrorMonitorType collectErrorMonitorType2 = new CollectErrorMonitorType("SERIOUS_BUSINESS_ERROR", 1, "SERIOUS_BUSINESS_ERROR");
        SERIOUS_BUSINESS_ERROR = collectErrorMonitorType2;
        CollectErrorMonitorType collectErrorMonitorType3 = new CollectErrorMonitorType("MINOR_BUSINESS_ERROR", 2, "MINOR_BUSINESS_ERROR");
        MINOR_BUSINESS_ERROR = collectErrorMonitorType3;
        CollectErrorMonitorType collectErrorMonitorType4 = new CollectErrorMonitorType("SERVER_BUSINESS_ERROR", 3, "SERVER_BUSINESS_ERROR");
        SERVER_BUSINESS_ERROR = collectErrorMonitorType4;
        CollectErrorMonitorType collectErrorMonitorType5 = new CollectErrorMonitorType("SELF_FUN_ERROR", 4, "SELF_FUN_ERROR");
        SELF_FUN_ERROR = collectErrorMonitorType5;
        CollectErrorMonitorType collectErrorMonitorType6 = new CollectErrorMonitorType("COLLECT_QUERY_API_ERROR", 5, "COLLECT_QUERY_API_ERROR");
        COLLECT_QUERY_API_ERROR = collectErrorMonitorType6;
        CollectErrorMonitorType collectErrorMonitorType7 = new CollectErrorMonitorType("COLLECT_UPDATE_API_ERROR", 6, "COLLECT_UPDATE_API_ERROR");
        COLLECT_UPDATE_API_ERROR = collectErrorMonitorType7;
        CollectErrorMonitorType collectErrorMonitorType8 = new CollectErrorMonitorType("AUTO_COUPON_API_ERROR", 7, "AUTO_COUPON_API_ERROR");
        AUTO_COUPON_API_ERROR = collectErrorMonitorType8;
        CollectErrorMonitorType collectErrorMonitorType9 = new CollectErrorMonitorType("ADD_CART_API_ERROR", 8, "ADD_CART_API_ERROR");
        ADD_CART_API_ERROR = collectErrorMonitorType9;
        CollectErrorMonitorType collectErrorMonitorType10 = new CollectErrorMonitorType("TRIGGER_INTERCEPTED", 9, "TRIGGER_INTERCEPTED");
        TRIGGER_INTERCEPTED = collectErrorMonitorType10;
        CollectErrorMonitorType collectErrorMonitorType11 = new CollectErrorMonitorType("CACHE_TRIGGER_INTERCEPTED", 10, "CACHE_TRIGGER_INTERCEPTED");
        CACHE_TRIGGER_INTERCEPTED = collectErrorMonitorType11;
        CollectErrorMonitorType collectErrorMonitorType12 = new CollectErrorMonitorType("UPLINK_ROLLBACK", 11, "UPLINK_ROLLBACK");
        UPLINK_ROLLBACK = collectErrorMonitorType12;
        CollectErrorMonitorType collectErrorMonitorType13 = new CollectErrorMonitorType("YATA_REQUEST_ERROR", 12, "yata_request_error");
        YATA_REQUEST_ERROR = collectErrorMonitorType13;
        CollectErrorMonitorType[] collectErrorMonitorTypeArr = {collectErrorMonitorType, collectErrorMonitorType2, collectErrorMonitorType3, collectErrorMonitorType4, collectErrorMonitorType5, collectErrorMonitorType6, collectErrorMonitorType7, collectErrorMonitorType8, collectErrorMonitorType9, collectErrorMonitorType10, collectErrorMonitorType11, collectErrorMonitorType12, collectErrorMonitorType13};
        $VALUES = collectErrorMonitorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(collectErrorMonitorTypeArr);
    }

    public static CollectErrorMonitorType valueOf(String str) {
        return (CollectErrorMonitorType) Enum.valueOf(CollectErrorMonitorType.class, str);
    }

    public CollectErrorMonitorType(String str, int i, String str2) {
        this.value = str2;
    }
}
