package com.ss.android.ugc.aweme.feed.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class ErrorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ErrorType[] $VALUES;
    public static final ErrorType LOAD_MORE_FAILED;
    public static final ErrorType OMISSION;
    public static final ErrorType PLAY_FAILED;
    public static final ErrorType REFRESH_FAILED;
    public static final ErrorType REFRESH_NOT_PLAY;
    public static final ErrorType SHOW_FAILED_UI;
    public static final ErrorType SLIDE_NOT_PLAY;
    public static final ErrorType SUCCESS;
    public static final ErrorType TO_OTHER_PAGE;
    public final int code;

    public static EnumEntries<ErrorType> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static ErrorType[] values() {
        return (ErrorType[]) $VALUES.clone();
    }

    static {
        ErrorType errorType = new ErrorType("SUCCESS", 0, 0);
        SUCCESS = errorType;
        ErrorType errorType2 = new ErrorType("PLAY_FAILED", 1, 1);
        PLAY_FAILED = errorType2;
        ErrorType errorType3 = new ErrorType("SHOW_FAILED_UI", 2, 2);
        SHOW_FAILED_UI = errorType3;
        ErrorType errorType4 = new ErrorType("REFRESH_NOT_PLAY", 3, 3);
        REFRESH_NOT_PLAY = errorType4;
        ErrorType errorType5 = new ErrorType("SLIDE_NOT_PLAY", 4, 4);
        SLIDE_NOT_PLAY = errorType5;
        ErrorType errorType6 = new ErrorType("TO_OTHER_PAGE", 5, 5);
        TO_OTHER_PAGE = errorType6;
        ErrorType errorType7 = new ErrorType("OMISSION", 6, 6);
        OMISSION = errorType7;
        ErrorType errorType8 = new ErrorType("LOAD_MORE_FAILED", 7, 7);
        LOAD_MORE_FAILED = errorType8;
        ErrorType errorType9 = new ErrorType("REFRESH_FAILED", 8, 8);
        REFRESH_FAILED = errorType9;
        ErrorType[] errorTypeArr = {errorType, errorType2, errorType3, errorType4, errorType5, errorType6, errorType7, errorType8, errorType9};
        $VALUES = errorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(errorTypeArr);
    }

    public static ErrorType valueOf(String str) {
        return (ErrorType) Enum.valueOf(ErrorType.class, str);
    }

    public ErrorType(String str, int i, int i2) {
        this.code = i2;
    }
}
