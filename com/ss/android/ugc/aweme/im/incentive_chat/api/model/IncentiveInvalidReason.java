package com.ss.android.ugc.aweme.im.incentive_chat.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class IncentiveInvalidReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IncentiveInvalidReason[] $VALUES;
    public static final IncentiveInvalidReason INVITE_CANCEL;
    public final int key = 1;

    public static EnumEntries<IncentiveInvalidReason> getEntries() {
        return $ENTRIES;
    }

    public final int getKey() {
        return this.key;
    }

    public static IncentiveInvalidReason[] values() {
        return (IncentiveInvalidReason[]) $VALUES.clone();
    }

    static {
        IncentiveInvalidReason incentiveInvalidReason = new IncentiveInvalidReason();
        INVITE_CANCEL = incentiveInvalidReason;
        IncentiveInvalidReason[] incentiveInvalidReasonArr = {incentiveInvalidReason};
        $VALUES = incentiveInvalidReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(incentiveInvalidReasonArr);
    }

    public static IncentiveInvalidReason valueOf(String str) {
        return (IncentiveInvalidReason) Enum.valueOf(IncentiveInvalidReason.class, str);
    }
}
