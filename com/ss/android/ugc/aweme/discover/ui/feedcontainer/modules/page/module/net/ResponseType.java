package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class ResponseType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ResponseType[] $VALUES;
    public static final ResponseType CHUNK_STREAM;
    public static final ResponseType COMMON;

    public static EnumEntries<ResponseType> getEntries() {
        return $ENTRIES;
    }

    public static ResponseType[] values() {
        return (ResponseType[]) $VALUES.clone();
    }

    static {
        ResponseType responseType = new ResponseType("COMMON", 0);
        COMMON = responseType;
        ResponseType responseType2 = new ResponseType("CHUNK_STREAM", 1);
        CHUNK_STREAM = responseType2;
        ResponseType[] responseTypeArr = {responseType, responseType2};
        $VALUES = responseTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(responseTypeArr);
    }

    public static ResponseType valueOf(String str) {
        return (ResponseType) Enum.valueOf(ResponseType.class, str);
    }

    public ResponseType(String str, int i) {
    }
}
