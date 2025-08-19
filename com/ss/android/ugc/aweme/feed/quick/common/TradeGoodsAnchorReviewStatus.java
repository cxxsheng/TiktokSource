package com.ss.android.ugc.aweme.feed.quick.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class TradeGoodsAnchorReviewStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TradeGoodsAnchorReviewStatus[] $VALUES;
    public static final TradeGoodsAnchorReviewStatus PASSED;
    public static final TradeGoodsAnchorReviewStatus REJECT;
    public static final TradeGoodsAnchorReviewStatus REVIEWING;
    public int STATUS;

    public static EnumEntries<TradeGoodsAnchorReviewStatus> getEntries() {
        return $ENTRIES;
    }

    public final int getSTATUS() {
        return this.STATUS;
    }

    public static TradeGoodsAnchorReviewStatus[] values() {
        return (TradeGoodsAnchorReviewStatus[]) $VALUES.clone();
    }

    static {
        TradeGoodsAnchorReviewStatus tradeGoodsAnchorReviewStatus = new TradeGoodsAnchorReviewStatus("REVIEWING", 0, 0);
        REVIEWING = tradeGoodsAnchorReviewStatus;
        TradeGoodsAnchorReviewStatus tradeGoodsAnchorReviewStatus2 = new TradeGoodsAnchorReviewStatus("PASSED", 1, 1);
        PASSED = tradeGoodsAnchorReviewStatus2;
        TradeGoodsAnchorReviewStatus tradeGoodsAnchorReviewStatus3 = new TradeGoodsAnchorReviewStatus("REJECT", 2, 2);
        REJECT = tradeGoodsAnchorReviewStatus3;
        TradeGoodsAnchorReviewStatus[] tradeGoodsAnchorReviewStatusArr = {tradeGoodsAnchorReviewStatus, tradeGoodsAnchorReviewStatus2, tradeGoodsAnchorReviewStatus3};
        $VALUES = tradeGoodsAnchorReviewStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tradeGoodsAnchorReviewStatusArr);
    }

    public final void setSTATUS(int i) {
        this.STATUS = i;
    }

    public static TradeGoodsAnchorReviewStatus valueOf(String str) {
        return (TradeGoodsAnchorReviewStatus) Enum.valueOf(TradeGoodsAnchorReviewStatus.class, str);
    }

    public TradeGoodsAnchorReviewStatus(String str, int i, int i2) {
        this.STATUS = i2;
    }
}
