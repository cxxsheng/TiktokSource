package com.bytedance.android.shopping.skubuy.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class ErrorMonitorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ErrorMonitorType[] $VALUES;
    public static final ErrorMonitorType BLANK_PARAMS;
    public static final ErrorMonitorType CLOSE_WITH_LOADING;
    public static final ErrorMonitorType CRASH;
    public static final ErrorMonitorType ERROR_PAGE_SHOW;
    public static final ErrorMonitorType LOADING_MASK_CLICK;
    public static final ErrorMonitorType LOAD_AGAIN_ERROR;
    public static final ErrorMonitorType NETWORK_ERROR;
    public static final ErrorMonitorType RECEIVE_PARAMS_FROM_JSB;
    public static final ErrorMonitorType RUNTIME_ERROR;
    public static final ErrorMonitorType SELF_EVENT_ERROR;
    public static final ErrorMonitorType TRANSFORM_TO_JSON_ERROR;
    public static final ErrorMonitorType YATA_ERROR;
    public static final ErrorMonitorType YATA_REQUEST_ERROR;
    public final String value;

    public static EnumEntries<ErrorMonitorType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ErrorMonitorType[] values() {
        return (ErrorMonitorType[]) $VALUES.clone();
    }

    static {
        ErrorMonitorType errorMonitorType = new ErrorMonitorType("CRASH", 0, "CRASH");
        CRASH = errorMonitorType;
        ErrorMonitorType errorMonitorType2 = new ErrorMonitorType("NETWORK_ERROR", 1, "network_error");
        NETWORK_ERROR = errorMonitorType2;
        ErrorMonitorType errorMonitorType3 = new ErrorMonitorType("RUNTIME_ERROR", 2, "runtime_error");
        RUNTIME_ERROR = errorMonitorType3;
        ErrorMonitorType errorMonitorType4 = new ErrorMonitorType("SELF_EVENT_ERROR", 3, "self_event_error");
        SELF_EVENT_ERROR = errorMonitorType4;
        ErrorMonitorType errorMonitorType5 = new ErrorMonitorType("ERROR_PAGE_SHOW", 4, "error_page_show");
        ERROR_PAGE_SHOW = errorMonitorType5;
        ErrorMonitorType errorMonitorType6 = new ErrorMonitorType("LOADING_MASK_CLICK", 5, "loading_mask_click");
        LOADING_MASK_CLICK = errorMonitorType6;
        ErrorMonitorType errorMonitorType7 = new ErrorMonitorType("CLOSE_WITH_LOADING", 6, "close_with_loading");
        CLOSE_WITH_LOADING = errorMonitorType7;
        ErrorMonitorType errorMonitorType8 = new ErrorMonitorType("YATA_REQUEST_ERROR", 7, "yata_request_error");
        YATA_REQUEST_ERROR = errorMonitorType8;
        ErrorMonitorType errorMonitorType9 = new ErrorMonitorType("TRANSFORM_TO_JSON_ERROR", 8, "error when transform yata fields to JSON");
        TRANSFORM_TO_JSON_ERROR = errorMonitorType9;
        ErrorMonitorType errorMonitorType10 = new ErrorMonitorType("LOAD_AGAIN_ERROR", 9, "LOAD_AGAIN_ERROR");
        LOAD_AGAIN_ERROR = errorMonitorType10;
        ErrorMonitorType errorMonitorType11 = new ErrorMonitorType("YATA_ERROR", 10, "yata_error");
        YATA_ERROR = errorMonitorType11;
        ErrorMonitorType errorMonitorType12 = new ErrorMonitorType("BLANK_PARAMS", 11, "blank_params");
        BLANK_PARAMS = errorMonitorType12;
        ErrorMonitorType errorMonitorType13 = new ErrorMonitorType("RECEIVE_PARAMS_FROM_JSB", 12, "receive_params_from_jsb");
        RECEIVE_PARAMS_FROM_JSB = errorMonitorType13;
        ErrorMonitorType[] errorMonitorTypeArr = {errorMonitorType, errorMonitorType2, errorMonitorType3, errorMonitorType4, errorMonitorType5, errorMonitorType6, errorMonitorType7, errorMonitorType8, errorMonitorType9, errorMonitorType10, errorMonitorType11, errorMonitorType12, errorMonitorType13};
        $VALUES = errorMonitorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(errorMonitorTypeArr);
    }

    public static ErrorMonitorType valueOf(String str) {
        return (ErrorMonitorType) Enum.valueOf(ErrorMonitorType.class, str);
    }

    public ErrorMonitorType(String str, int i, String str2) {
        this.value = str2;
    }
}
