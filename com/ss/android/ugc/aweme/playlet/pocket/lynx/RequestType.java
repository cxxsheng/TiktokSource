package com.ss.android.ugc.aweme.playlet.pocket.lynx;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class RequestType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RequestType[] $VALUES;
    public static final RequestType LoadMoreDownwards;
    public static final RequestType LoadMoreUpwards;
    public static final RequestType refresh;
    public static final RequestType unknown;
    public final int value;

    public static EnumEntries<RequestType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RequestType[] values() {
        return (RequestType[]) $VALUES.clone();
    }

    static {
        RequestType requestType = new RequestType("unknown", 0, -1);
        unknown = requestType;
        RequestType requestType2 = new RequestType("refresh", 1, 0);
        refresh = requestType2;
        RequestType requestType3 = new RequestType("LoadMoreDownwards", 2, 1);
        LoadMoreDownwards = requestType3;
        RequestType requestType4 = new RequestType("LoadMoreUpwards", 3, 2);
        LoadMoreUpwards = requestType4;
        RequestType[] requestTypeArr = {requestType, requestType2, requestType3, requestType4};
        $VALUES = requestTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(requestTypeArr);
    }

    public static RequestType valueOf(String str) {
        return (RequestType) Enum.valueOf(RequestType.class, str);
    }

    public RequestType(String str, int i, int i2) {
        this.value = i2;
    }
}
