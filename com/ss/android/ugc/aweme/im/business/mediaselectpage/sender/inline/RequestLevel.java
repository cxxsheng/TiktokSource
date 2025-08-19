package com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.inline;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class RequestLevel {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RequestLevel[] $VALUES;
    public static final RequestLevel FullFetch;
    public static final RequestLevel UntilDiskCache;
    public static final RequestLevel UntilMemoryCache;

    public static EnumEntries<RequestLevel> getEntries() {
        return $ENTRIES;
    }

    public static RequestLevel[] values() {
        return (RequestLevel[]) $VALUES.clone();
    }

    static {
        RequestLevel requestLevel = new RequestLevel("UntilMemoryCache", 0);
        UntilMemoryCache = requestLevel;
        RequestLevel requestLevel2 = new RequestLevel("UntilDiskCache", 1);
        UntilDiskCache = requestLevel2;
        RequestLevel requestLevel3 = new RequestLevel("FullFetch", 2);
        FullFetch = requestLevel3;
        RequestLevel[] requestLevelArr = {requestLevel, requestLevel2, requestLevel3};
        $VALUES = requestLevelArr;
        $ENTRIES = EnumEntriesKt.enumEntries(requestLevelArr);
    }

    public static RequestLevel valueOf(String str) {
        return (RequestLevel) Enum.valueOf(RequestLevel.class, str);
    }

    public RequestLevel(String str, int i) {
    }
}
