package com.ss.android.ugc.aweme.miniluna.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class ResponseStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ResponseStatus[] $VALUES;
    public static final ResponseStatus FAILED;
    public static final ResponseStatus PROHIBIT;
    public static final ResponseStatus SUCCESS;
    public final String value;

    public static EnumEntries<ResponseStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ResponseStatus[] values() {
        return (ResponseStatus[]) $VALUES.clone();
    }

    static {
        ResponseStatus responseStatus = new ResponseStatus("SUCCESS", 0, "success");
        SUCCESS = responseStatus;
        ResponseStatus responseStatus2 = new ResponseStatus("FAILED", 1, "failed");
        FAILED = responseStatus2;
        ResponseStatus responseStatus3 = new ResponseStatus("PROHIBIT", 2, "prohibit");
        PROHIBIT = responseStatus3;
        ResponseStatus[] responseStatusArr = {responseStatus, responseStatus2, responseStatus3};
        $VALUES = responseStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(responseStatusArr);
    }

    public static ResponseStatus valueOf(String str) {
        return (ResponseStatus) Enum.valueOf(ResponseStatus.class, str);
    }

    public ResponseStatus(String str, int i, String str2) {
        this.value = str2;
    }
}
