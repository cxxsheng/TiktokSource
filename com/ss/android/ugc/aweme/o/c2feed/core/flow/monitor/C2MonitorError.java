package com.ss.android.ugc.aweme.o.c2feed.core.flow.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class C2MonitorError {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ C2MonitorError[] $VALUES;
    public static final C2MonitorError CRONET_IO_EXCEPTION;
    public static final C2MonitorError HASMORE_IS_ZERO;
    public static final C2MonitorError HTTP_RESPONSE_EXCEPTION;
    public static final C2MonitorError IO_EXCEPTION;
    public static final C2MonitorError PB_PARSE_ERROR;
    public static final C2MonitorError RESPONSE_IS_EMPTY;
    public static final C2MonitorError STATUS_ERROR;
    public static final C2MonitorError SUCCESS;
    public static final C2MonitorError UNKONW_ERROR;
    public final int code;
    public final int errorType;
    public final String message;

    public static EnumEntries<C2MonitorError> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public final int getErrorType() {
        return this.errorType;
    }

    public final String getMessage() {
        return this.message;
    }

    public static C2MonitorError[] values() {
        return (C2MonitorError[]) $VALUES.clone();
    }

    static {
        C2MonitorError c2MonitorError = new C2MonitorError(0, 1, 0, "SUCCESS", "success");
        SUCCESS = c2MonitorError;
        C2MonitorError c2MonitorError2 = new C2MonitorError(1, 101, 2, "RESPONSE_IS_EMPTY", "response is empty");
        RESPONSE_IS_EMPTY = c2MonitorError2;
        C2MonitorError c2MonitorError3 = new C2MonitorError(2, 102, 2, "HASMORE_IS_ZERO", "hasMore is zero");
        HASMORE_IS_ZERO = c2MonitorError3;
        C2MonitorError c2MonitorError4 = new C2MonitorError(3, 201, 1, "PB_PARSE_ERROR", "pb parse error");
        PB_PARSE_ERROR = c2MonitorError4;
        C2MonitorError c2MonitorError5 = new C2MonitorError(4, 203, 1, "HTTP_RESPONSE_EXCEPTION", "http response exception");
        HTTP_RESPONSE_EXCEPTION = c2MonitorError5;
        C2MonitorError c2MonitorError6 = new C2MonitorError(5, 204, 1, "CRONET_IO_EXCEPTION", "cronet io exception");
        CRONET_IO_EXCEPTION = c2MonitorError6;
        C2MonitorError c2MonitorError7 = new C2MonitorError(6, 202, 1, "IO_EXCEPTION", "io exception");
        IO_EXCEPTION = c2MonitorError7;
        C2MonitorError c2MonitorError8 = new C2MonitorError(7, 205, 1, "UNKONW_ERROR", "unkonw error");
        UNKONW_ERROR = c2MonitorError8;
        C2MonitorError c2MonitorError9 = new C2MonitorError(8, 206, 2, "STATUS_ERROR", "status error");
        STATUS_ERROR = c2MonitorError9;
        C2MonitorError[] c2MonitorErrorArr = {c2MonitorError, c2MonitorError2, c2MonitorError3, c2MonitorError4, c2MonitorError5, c2MonitorError6, c2MonitorError7, c2MonitorError8, c2MonitorError9};
        $VALUES = c2MonitorErrorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(c2MonitorErrorArr);
    }

    public static C2MonitorError valueOf(String str) {
        return (C2MonitorError) Enum.valueOf(C2MonitorError.class, str);
    }

    public C2MonitorError(int i, int i2, int i3, String str, String str2) {
        this.message = str2;
        this.code = i2;
        this.errorType = i3;
    }
}
