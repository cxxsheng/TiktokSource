package com.ss.android.ugc.aweme.sticker.dispatcher.request;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class RequestSource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RequestSource[] $VALUES;
    public static final RequestSource MANUAL_SET;
    public static final RequestSource RECOVER;
    public static final RequestSource UI_CLICK;
    public static final RequestSource UI_GALLERY;

    public static EnumEntries<RequestSource> getEntries() {
        return $ENTRIES;
    }

    public static RequestSource[] values() {
        return (RequestSource[]) $VALUES.clone();
    }

    static {
        RequestSource requestSource = new RequestSource("UI_CLICK", 0);
        UI_CLICK = requestSource;
        RequestSource requestSource2 = new RequestSource("UI_GALLERY", 1);
        UI_GALLERY = requestSource2;
        RequestSource requestSource3 = new RequestSource("MANUAL_SET", 2);
        MANUAL_SET = requestSource3;
        RequestSource requestSource4 = new RequestSource("RECOVER", 3);
        RECOVER = requestSource4;
        RequestSource[] requestSourceArr = {requestSource, requestSource2, requestSource3, requestSource4};
        $VALUES = requestSourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(requestSourceArr);
    }

    public static RequestSource valueOf(String str) {
        return (RequestSource) Enum.valueOf(RequestSource.class, str);
    }

    public RequestSource(String str, int i) {
    }
}
