package com.ss.android.ugc.aweme.search.optimize;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class ResponseStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ResponseStatus[] $VALUES;
    public static final ResponseStatus FORECAST_HIT;
    public static final ResponseStatus FORECAST_MISS;
    public static final ResponseStatus ON_COMMON_DATA_RECEIVED;
    public static final ResponseStatus ON_FORECAST_DATA_RECEIVED;
    public static final ResponseStatus ON_REAL_DATA_RECEIVED_AFTER_MISS;

    public static EnumEntries<ResponseStatus> getEntries() {
        return $ENTRIES;
    }

    public static ResponseStatus[] values() {
        return (ResponseStatus[]) $VALUES.clone();
    }

    static {
        ResponseStatus responseStatus = new ResponseStatus("ON_COMMON_DATA_RECEIVED", 0);
        ON_COMMON_DATA_RECEIVED = responseStatus;
        ResponseStatus responseStatus2 = new ResponseStatus("ON_FORECAST_DATA_RECEIVED", 1);
        ON_FORECAST_DATA_RECEIVED = responseStatus2;
        ResponseStatus responseStatus3 = new ResponseStatus("FORECAST_HIT", 2);
        FORECAST_HIT = responseStatus3;
        ResponseStatus responseStatus4 = new ResponseStatus("FORECAST_MISS", 3);
        FORECAST_MISS = responseStatus4;
        ResponseStatus responseStatus5 = new ResponseStatus("ON_REAL_DATA_RECEIVED_AFTER_MISS", 4);
        ON_REAL_DATA_RECEIVED_AFTER_MISS = responseStatus5;
        ResponseStatus[] responseStatusArr = {responseStatus, responseStatus2, responseStatus3, responseStatus4, responseStatus5};
        $VALUES = responseStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(responseStatusArr);
    }

    public static ResponseStatus valueOf(String str) {
        return (ResponseStatus) Enum.valueOf(ResponseStatus.class, str);
    }

    public ResponseStatus(String str, int i) {
    }
}
