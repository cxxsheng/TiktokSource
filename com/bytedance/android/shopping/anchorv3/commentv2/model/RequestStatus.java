package com.bytedance.android.shopping.anchorv3.commentv2.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes38.dex */
public final class RequestStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RequestStatus[] $VALUES;
    public static final RequestStatus STATUS_DEFAULT;
    public static final RequestStatus STATUS_READY;
    public static final RequestStatus STATUS_REQUESTING;
    public final int status;

    public static EnumEntries<RequestStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getStatus() {
        return this.status;
    }

    public static RequestStatus[] values() {
        return (RequestStatus[]) $VALUES.clone();
    }

    static {
        RequestStatus requestStatus = new RequestStatus("STATUS_DEFAULT", 0, -1);
        STATUS_DEFAULT = requestStatus;
        RequestStatus requestStatus2 = new RequestStatus("STATUS_REQUESTING", 1, 0);
        STATUS_REQUESTING = requestStatus2;
        RequestStatus requestStatus3 = new RequestStatus("STATUS_READY", 2, 1);
        STATUS_READY = requestStatus3;
        RequestStatus[] requestStatusArr = {requestStatus, requestStatus2, requestStatus3};
        $VALUES = requestStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(requestStatusArr);
    }

    public static RequestStatus valueOf(String str) {
        return (RequestStatus) Enum.valueOf(RequestStatus.class, str);
    }

    public RequestStatus(String str, int i, int i2) {
        this.status = i2;
    }
}
