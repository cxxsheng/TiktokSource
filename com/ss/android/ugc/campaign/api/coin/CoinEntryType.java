package com.ss.android.ugc.campaign.api.coin;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class CoinEntryType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CoinEntryType[] $VALUES;
    public static final CoinEntryType INDEPENDENT_ICON;
    public static final CoinEntryType PENDANT;

    public static EnumEntries<CoinEntryType> getEntries() {
        return $ENTRIES;
    }

    public static CoinEntryType[] values() {
        return (CoinEntryType[]) $VALUES.clone();
    }

    static {
        CoinEntryType coinEntryType = new CoinEntryType("PENDANT", 0);
        PENDANT = coinEntryType;
        CoinEntryType coinEntryType2 = new CoinEntryType("INDEPENDENT_ICON", 1);
        INDEPENDENT_ICON = coinEntryType2;
        CoinEntryType[] coinEntryTypeArr = {coinEntryType, coinEntryType2};
        $VALUES = coinEntryTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(coinEntryTypeArr);
    }

    public static CoinEntryType valueOf(String str) {
        return (CoinEntryType) Enum.valueOf(CoinEntryType.class, str);
    }

    public CoinEntryType(String str, int i) {
    }
}
