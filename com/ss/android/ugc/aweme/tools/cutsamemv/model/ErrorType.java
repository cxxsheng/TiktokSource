package com.ss.android.ugc.aweme.tools.cutsamemv.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class ErrorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ErrorType[] $VALUES;
    public static final ErrorType FIRST_LOAD_FAIL;
    public static final ErrorType NONE;

    public static EnumEntries<ErrorType> getEntries() {
        return $ENTRIES;
    }

    public static ErrorType[] values() {
        return (ErrorType[]) $VALUES.clone();
    }

    static {
        ErrorType errorType = new ErrorType("NONE", 0);
        NONE = errorType;
        ErrorType errorType2 = new ErrorType("FIRST_LOAD_FAIL", 1);
        FIRST_LOAD_FAIL = errorType2;
        ErrorType[] errorTypeArr = {errorType, errorType2};
        $VALUES = errorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(errorTypeArr);
    }

    public static ErrorType valueOf(String str) {
        return (ErrorType) Enum.valueOf(ErrorType.class, str);
    }

    public ErrorType(String str, int i) {
    }
}
