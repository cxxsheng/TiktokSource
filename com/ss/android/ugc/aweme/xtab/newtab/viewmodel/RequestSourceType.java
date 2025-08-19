package com.ss.android.ugc.aweme.xtab.newtab.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class RequestSourceType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RequestSourceType[] $VALUES;
    public static final RequestSourceType BOTH;
    public static final RequestSourceType DEFAULT;
    public static final RequestSourceType SPLIT_FEED;
    public static final RequestSourceType SPLIT_REVISIT;

    public static EnumEntries<RequestSourceType> getEntries() {
        return $ENTRIES;
    }

    public static RequestSourceType[] values() {
        return (RequestSourceType[]) $VALUES.clone();
    }

    static {
        RequestSourceType requestSourceType = new RequestSourceType("DEFAULT", 0);
        DEFAULT = requestSourceType;
        RequestSourceType requestSourceType2 = new RequestSourceType("BOTH", 1);
        BOTH = requestSourceType2;
        RequestSourceType requestSourceType3 = new RequestSourceType("SPLIT_FEED", 2);
        SPLIT_FEED = requestSourceType3;
        RequestSourceType requestSourceType4 = new RequestSourceType("SPLIT_REVISIT", 3);
        SPLIT_REVISIT = requestSourceType4;
        RequestSourceType[] requestSourceTypeArr = {requestSourceType, requestSourceType2, requestSourceType3, requestSourceType4};
        $VALUES = requestSourceTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(requestSourceTypeArr);
    }

    public static RequestSourceType valueOf(String str) {
        return (RequestSourceType) Enum.valueOf(RequestSourceType.class, str);
    }

    public RequestSourceType(String str, int i) {
    }
}
