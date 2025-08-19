package com.ss.android.ugc.aweme.port.in.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class RequestBackgroundState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RequestBackgroundState[] $VALUES;
    public static final RequestBackgroundState COLD_START;
    public static final RequestBackgroundState DRAFT_PAGE;
    public static final RequestBackgroundState LOADING_PAGE;
    public static final RequestBackgroundState POST_LOADING_PAGE;
    public static final RequestBackgroundState WARM_START;
    public final String value;

    public static EnumEntries<RequestBackgroundState> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static RequestBackgroundState[] values() {
        return (RequestBackgroundState[]) $VALUES.clone();
    }

    static {
        RequestBackgroundState requestBackgroundState = new RequestBackgroundState("LOADING_PAGE", 0, "loading_page");
        LOADING_PAGE = requestBackgroundState;
        RequestBackgroundState requestBackgroundState2 = new RequestBackgroundState("POST_LOADING_PAGE", 1, "post_loading_page");
        POST_LOADING_PAGE = requestBackgroundState2;
        RequestBackgroundState requestBackgroundState3 = new RequestBackgroundState("COLD_START", 2, "cold_start");
        COLD_START = requestBackgroundState3;
        RequestBackgroundState requestBackgroundState4 = new RequestBackgroundState("WARM_START", 3, "warm_start");
        WARM_START = requestBackgroundState4;
        RequestBackgroundState requestBackgroundState5 = new RequestBackgroundState("DRAFT_PAGE", 4, "draft_page");
        DRAFT_PAGE = requestBackgroundState5;
        RequestBackgroundState[] requestBackgroundStateArr = {requestBackgroundState, requestBackgroundState2, requestBackgroundState3, requestBackgroundState4, requestBackgroundState5};
        $VALUES = requestBackgroundStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(requestBackgroundStateArr);
    }

    public static RequestBackgroundState valueOf(String str) {
        return (RequestBackgroundState) Enum.valueOf(RequestBackgroundState.class, str);
    }

    public RequestBackgroundState(String str, int i, String str2) {
        this.value = str2;
    }
}
