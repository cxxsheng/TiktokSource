package com.ss.android.ugc.aweme.shortvideo.tc21.def;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class RedPacketCouponStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RedPacketCouponStatus[] $VALUES;
    public static final RedPacketCouponStatus C_AVAILABLE;
    public static final RedPacketCouponStatus C_OVERDUE;
    public static final RedPacketCouponStatus C_UNAVAILABLE;
    public final int value;

    public static EnumEntries<RedPacketCouponStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static RedPacketCouponStatus[] values() {
        return (RedPacketCouponStatus[]) $VALUES.clone();
    }

    static {
        RedPacketCouponStatus redPacketCouponStatus = new RedPacketCouponStatus("C_AVAILABLE", 0, 1);
        C_AVAILABLE = redPacketCouponStatus;
        RedPacketCouponStatus redPacketCouponStatus2 = new RedPacketCouponStatus("C_UNAVAILABLE", 1, 2);
        C_UNAVAILABLE = redPacketCouponStatus2;
        RedPacketCouponStatus redPacketCouponStatus3 = new RedPacketCouponStatus("C_OVERDUE", 2, 3);
        C_OVERDUE = redPacketCouponStatus3;
        RedPacketCouponStatus[] redPacketCouponStatusArr = {redPacketCouponStatus, redPacketCouponStatus2, redPacketCouponStatus3};
        $VALUES = redPacketCouponStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(redPacketCouponStatusArr);
    }

    public static RedPacketCouponStatus valueOf(String str) {
        return (RedPacketCouponStatus) Enum.valueOf(RedPacketCouponStatus.class, str);
    }

    public RedPacketCouponStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
