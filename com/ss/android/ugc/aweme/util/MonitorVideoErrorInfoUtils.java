package com.ss.android.ugc.aweme.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes45.dex */
public final class MonitorVideoErrorInfoUtils {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ErrorType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ErrorType[] $VALUES;
        public static final ErrorType NOTHING;
        public static final ErrorType RATIO_DIFF;
        public static final ErrorType REVERSE;
        public static final ErrorType ZERO;
        public final String msg;

        public static EnumEntries<ErrorType> getEntries() {
            return $ENTRIES;
        }

        public final String getMsg() {
            return this.msg;
        }

        public static ErrorType[] values() {
            return (ErrorType[]) $VALUES.clone();
        }

        static {
            ErrorType errorType = new ErrorType("NOTHING", 0, "nothing");
            NOTHING = errorType;
            ErrorType errorType2 = new ErrorType("ZERO", 1, "zero_number");
            ZERO = errorType2;
            ErrorType errorType3 = new ErrorType("REVERSE", 2, "reverse");
            REVERSE = errorType3;
            ErrorType errorType4 = new ErrorType("RATIO_DIFF", 3, "ratio_diff");
            RATIO_DIFF = errorType4;
            ErrorType[] errorTypeArr = {errorType, errorType2, errorType3, errorType4};
            $VALUES = errorTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(errorTypeArr);
        }

        public static ErrorType valueOf(String str) {
            return (ErrorType) Enum.valueOf(ErrorType.class, str);
        }

        public ErrorType(String str, int i, String str2) {
            this.msg = str2;
        }
    }
}
