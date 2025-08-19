package com.bytedance.android.shopping.abscontainer.commonbiz.constant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class StatusCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StatusCode[] $VALUES;
    public static final StatusCode OK;
    public final int value = 0;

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
        StatusCode statusCode = new StatusCode();
        OK = statusCode;
        StatusCode[] statusCodeArr = {statusCode};
        $VALUES = statusCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(statusCodeArr);
    }

    public static StatusCode valueOf(String str) {
        return (StatusCode) Enum.valueOf(StatusCode.class, str);
    }
}
