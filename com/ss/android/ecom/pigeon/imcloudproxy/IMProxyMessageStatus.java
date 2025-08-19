package com.ss.android.ecom.pigeon.imcloudproxy;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes37.dex */
public final class IMProxyMessageStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IMProxyMessageStatus[] $VALUES;
    public static final IMProxyMessageStatus AVAILABLE;
    public static final IMProxyMessageStatus DELETED;
    public static final IMProxyMessageStatus INVISIBLE;
    public static final IMProxyMessageStatus NOT_EXIST;
    public static final IMProxyMessageStatus RECALLED;

    public static EnumEntries<IMProxyMessageStatus> getEntries() {
        return $ENTRIES;
    }

    public static IMProxyMessageStatus[] values() {
        return (IMProxyMessageStatus[]) $VALUES.clone();
    }

    static {
        IMProxyMessageStatus iMProxyMessageStatus = new IMProxyMessageStatus("AVAILABLE", 0);
        AVAILABLE = iMProxyMessageStatus;
        IMProxyMessageStatus iMProxyMessageStatus2 = new IMProxyMessageStatus("NOT_EXIST", 1);
        NOT_EXIST = iMProxyMessageStatus2;
        IMProxyMessageStatus iMProxyMessageStatus3 = new IMProxyMessageStatus("INVISIBLE", 2);
        INVISIBLE = iMProxyMessageStatus3;
        IMProxyMessageStatus iMProxyMessageStatus4 = new IMProxyMessageStatus("RECALLED", 3);
        RECALLED = iMProxyMessageStatus4;
        IMProxyMessageStatus iMProxyMessageStatus5 = new IMProxyMessageStatus("DELETED", 4);
        DELETED = iMProxyMessageStatus5;
        IMProxyMessageStatus[] iMProxyMessageStatusArr = {iMProxyMessageStatus, iMProxyMessageStatus2, iMProxyMessageStatus3, iMProxyMessageStatus4, iMProxyMessageStatus5};
        $VALUES = iMProxyMessageStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iMProxyMessageStatusArr);
    }

    public static IMProxyMessageStatus valueOf(String str) {
        return (IMProxyMessageStatus) Enum.valueOf(IMProxyMessageStatus.class, str);
    }

    public IMProxyMessageStatus(String str, int i) {
    }
}
