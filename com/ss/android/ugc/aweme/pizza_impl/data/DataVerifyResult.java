package com.ss.android.ugc.aweme.pizza_impl.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class DataVerifyResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DataVerifyResult[] $VALUES;
    public static final DataVerifyResult COMPONENT_ID_EMPTY;
    public static final DataVerifyResult COMPONENT_LIST_EMPTY;
    public static final DataVerifyResult COMPONENT_TYPE_EMPTY;
    public static final DataVerifyResult DOMAIN_DATA_EMPTY;
    public static final DataVerifyResult DOMAIN_DATA_HASH_EMPTY;
    public static final DataVerifyResult DOMAIN_STATUS_EMPTY;
    public static final DataVerifyResult ERROR;
    public static final DataVerifyResult PARCEL_DOMAIN_FAILED;
    public static final DataVerifyResult SCOPES_EMPTY;
    public static final DataVerifyResult STORE_DOMAIN_DATA_FAILED;
    public static final DataVerifyResult STRATEGY_ID_EMPTY;
    public static final DataVerifyResult STRATEGY_TYPE_EMPTY;
    public static final DataVerifyResult SUCCESS;
    public final int code;
    public String message;

    public static EnumEntries<DataVerifyResult> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public static DataVerifyResult[] values() {
        return (DataVerifyResult[]) $VALUES.clone();
    }

    static {
        DataVerifyResult dataVerifyResult = new DataVerifyResult("ERROR", 0, -1, "unknown error");
        ERROR = dataVerifyResult;
        DataVerifyResult dataVerifyResult2 = new DataVerifyResult("SUCCESS", 1, 0, "");
        SUCCESS = dataVerifyResult2;
        DataVerifyResult dataVerifyResult3 = new DataVerifyResult("DOMAIN_DATA_EMPTY", 2, 2001, "domain data empty");
        DOMAIN_DATA_EMPTY = dataVerifyResult3;
        DataVerifyResult dataVerifyResult4 = new DataVerifyResult("DOMAIN_STATUS_EMPTY", 3, 2002, "domain status empty");
        DOMAIN_STATUS_EMPTY = dataVerifyResult4;
        DataVerifyResult dataVerifyResult5 = new DataVerifyResult("DOMAIN_DATA_HASH_EMPTY", 4, 3001, "domain data hash empty");
        DOMAIN_DATA_HASH_EMPTY = dataVerifyResult5;
        DataVerifyResult dataVerifyResult6 = new DataVerifyResult("COMPONENT_ID_EMPTY", 5, 3002, "component id empty.");
        COMPONENT_ID_EMPTY = dataVerifyResult6;
        DataVerifyResult dataVerifyResult7 = new DataVerifyResult("COMPONENT_TYPE_EMPTY", 6, 3003, "component type empty.");
        COMPONENT_TYPE_EMPTY = dataVerifyResult7;
        DataVerifyResult dataVerifyResult8 = new DataVerifyResult("STRATEGY_ID_EMPTY", 7, 3004, "strategy id empty.");
        STRATEGY_ID_EMPTY = dataVerifyResult8;
        DataVerifyResult dataVerifyResult9 = new DataVerifyResult("STRATEGY_TYPE_EMPTY", 8, 3005, "strategy type empty.");
        STRATEGY_TYPE_EMPTY = dataVerifyResult9;
        DataVerifyResult dataVerifyResult10 = new DataVerifyResult("SCOPES_EMPTY", 9, 3006, "strategy's scopes are empty.");
        SCOPES_EMPTY = dataVerifyResult10;
        DataVerifyResult dataVerifyResult11 = new DataVerifyResult("COMPONENT_LIST_EMPTY", 10, 3007, "component list is empty");
        COMPONENT_LIST_EMPTY = dataVerifyResult11;
        DataVerifyResult dataVerifyResult12 = new DataVerifyResult("PARCEL_DOMAIN_FAILED", 11, 4001, "parcel domain data failed");
        PARCEL_DOMAIN_FAILED = dataVerifyResult12;
        DataVerifyResult dataVerifyResult13 = new DataVerifyResult("STORE_DOMAIN_DATA_FAILED", 12, 4002, "store domain data failed");
        STORE_DOMAIN_DATA_FAILED = dataVerifyResult13;
        DataVerifyResult[] dataVerifyResultArr = {dataVerifyResult, dataVerifyResult2, dataVerifyResult3, dataVerifyResult4, dataVerifyResult5, dataVerifyResult6, dataVerifyResult7, dataVerifyResult8, dataVerifyResult9, dataVerifyResult10, dataVerifyResult11, dataVerifyResult12, dataVerifyResult13};
        $VALUES = dataVerifyResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dataVerifyResultArr);
    }

    public final void setMessage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.message = str;
    }

    public static DataVerifyResult valueOf(String str) {
        return (DataVerifyResult) Enum.valueOf(DataVerifyResult.class, str);
    }

    public DataVerifyResult(String str, int i, int i2, String str2) {
        this.code = i2;
        this.message = str2;
    }
}
