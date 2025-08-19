package com.ss.android.ugc.aweme.usercenter.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class RequestSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RequestSource[] $VALUES;
    public static final RequestSource CLOSE_FRIENDS;
    public static final RequestSource COLD_UP;
    public static final RequestSource FRONTIER;
    public static final RequestSource HOT_UP;
    public static final RequestSource RETRY;
    public static final RequestSource SOCIAL_PLATFORM;
    public final int index;

    public static EnumEntries<RequestSource> getEntries() {
        return $ENTRIES;
    }

    public final int getIndex() {
        return this.index;
    }

    public static RequestSource[] values() {
        return (RequestSource[]) $VALUES.clone();
    }

    static {
        RequestSource requestSource = new RequestSource("COLD_UP", 0, 1);
        COLD_UP = requestSource;
        RequestSource requestSource2 = new RequestSource("FRONTIER", 1, 2);
        FRONTIER = requestSource2;
        RequestSource requestSource3 = new RequestSource("HOT_UP", 2, 5);
        HOT_UP = requestSource3;
        RequestSource requestSource4 = new RequestSource("CLOSE_FRIENDS", 3, 6);
        CLOSE_FRIENDS = requestSource4;
        RequestSource requestSource5 = new RequestSource("RETRY", 4, 7);
        RETRY = requestSource5;
        RequestSource requestSource6 = new RequestSource("SOCIAL_PLATFORM", 5, 100);
        SOCIAL_PLATFORM = requestSource6;
        RequestSource[] requestSourceArr = {requestSource, requestSource2, requestSource3, requestSource4, requestSource5, requestSource6};
        $VALUES = requestSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(requestSourceArr);
    }

    public static RequestSource valueOf(String str) {
        return (RequestSource) Enum.valueOf(RequestSource.class, str);
    }

    public RequestSource(String str, int i, int i2) {
        this.index = i2;
    }
}
