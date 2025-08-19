package com.ss.android.ugc.campaign.api.coin.common.type;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CoinReplaceTaskStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CoinReplaceTaskStatus[] $VALUES;
    public static final CoinReplaceTaskStatus EXECUTING;
    public static final CoinReplaceTaskStatus FINISHED;
    public static final CoinReplaceTaskStatus UNDEFINED;

    public static EnumEntries<CoinReplaceTaskStatus> getEntries() {
        return $ENTRIES;
    }

    public static CoinReplaceTaskStatus[] values() {
        return (CoinReplaceTaskStatus[]) $VALUES.clone();
    }

    static {
        CoinReplaceTaskStatus coinReplaceTaskStatus = new CoinReplaceTaskStatus("UNDEFINED", 0);
        UNDEFINED = coinReplaceTaskStatus;
        CoinReplaceTaskStatus coinReplaceTaskStatus2 = new CoinReplaceTaskStatus("EXECUTING", 1);
        EXECUTING = coinReplaceTaskStatus2;
        CoinReplaceTaskStatus coinReplaceTaskStatus3 = new CoinReplaceTaskStatus("FINISHED", 2);
        FINISHED = coinReplaceTaskStatus3;
        CoinReplaceTaskStatus[] coinReplaceTaskStatusArr = {coinReplaceTaskStatus, coinReplaceTaskStatus2, coinReplaceTaskStatus3};
        $VALUES = coinReplaceTaskStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(coinReplaceTaskStatusArr);
    }

    public static CoinReplaceTaskStatus valueOf(String str) {
        return (CoinReplaceTaskStatus) Enum.valueOf(CoinReplaceTaskStatus.class, str);
    }

    public CoinReplaceTaskStatus(String str, int i) {
    }
}
