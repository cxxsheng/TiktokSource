package com.ss.android.ugc.aweme.comment.lottery;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class LotteryEventType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LotteryEventType[] $VALUES;
    public static final LotteryEventType LOTTERY_CLOSE;
    public static final LotteryEventType LOTTERY_CREATE;
    public static final LotteryEventType LOTTERY_JOIN;

    public static EnumEntries<LotteryEventType> getEntries() {
        return $ENTRIES;
    }

    public static LotteryEventType[] values() {
        return (LotteryEventType[]) $VALUES.clone();
    }

    static {
        LotteryEventType lotteryEventType = new LotteryEventType("LOTTERY_CREATE", 0);
        LOTTERY_CREATE = lotteryEventType;
        LotteryEventType lotteryEventType2 = new LotteryEventType("LOTTERY_JOIN", 1);
        LOTTERY_JOIN = lotteryEventType2;
        LotteryEventType lotteryEventType3 = new LotteryEventType("LOTTERY_CLOSE", 2);
        LOTTERY_CLOSE = lotteryEventType3;
        LotteryEventType[] lotteryEventTypeArr = {lotteryEventType, lotteryEventType2, lotteryEventType3};
        $VALUES = lotteryEventTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lotteryEventTypeArr);
    }

    public static LotteryEventType valueOf(String str) {
        return (LotteryEventType) Enum.valueOf(LotteryEventType.class, str);
    }

    public LotteryEventType(String str, int i) {
    }
}
