package com.ss.android.ugc.aweme.search.visualsearch.vm;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class ResponseCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ResponseCode[] $VALUES;
    public static final ResponseCode CANCEL;
    public static final ResponseCode COMPLETE;
    public static final ResponseCode EMPTY;
    public static final ResponseCode FAILED;
    public static final ResponseCode SUCCESS;

    public static EnumEntries<ResponseCode> getEntries() {
        return $ENTRIES;
    }

    public static ResponseCode[] values() {
        return (ResponseCode[]) $VALUES.clone();
    }

    static {
        ResponseCode responseCode = new ResponseCode("SUCCESS", 0);
        SUCCESS = responseCode;
        ResponseCode responseCode2 = new ResponseCode("FAILED", 1);
        FAILED = responseCode2;
        ResponseCode responseCode3 = new ResponseCode("EMPTY", 2);
        EMPTY = responseCode3;
        ResponseCode responseCode4 = new ResponseCode("COMPLETE", 3);
        COMPLETE = responseCode4;
        ResponseCode responseCode5 = new ResponseCode("CANCEL", 4);
        CANCEL = responseCode5;
        ResponseCode[] responseCodeArr = {responseCode, responseCode2, responseCode3, responseCode4, responseCode5};
        $VALUES = responseCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(responseCodeArr);
    }

    public static ResponseCode valueOf(String str) {
        return (ResponseCode) Enum.valueOf(ResponseCode.class, str);
    }

    public ResponseCode(String str, int i) {
    }
}
