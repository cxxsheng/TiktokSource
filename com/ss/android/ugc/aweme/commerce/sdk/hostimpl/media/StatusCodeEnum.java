package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.media;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class StatusCodeEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StatusCodeEnum[] $VALUES;
    public static final StatusCodeEnum CODE_CALLBACK_PROGRESS;
    public static final StatusCodeEnum CODE_DEFAULT;
    public static final StatusCodeEnum CODE_FAIL;
    public static final StatusCodeEnum CODE_SUCCESS;
    public final int code;

    public static EnumEntries<StatusCodeEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }

    public static StatusCodeEnum[] values() {
        return (StatusCodeEnum[]) $VALUES.clone();
    }

    static {
        StatusCodeEnum statusCodeEnum = new StatusCodeEnum("CODE_DEFAULT", 0, -1);
        CODE_DEFAULT = statusCodeEnum;
        StatusCodeEnum statusCodeEnum2 = new StatusCodeEnum("CODE_CALLBACK_PROGRESS", 1, 0);
        CODE_CALLBACK_PROGRESS = statusCodeEnum2;
        StatusCodeEnum statusCodeEnum3 = new StatusCodeEnum("CODE_SUCCESS", 2, 1);
        CODE_SUCCESS = statusCodeEnum3;
        StatusCodeEnum statusCodeEnum4 = new StatusCodeEnum("CODE_FAIL", 3, 2);
        CODE_FAIL = statusCodeEnum4;
        StatusCodeEnum[] statusCodeEnumArr = {statusCodeEnum, statusCodeEnum2, statusCodeEnum3, statusCodeEnum4};
        $VALUES = statusCodeEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(statusCodeEnumArr);
    }

    public static StatusCodeEnum valueOf(String str) {
        return (StatusCodeEnum) Enum.valueOf(StatusCodeEnum.class, str);
    }

    public StatusCodeEnum(String str, int i, int i2) {
        this.code = i2;
    }
}
