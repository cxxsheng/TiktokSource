package com.ss.android.ugc.aweme.usercenter.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class RequestType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RequestType[] $VALUES;
    public static final RequestType Get;
    public static final RequestType Plan;
    public static final RequestType Report;
    public static final RequestType Sync;

    public static EnumEntries<RequestType> getEntries() {
        return $ENTRIES;
    }

    public static RequestType[] values() {
        return (RequestType[]) $VALUES.clone();
    }

    static {
        RequestType requestType = new RequestType("Sync", 0);
        Sync = requestType;
        RequestType requestType2 = new RequestType("Plan", 1);
        Plan = requestType2;
        RequestType requestType3 = new RequestType("Get", 2);
        Get = requestType3;
        RequestType requestType4 = new RequestType("Report", 3);
        Report = requestType4;
        RequestType[] requestTypeArr = {requestType, requestType2, requestType3, requestType4};
        $VALUES = requestTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(requestTypeArr);
    }

    public static RequestType valueOf(String str) {
        return (RequestType) Enum.valueOf(RequestType.class, str);
    }

    public RequestType(String str, int i) {
    }
}
