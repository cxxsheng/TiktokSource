package com.bytedance.android.livesdk.livecommerce.actionrecord.node;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class ErrorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ErrorType[] $VALUES;
    public static final ErrorType INTERNAL;
    public static final ErrorType NETWORK;
    public final String value;

    public static EnumEntries<ErrorType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ErrorType[] values() {
        return (ErrorType[]) $VALUES.clone();
    }

    static {
        ErrorType errorType = new ErrorType("INTERNAL", 0, "client_error");
        INTERNAL = errorType;
        ErrorType errorType2 = new ErrorType("NETWORK", 1, "network_error");
        NETWORK = errorType2;
        ErrorType[] errorTypeArr = {errorType, errorType2};
        $VALUES = errorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(errorTypeArr);
    }

    public static ErrorType valueOf(String str) {
        return (ErrorType) Enum.valueOf(ErrorType.class, str);
    }

    public ErrorType(String str, int i, String str2) {
        this.value = str2;
    }
}
