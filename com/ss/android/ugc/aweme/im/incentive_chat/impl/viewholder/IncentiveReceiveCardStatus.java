package com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes50.dex */
public final class IncentiveReceiveCardStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IncentiveReceiveCardStatus[] $VALUES;
    public static final IncentiveReceiveCardStatus ACCEPT;
    public static final IncentiveReceiveCardStatus DEFAULT;
    public static final IncentiveReceiveCardStatus EXIT;
    public static final IncentiveReceiveCardStatus FALLBACK;
    public static final IncentiveReceiveCardStatus INVALID;
    public static final IncentiveReceiveCardStatus RULE;
    public static final IncentiveReceiveCardStatus SELF_ACCEPT;
    public static final IncentiveReceiveCardStatus SELF_NO_QUOTA;
    public static final IncentiveReceiveCardStatus X_ACCEPT;

    public static EnumEntries<IncentiveReceiveCardStatus> getEntries() {
        return $ENTRIES;
    }

    public static IncentiveReceiveCardStatus[] values() {
        return (IncentiveReceiveCardStatus[]) $VALUES.clone();
    }

    static {
        IncentiveReceiveCardStatus incentiveReceiveCardStatus = new IncentiveReceiveCardStatus("RULE", 0);
        RULE = incentiveReceiveCardStatus;
        IncentiveReceiveCardStatus incentiveReceiveCardStatus2 = new IncentiveReceiveCardStatus("SELF_ACCEPT", 1);
        SELF_ACCEPT = incentiveReceiveCardStatus2;
        IncentiveReceiveCardStatus incentiveReceiveCardStatus3 = new IncentiveReceiveCardStatus("ACCEPT", 2);
        ACCEPT = incentiveReceiveCardStatus3;
        IncentiveReceiveCardStatus incentiveReceiveCardStatus4 = new IncentiveReceiveCardStatus("INVALID", 3);
        INVALID = incentiveReceiveCardStatus4;
        IncentiveReceiveCardStatus incentiveReceiveCardStatus5 = new IncentiveReceiveCardStatus("X_ACCEPT", 4);
        X_ACCEPT = incentiveReceiveCardStatus5;
        IncentiveReceiveCardStatus incentiveReceiveCardStatus6 = new IncentiveReceiveCardStatus("DEFAULT", 5);
        DEFAULT = incentiveReceiveCardStatus6;
        IncentiveReceiveCardStatus incentiveReceiveCardStatus7 = new IncentiveReceiveCardStatus("FALLBACK", 6);
        FALLBACK = incentiveReceiveCardStatus7;
        IncentiveReceiveCardStatus incentiveReceiveCardStatus8 = new IncentiveReceiveCardStatus("SELF_NO_QUOTA", 7);
        SELF_NO_QUOTA = incentiveReceiveCardStatus8;
        IncentiveReceiveCardStatus incentiveReceiveCardStatus9 = new IncentiveReceiveCardStatus("EXIT", 8);
        EXIT = incentiveReceiveCardStatus9;
        IncentiveReceiveCardStatus[] incentiveReceiveCardStatusArr = {incentiveReceiveCardStatus, incentiveReceiveCardStatus2, incentiveReceiveCardStatus3, incentiveReceiveCardStatus4, incentiveReceiveCardStatus5, incentiveReceiveCardStatus6, incentiveReceiveCardStatus7, incentiveReceiveCardStatus8, incentiveReceiveCardStatus9};
        $VALUES = incentiveReceiveCardStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(incentiveReceiveCardStatusArr);
    }

    public static IncentiveReceiveCardStatus valueOf(String str) {
        return (IncentiveReceiveCardStatus) Enum.valueOf(IncentiveReceiveCardStatus.class, str);
    }

    public IncentiveReceiveCardStatus(String str, int i) {
    }
}
