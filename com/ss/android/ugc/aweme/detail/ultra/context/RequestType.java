package com.ss.android.ugc.aweme.detail.ultra.context;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class RequestType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RequestType[] $VALUES;
    public static final RequestType LOAD_LATEST;
    public static final RequestType LOAD_MORE;
    public static final RequestType REFRESH;

    public static EnumEntries<RequestType> getEntries() {
        return $ENTRIES;
    }

    public static RequestType[] values() {
        return (RequestType[]) $VALUES.clone();
    }

    static {
        RequestType requestType = new RequestType("REFRESH", 0);
        REFRESH = requestType;
        RequestType requestType2 = new RequestType("LOAD_MORE", 1);
        LOAD_MORE = requestType2;
        RequestType requestType3 = new RequestType("LOAD_LATEST", 2);
        LOAD_LATEST = requestType3;
        RequestType[] requestTypeArr = {requestType, requestType2, requestType3};
        $VALUES = requestTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(requestTypeArr);
    }

    public static RequestType valueOf(String str) {
        return (RequestType) Enum.valueOf(RequestType.class, str);
    }

    public RequestType(String str, int i) {
    }
}
