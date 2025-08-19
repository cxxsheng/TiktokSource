package com.ss.android.ugc.aweme.shortvideo.tc21.def;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class RedPacketDetailStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RedPacketDetailStatus[] $VALUES;
    public static final RedPacketDetailStatus RP_ALL_RECV;
    public static final RedPacketDetailStatus RP_FAIL;
    public static final RedPacketDetailStatus RP_OVERDUE;
    public static final RedPacketDetailStatus RP_PAYING;
    public static final RedPacketDetailStatus RP_SEND_SUCCESS;
    public static final RedPacketDetailStatus RP_UNKNOWN;
    public final int value;

    public static EnumEntries<RedPacketDetailStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RedPacketDetailStatus[] values() {
        return (RedPacketDetailStatus[]) $VALUES.clone();
    }

    static {
        RedPacketDetailStatus redPacketDetailStatus = new RedPacketDetailStatus("RP_PAYING", 0, 1);
        RP_PAYING = redPacketDetailStatus;
        RedPacketDetailStatus redPacketDetailStatus2 = new RedPacketDetailStatus("RP_FAIL", 1, 2);
        RP_FAIL = redPacketDetailStatus2;
        RedPacketDetailStatus redPacketDetailStatus3 = new RedPacketDetailStatus("RP_SEND_SUCCESS", 2, 3);
        RP_SEND_SUCCESS = redPacketDetailStatus3;
        RedPacketDetailStatus redPacketDetailStatus4 = new RedPacketDetailStatus("RP_ALL_RECV", 3, 4);
        RP_ALL_RECV = redPacketDetailStatus4;
        RedPacketDetailStatus redPacketDetailStatus5 = new RedPacketDetailStatus("RP_OVERDUE", 4, 5);
        RP_OVERDUE = redPacketDetailStatus5;
        RedPacketDetailStatus redPacketDetailStatus6 = new RedPacketDetailStatus("RP_UNKNOWN", 5, 6);
        RP_UNKNOWN = redPacketDetailStatus6;
        RedPacketDetailStatus[] redPacketDetailStatusArr = {redPacketDetailStatus, redPacketDetailStatus2, redPacketDetailStatus3, redPacketDetailStatus4, redPacketDetailStatus5, redPacketDetailStatus6};
        $VALUES = redPacketDetailStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(redPacketDetailStatusArr);
    }

    public static RedPacketDetailStatus valueOf(String str) {
        return (RedPacketDetailStatus) Enum.valueOf(RedPacketDetailStatus.class, str);
    }

    public RedPacketDetailStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
