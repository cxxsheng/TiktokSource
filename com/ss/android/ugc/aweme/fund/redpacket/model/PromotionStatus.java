package com.ss.android.ugc.aweme.fund.redpacket.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class PromotionStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PromotionStatus[] $VALUES;
    public static final PromotionStatus PROMOTION_ALREADY;
    public static final PromotionStatus PROMOTION_DUE;
    public static final PromotionStatus PROMOTION_UNRECV;
    public final int value;

    public static EnumEntries<PromotionStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PromotionStatus[] values() {
        return (PromotionStatus[]) $VALUES.clone();
    }

    static {
        PromotionStatus promotionStatus = new PromotionStatus("PROMOTION_UNRECV", 0, 1);
        PROMOTION_UNRECV = promotionStatus;
        PromotionStatus promotionStatus2 = new PromotionStatus("PROMOTION_ALREADY", 1, 2);
        PROMOTION_ALREADY = promotionStatus2;
        PromotionStatus promotionStatus3 = new PromotionStatus("PROMOTION_DUE", 2, 3);
        PROMOTION_DUE = promotionStatus3;
        PromotionStatus[] promotionStatusArr = {promotionStatus, promotionStatus2, promotionStatus3};
        $VALUES = promotionStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(promotionStatusArr);
    }

    public static PromotionStatus valueOf(String str) {
        return (PromotionStatus) Enum.valueOf(PromotionStatus.class, str);
    }

    public PromotionStatus(String str, int i, int i2) {
        this.value = i2;
    }
}
