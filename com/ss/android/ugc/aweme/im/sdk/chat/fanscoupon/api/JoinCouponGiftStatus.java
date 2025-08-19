package com.ss.android.ugc.aweme.im.sdk.chat.fanscoupon.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class JoinCouponGiftStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ JoinCouponGiftStatus[] $VALUES;
    public static final JoinCouponGiftStatus InOperation;
    public static final JoinCouponGiftStatus Invalid;
    public static final JoinCouponGiftStatus NotInOperation;
    public final int value;

    public static EnumEntries<JoinCouponGiftStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static JoinCouponGiftStatus[] values() {
        return (JoinCouponGiftStatus[]) $VALUES.clone();
    }

    static {
        JoinCouponGiftStatus joinCouponGiftStatus = new JoinCouponGiftStatus("Invalid", 0, 0);
        Invalid = joinCouponGiftStatus;
        JoinCouponGiftStatus joinCouponGiftStatus2 = new JoinCouponGiftStatus("NotInOperation", 1, 1);
        NotInOperation = joinCouponGiftStatus2;
        JoinCouponGiftStatus joinCouponGiftStatus3 = new JoinCouponGiftStatus("InOperation", 2, 2);
        InOperation = joinCouponGiftStatus3;
        JoinCouponGiftStatus[] joinCouponGiftStatusArr = {joinCouponGiftStatus, joinCouponGiftStatus2, joinCouponGiftStatus3};
        $VALUES = joinCouponGiftStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(joinCouponGiftStatusArr);
    }

    public static JoinCouponGiftStatus valueOf(String str) {
        return (JoinCouponGiftStatus) Enum.valueOf(JoinCouponGiftStatus.class, str);
    }

    public JoinCouponGiftStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
