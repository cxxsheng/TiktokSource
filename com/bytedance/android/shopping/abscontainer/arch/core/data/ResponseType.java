package com.bytedance.android.shopping.abscontainer.arch.core.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes53.dex */
public final class ResponseType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ResponseType[] $VALUES;
    public static final ResponseType QUERY;
    public static final ResponseType UPLINK;

    public static EnumEntries<ResponseType> getEntries() {
        return $ENTRIES;
    }

    public static ResponseType[] values() {
        return (ResponseType[]) $VALUES.clone();
    }

    static {
        ResponseType responseType = new ResponseType("QUERY", 0);
        QUERY = responseType;
        ResponseType responseType2 = new ResponseType("UPLINK", 1);
        UPLINK = responseType2;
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
