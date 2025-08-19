package com.ss.android.ugc.aweme.external;

import X.C2191471Aj0;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class RequestType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RequestType[] $VALUES;
    public static final C2191471Aj0 Companion;
    public static final RequestType LunaDetail;
    public static final RequestType LunaTrackIdList;
    public static final RequestType LunaVideoDetail;
    public static final RequestType MusicCollect;
    public static final RequestType MusicDetail;
    public static final RequestType None;
    public static final RequestType SearchMusic;

    public static EnumEntries<RequestType> getEntries() {
        return $ENTRIES;
    }

    public static RequestType[] values() {
        return (RequestType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.1Aj0] */
    static {
        RequestType requestType = new RequestType("MusicDetail", 0);
        MusicDetail = requestType;
        RequestType requestType2 = new RequestType("MusicCollect", 1);
        MusicCollect = requestType2;
        RequestType requestType3 = new RequestType("SearchMusic", 2);
        SearchMusic = requestType3;
        RequestType requestType4 = new RequestType("LunaDetail", 3);
        LunaDetail = requestType4;
        RequestType requestType5 = new RequestType("LunaVideoDetail", 4);
        LunaVideoDetail = requestType5;
        RequestType requestType6 = new RequestType("LunaTrackIdList", 5);
        LunaTrackIdList = requestType6;
        RequestType requestType7 = new RequestType("None", 6);
        None = requestType7;
        RequestType[] requestTypeArr = {requestType, requestType2, requestType3, requestType4, requestType5, requestType6, requestType7};
        $VALUES = requestTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(requestTypeArr);
        Companion = new Object() { // from class: X.1Aj0
        };
    }

    public static RequestType valueOf(String str) {
        return (RequestType) Enum.valueOf(RequestType.class, str);
    }

    public RequestType(String str, int i) {
    }
}
