package com.ss.ugc.android.editor.base.network;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class RequestType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RequestType[] $VALUES;
    public static final RequestType FILE;
    public static final RequestType GET;
    public static final RequestType POST;

    public static EnumEntries<RequestType> getEntries() {
        return $ENTRIES;
    }

    public static RequestType[] values() {
        return (RequestType[]) $VALUES.clone();
    }

    static {
        RequestType requestType = new RequestType("GET", 0);
        GET = requestType;
        RequestType requestType2 = new RequestType("POST", 1);
        POST = requestType2;
        RequestType requestType3 = new RequestType("FILE", 2);
        FILE = requestType3;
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
