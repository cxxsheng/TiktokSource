package com.bytedance.android.xrsdk.api.sdk;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class EndCallReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EndCallReason[] $VALUES;
    public static final EndCallReason REASON_SECURITY_CALL_PICKUP;
    public final int value = 0;

    public static EnumEntries<EndCallReason> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EndCallReason[] values() {
        return (EndCallReason[]) $VALUES.clone();
    }

    static {
        EndCallReason endCallReason = new EndCallReason();
        REASON_SECURITY_CALL_PICKUP = endCallReason;
        EndCallReason[] endCallReasonArr = {endCallReason};
        $VALUES = endCallReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(endCallReasonArr);
    }

    public static EndCallReason valueOf(String str) {
        return (EndCallReason) Enum.valueOf(EndCallReason.class, str);
    }
}
