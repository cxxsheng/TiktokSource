package com.ss.android.ugc.aweme.fund.redpacket.def;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class RedPacketOpenStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RedPacketOpenStatus[] $VALUES;
    public static final RedPacketOpenStatus ALREADY_RECEIVED;
    public static final RedPacketOpenStatus BUSINESS_CODE;
    public static final RedPacketOpenStatus DUE;
    public static final RedPacketOpenStatus FAIL;
    public static final RedPacketOpenStatus OVER;
    public static final RedPacketOpenStatus SUCCESS;
    public final int value;

    public static EnumEntries<RedPacketOpenStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RedPacketOpenStatus[] values() {
        return (RedPacketOpenStatus[]) $VALUES.clone();
    }

    static {
        RedPacketOpenStatus redPacketOpenStatus = new RedPacketOpenStatus("SUCCESS", 0, 1);
        SUCCESS = redPacketOpenStatus;
        RedPacketOpenStatus redPacketOpenStatus2 = new RedPacketOpenStatus("ALREADY_RECEIVED", 1, 2);
        ALREADY_RECEIVED = redPacketOpenStatus2;
        RedPacketOpenStatus redPacketOpenStatus3 = new RedPacketOpenStatus("FAIL", 2, 3);
        FAIL = redPacketOpenStatus3;
        RedPacketOpenStatus redPacketOpenStatus4 = new RedPacketOpenStatus("OVER", 3, 4);
        OVER = redPacketOpenStatus4;
        RedPacketOpenStatus redPacketOpenStatus5 = new RedPacketOpenStatus("DUE", 4, 5);
        DUE = redPacketOpenStatus5;
        RedPacketOpenStatus redPacketOpenStatus6 = new RedPacketOpenStatus("BUSINESS_CODE", 5, 6);
        BUSINESS_CODE = redPacketOpenStatus6;
        RedPacketOpenStatus[] redPacketOpenStatusArr = {redPacketOpenStatus, redPacketOpenStatus2, redPacketOpenStatus3, redPacketOpenStatus4, redPacketOpenStatus5, redPacketOpenStatus6};
        $VALUES = redPacketOpenStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(redPacketOpenStatusArr);
    }

    public static RedPacketOpenStatus valueOf(String str) {
        return (RedPacketOpenStatus) Enum.valueOf(RedPacketOpenStatus.class, str);
    }

    public RedPacketOpenStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
