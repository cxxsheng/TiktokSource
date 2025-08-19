package com.bytedance.ies.ugc.aweme.hunter.background_js;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ErrorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ErrorType[] $VALUES;
    public static final ErrorType DEFAULT;
    public static final ErrorType JS_FETCH_ERROR;
    public static final ErrorType JS_RUNTIME_ERROR;
    public static final ErrorType JS_RUNTIME_READY_TIMEOUT;
    public static final ErrorType JS_VERIFY_ERROR;
    public final String type;

    public static EnumEntries<ErrorType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static ErrorType[] values() {
        return (ErrorType[]) $VALUES.clone();
    }

    static {
        ErrorType errorType = new ErrorType("JS_FETCH_ERROR", 0, "js_fetch_error");
        JS_FETCH_ERROR = errorType;
        ErrorType errorType2 = new ErrorType("JS_VERIFY_ERROR", 1, "js_verify_error");
        JS_VERIFY_ERROR = errorType2;
        ErrorType errorType3 = new ErrorType("JS_RUNTIME_READY_TIMEOUT", 2, "js_runtime_ready_timeout");
        JS_RUNTIME_READY_TIMEOUT = errorType3;
        ErrorType errorType4 = new ErrorType("JS_RUNTIME_ERROR", 3, "js_runtime_error");
        JS_RUNTIME_ERROR = errorType4;
        ErrorType errorType5 = new ErrorType("DEFAULT", 4, "default");
        DEFAULT = errorType5;
        ErrorType[] errorTypeArr = {errorType, errorType2, errorType3, errorType4, errorType5};
        $VALUES = errorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(errorTypeArr);
    }

    public static ErrorType valueOf(String str) {
        return (ErrorType) Enum.valueOf(ErrorType.class, str);
    }

    public ErrorType(String str, int i, String str2) {
        this.type = str2;
    }
}
