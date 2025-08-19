package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class LifePitayaPitayaErrorCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LifePitayaPitayaErrorCode[] $VALUES;
    public static final LifePitayaPitayaErrorCode JSB_PARAM_ERROR;
    public static final LifePitayaPitayaErrorCode NEED_PRELOAD_FALSE;
    public static final LifePitayaPitayaErrorCode PITAYA_CALLBACK_NOT_MATCH;
    public static final LifePitayaPitayaErrorCode RUNTASK_PARAMS_ERROR;
    public static final LifePitayaPitayaErrorCode SUCCESS;
    public static final LifePitayaPitayaErrorCode TARGET_HAS_PRELOAD;
    public final String code;
    public final String message;

    public static EnumEntries<LifePitayaPitayaErrorCode> getEntries() {
        return $ENTRIES;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getMessage() {
        return this.message;
    }

    public static LifePitayaPitayaErrorCode[] values() {
        return (LifePitayaPitayaErrorCode[]) $VALUES.clone();
    }

    static {
        LifePitayaPitayaErrorCode lifePitayaPitayaErrorCode = new LifePitayaPitayaErrorCode("SUCCESS", 0, "0", "success");
        SUCCESS = lifePitayaPitayaErrorCode;
        LifePitayaPitayaErrorCode lifePitayaPitayaErrorCode2 = new LifePitayaPitayaErrorCode("RUNTASK_PARAMS_ERROR", 1, "1001", "trigger runtask params error");
        RUNTASK_PARAMS_ERROR = lifePitayaPitayaErrorCode2;
        LifePitayaPitayaErrorCode lifePitayaPitayaErrorCode3 = new LifePitayaPitayaErrorCode("PITAYA_CALLBACK_NOT_MATCH", 2, "1003", "pitaya callback not match");
        PITAYA_CALLBACK_NOT_MATCH = lifePitayaPitayaErrorCode3;
        LifePitayaPitayaErrorCode lifePitayaPitayaErrorCode4 = new LifePitayaPitayaErrorCode("TARGET_HAS_PRELOAD", 3, "1002", "target has been preload");
        TARGET_HAS_PRELOAD = lifePitayaPitayaErrorCode4;
        LifePitayaPitayaErrorCode lifePitayaPitayaErrorCode5 = new LifePitayaPitayaErrorCode("NEED_PRELOAD_FALSE", 4, "1004", "need_preload is false");
        NEED_PRELOAD_FALSE = lifePitayaPitayaErrorCode5;
        LifePitayaPitayaErrorCode lifePitayaPitayaErrorCode6 = new LifePitayaPitayaErrorCode("JSB_PARAM_ERROR", 5, "1000", "jsb params parse error");
        JSB_PARAM_ERROR = lifePitayaPitayaErrorCode6;
        LifePitayaPitayaErrorCode[] lifePitayaPitayaErrorCodeArr = {lifePitayaPitayaErrorCode, lifePitayaPitayaErrorCode2, lifePitayaPitayaErrorCode3, lifePitayaPitayaErrorCode4, lifePitayaPitayaErrorCode5, lifePitayaPitayaErrorCode6};
        $VALUES = lifePitayaPitayaErrorCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lifePitayaPitayaErrorCodeArr);
    }

    public static LifePitayaPitayaErrorCode valueOf(String str) {
        return (LifePitayaPitayaErrorCode) Enum.valueOf(LifePitayaPitayaErrorCode.class, str);
    }

    public LifePitayaPitayaErrorCode(String str, int i, String str2, String str3) {
        this.code = str2;
        this.message = str3;
    }
}
