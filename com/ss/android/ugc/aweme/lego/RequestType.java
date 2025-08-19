package com.ss.android.ugc.aweme.lego;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes21.dex */
public final class RequestType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RequestType[] $VALUES;
    public static final RequestType P0 = new RequestType("P0", 0);
    public static final RequestType NORMAL = new RequestType("NORMAL", 1);
    public static final RequestType SPARSE = new RequestType("SPARSE", 2);
    public static final RequestType IDLE = new RequestType("IDLE", 3);

    public static final /* synthetic */ RequestType[] $values() {
        return new RequestType[]{P0, NORMAL, SPARSE, IDLE};
    }

    public static EnumEntries<RequestType> getEntries() {
        return $ENTRIES;
    }

    public static RequestType[] values() {
        return (RequestType[]) $VALUES.clone();
    }

    static {
        RequestType[] requestTypeArr$values = $values();
        $VALUES = requestTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(requestTypeArr$values);
    }

    public static RequestType valueOf(String str) {
        return (RequestType) Enum.valueOf(RequestType.class, str);
    }

    public RequestType(String str, int i) {
    }
}
