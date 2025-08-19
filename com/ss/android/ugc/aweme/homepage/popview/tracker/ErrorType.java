package com.ss.android.ugc.aweme.homepage.popview.tracker;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ErrorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ErrorType[] $VALUES;
    public static final ErrorType BUTTON_CLICK_ERROR;
    public static final ErrorType DATA_INVALID;
    public static final ErrorType ICON_LOAD_ERROR;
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
        ErrorType errorType = new ErrorType("DATA_INVALID", 0, "data_error");
        DATA_INVALID = errorType;
        ErrorType errorType2 = new ErrorType("BUTTON_CLICK_ERROR", 1, "positive_button_click");
        BUTTON_CLICK_ERROR = errorType2;
        ErrorType errorType3 = new ErrorType("ICON_LOAD_ERROR", 2, "placeholder_image_show");
        ICON_LOAD_ERROR = errorType3;
        ErrorType[] errorTypeArr = {errorType, errorType2, errorType3};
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
