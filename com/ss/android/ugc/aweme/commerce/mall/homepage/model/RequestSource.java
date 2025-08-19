package com.ss.android.ugc.aweme.commerce.mall.homepage.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class RequestSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RequestSource[] $VALUES;
    public static final RequestSource MESSAGE_SPLIT;
    public static final RequestSource NORMAL_MESSAGE;
    public static final RequestSource NORMAL_MESSAGE_LEAVE_MALL;
    public final String source;

    public static EnumEntries<RequestSource> getEntries() {
        return $ENTRIES;
    }

    public final String getSource() {
        return this.source;
    }

    public static RequestSource[] values() {
        return (RequestSource[]) $VALUES.clone();
    }

    static {
        RequestSource requestSource = new RequestSource("MESSAGE_SPLIT", 0, "message_split");
        MESSAGE_SPLIT = requestSource;
        RequestSource requestSource2 = new RequestSource("NORMAL_MESSAGE", 1, "normal_message");
        NORMAL_MESSAGE = requestSource2;
        RequestSource requestSource3 = new RequestSource("NORMAL_MESSAGE_LEAVE_MALL", 2, "normal_message_leave_mall");
        NORMAL_MESSAGE_LEAVE_MALL = requestSource3;
        RequestSource[] requestSourceArr = {requestSource, requestSource2, requestSource3};
        $VALUES = requestSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(requestSourceArr);
    }

    public static RequestSource valueOf(String str) {
        return (RequestSource) Enum.valueOf(RequestSource.class, str);
    }

    public RequestSource(String str, int i, String str2) {
        this.source = str2;
    }
}
