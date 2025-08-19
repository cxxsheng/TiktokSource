package com.bytedance.gamecp.cloudgame_impl.providerv2.launch;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class RequestType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RequestType[] $VALUES;
    public static final RequestType IDLE;
    public static final RequestType INIT_REQUEST;
    public static final RequestType INIT_WITH_QUEUE;

    public static EnumEntries<RequestType> getEntries() {
        return $ENTRIES;
    }

    public static RequestType[] values() {
        return (RequestType[]) $VALUES.clone();
    }

    static {
        RequestType requestType = new RequestType("IDLE", 0);
        IDLE = requestType;
        RequestType requestType2 = new RequestType("INIT_REQUEST", 1);
        INIT_REQUEST = requestType2;
        RequestType requestType3 = new RequestType("INIT_WITH_QUEUE", 2);
        INIT_WITH_QUEUE = requestType3;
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
