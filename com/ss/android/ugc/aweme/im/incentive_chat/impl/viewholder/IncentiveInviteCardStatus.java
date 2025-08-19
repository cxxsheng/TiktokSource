package com.ss.android.ugc.aweme.im.incentive_chat.impl.viewholder;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes50.dex */
public final class IncentiveInviteCardStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IncentiveInviteCardStatus[] $VALUES;
    public static final IncentiveInviteCardStatus ACCEPT;
    public static final IncentiveInviteCardStatus DEFAULT;
    public static final IncentiveInviteCardStatus EXIT;
    public static final IncentiveInviteCardStatus FALLBACK;
    public static final IncentiveInviteCardStatus GROUP_NO_QUOTA;
    public static final IncentiveInviteCardStatus PART_ACCEPT;
    public static final IncentiveInviteCardStatus SELF_NO_QUOTA;
    public static final IncentiveInviteCardStatus TIME_OUT;
    public static final IncentiveInviteCardStatus TO_BE_ACCEPT;

    public static EnumEntries<IncentiveInviteCardStatus> getEntries() {
        return $ENTRIES;
    }

    public static IncentiveInviteCardStatus[] values() {
        return (IncentiveInviteCardStatus[]) $VALUES.clone();
    }

    static {
        IncentiveInviteCardStatus incentiveInviteCardStatus = new IncentiveInviteCardStatus("ACCEPT", 0);
        ACCEPT = incentiveInviteCardStatus;
        IncentiveInviteCardStatus incentiveInviteCardStatus2 = new IncentiveInviteCardStatus("TO_BE_ACCEPT", 1);
        TO_BE_ACCEPT = incentiveInviteCardStatus2;
        IncentiveInviteCardStatus incentiveInviteCardStatus3 = new IncentiveInviteCardStatus("SELF_NO_QUOTA", 2);
        SELF_NO_QUOTA = incentiveInviteCardStatus3;
        IncentiveInviteCardStatus incentiveInviteCardStatus4 = new IncentiveInviteCardStatus("GROUP_NO_QUOTA", 3);
        GROUP_NO_QUOTA = incentiveInviteCardStatus4;
        IncentiveInviteCardStatus incentiveInviteCardStatus5 = new IncentiveInviteCardStatus("PART_ACCEPT", 4);
        PART_ACCEPT = incentiveInviteCardStatus5;
        IncentiveInviteCardStatus incentiveInviteCardStatus6 = new IncentiveInviteCardStatus("TIME_OUT", 5);
        TIME_OUT = incentiveInviteCardStatus6;
        IncentiveInviteCardStatus incentiveInviteCardStatus7 = new IncentiveInviteCardStatus("FALLBACK", 6);
        FALLBACK = incentiveInviteCardStatus7;
        IncentiveInviteCardStatus incentiveInviteCardStatus8 = new IncentiveInviteCardStatus("DEFAULT", 7);
        DEFAULT = incentiveInviteCardStatus8;
        IncentiveInviteCardStatus incentiveInviteCardStatus9 = new IncentiveInviteCardStatus("EXIT", 8);
        EXIT = incentiveInviteCardStatus9;
        IncentiveInviteCardStatus[] incentiveInviteCardStatusArr = {incentiveInviteCardStatus, incentiveInviteCardStatus2, incentiveInviteCardStatus3, incentiveInviteCardStatus4, incentiveInviteCardStatus5, incentiveInviteCardStatus6, incentiveInviteCardStatus7, incentiveInviteCardStatus8, incentiveInviteCardStatus9};
        $VALUES = incentiveInviteCardStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(incentiveInviteCardStatusArr);
    }

    public static IncentiveInviteCardStatus valueOf(String str) {
        return (IncentiveInviteCardStatus) Enum.valueOf(IncentiveInviteCardStatus.class, str);
    }

    public IncentiveInviteCardStatus(String str, int i) {
    }
}
