package com.ss.android.ugc.aweme.location;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class AwemeLocationError {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AwemeLocationError[] $VALUES;
    public static final AwemeLocationError LOCATION_PERMISSION_DISABLED;
    public static final AwemeLocationError LOCATION_SERVICE_DISABLED;
    public static final AwemeLocationError UNKNOWN;
    public final String code;
    public final String desc;
    public final ExceptionFrom from;

    public AwemeLocationError() {
        throw null;
    }

    public static EnumEntries<AwemeLocationError> getEntries() {
        return $ENTRIES;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final ExceptionFrom getFrom() {
        return this.from;
    }

    public static AwemeLocationError[] values() {
        return (AwemeLocationError[]) $VALUES.clone();
    }

    static {
        AwemeLocationError awemeLocationError = new AwemeLocationError("UNKNOWN", 0, "-100", "未知错误", null, 4, null);
        UNKNOWN = awemeLocationError;
        AwemeLocationError awemeLocationError2 = new AwemeLocationError("LOCATION_PERMISSION_DISABLED", 1, "101", "应用缺少定位权限", null, 4, null);
        LOCATION_PERMISSION_DISABLED = awemeLocationError2;
        AwemeLocationError awemeLocationError3 = new AwemeLocationError("LOCATION_SERVICE_DISABLED", 2, "102", "系统定位开关关闭", null, 4, null);
        LOCATION_SERVICE_DISABLED = awemeLocationError3;
        AwemeLocationError[] awemeLocationErrorArr = {awemeLocationError, awemeLocationError2, awemeLocationError3};
        $VALUES = awemeLocationErrorArr;
        $ENTRIES = EnumEntriesKt.enumEntries(awemeLocationErrorArr);
    }

    public static AwemeLocationError valueOf(String str) {
        return (AwemeLocationError) Enum.valueOf(AwemeLocationError.class, str);
    }

    public AwemeLocationError(String str, int i, String str2, String str3, ExceptionFrom exceptionFrom, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        exceptionFrom = (i2 & 4) != 0 ? ExceptionFrom.AWEME_LOCATION : exceptionFrom;
        this.code = str2;
        this.desc = str3;
        this.from = exceptionFrom;
    }
}
