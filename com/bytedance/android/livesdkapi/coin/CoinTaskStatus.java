package com.bytedance.android.livesdkapi.coin;

import X.C279190AqA;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class CoinTaskStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CoinTaskStatus[] $VALUES;
    public static final C279190AqA Companion;
    public static final CoinTaskStatus GIFT_DAILY;
    public static final CoinTaskStatus GIFT_FIRST;
    public static final CoinTaskStatus UNKNOWN;
    public static final CoinTaskStatus WATCH_DAILY;
    public static final CoinTaskStatus WATCH_FIRST;
    public final String logName;

    public static EnumEntries<CoinTaskStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getLogName() {
        return this.logName;
    }

    public static CoinTaskStatus[] values() {
        return (CoinTaskStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0AqA] */
    static {
        CoinTaskStatus coinTaskStatus = new CoinTaskStatus("UNKNOWN", 0, "unknown");
        UNKNOWN = coinTaskStatus;
        CoinTaskStatus coinTaskStatus2 = new CoinTaskStatus("WATCH_FIRST", 1, "duration_chest_first");
        WATCH_FIRST = coinTaskStatus2;
        CoinTaskStatus coinTaskStatus3 = new CoinTaskStatus("WATCH_DAILY", 2, "duration_chest_everyday");
        WATCH_DAILY = coinTaskStatus3;
        CoinTaskStatus coinTaskStatus4 = new CoinTaskStatus("GIFT_FIRST", 3, "send_gift_first");
        GIFT_FIRST = coinTaskStatus4;
        CoinTaskStatus coinTaskStatus5 = new CoinTaskStatus("GIFT_DAILY", 4, "send_gift_everyday");
        GIFT_DAILY = coinTaskStatus5;
        CoinTaskStatus[] coinTaskStatusArr = {coinTaskStatus, coinTaskStatus2, coinTaskStatus3, coinTaskStatus4, coinTaskStatus5};
        $VALUES = coinTaskStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(coinTaskStatusArr);
        Companion = new Object() { // from class: X.0AqA
        };
    }

    public static CoinTaskStatus valueOf(String str) {
        return (CoinTaskStatus) Enum.valueOf(CoinTaskStatus.class, str);
    }

    public CoinTaskStatus(String str, int i, String str2) {
        this.logName = str2;
    }
}
