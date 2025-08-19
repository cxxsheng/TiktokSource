package com.ss.android.ugc.pendant_base.playlet_incentive;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RequestStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RequestStatus[] $VALUES;
    public static final RequestStatus COMPLETED;
    public static final RequestStatus INIT;
    public static final RequestStatus IN_PROGRESS;

    public static EnumEntries<RequestStatus> getEntries() {
        return $ENTRIES;
    }

    public static RequestStatus[] values() {
        return (RequestStatus[]) $VALUES.clone();
    }

    static {
        RequestStatus requestStatus = new RequestStatus("INIT", 0);
        INIT = requestStatus;
        RequestStatus requestStatus2 = new RequestStatus("IN_PROGRESS", 1);
        IN_PROGRESS = requestStatus2;
        RequestStatus requestStatus3 = new RequestStatus("COMPLETED", 2);
        COMPLETED = requestStatus3;
        RequestStatus[] requestStatusArr = {requestStatus, requestStatus2, requestStatus3};
        $VALUES = requestStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(requestStatusArr);
    }

    public static RequestStatus valueOf(String str) {
        return (RequestStatus) Enum.valueOf(RequestStatus.class, str);
    }

    public RequestStatus(String str, int i) {
    }
}
