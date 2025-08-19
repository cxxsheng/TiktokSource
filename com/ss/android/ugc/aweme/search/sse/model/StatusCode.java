package com.ss.android.ugc.aweme.search.sse.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes51.dex */
public final class StatusCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StatusCode[] $VALUES;
    public static final StatusCode FAIL;
    public static final StatusCode SUCCESS;
    public final int value;

    public static EnumEntries<StatusCode> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static StatusCode[] values() {
        return (StatusCode[]) $VALUES.clone();
    }

    static {
        StatusCode statusCode = new StatusCode("SUCCESS", 0, 0);
        SUCCESS = statusCode;
        StatusCode statusCode2 = new StatusCode("FAIL", 1, -1);
        FAIL = statusCode2;
        StatusCode[] statusCodeArr = {statusCode, statusCode2};
        $VALUES = statusCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(statusCodeArr);
    }

    public static StatusCode valueOf(String str) {
        return (StatusCode) Enum.valueOf(StatusCode.class, str);
    }

    public StatusCode(String str, int i, int i2) {
        this.value = i2;
    }
}
