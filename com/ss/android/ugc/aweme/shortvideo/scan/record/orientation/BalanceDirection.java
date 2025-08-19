package com.ss.android.ugc.aweme.shortvideo.scan.record.orientation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class BalanceDirection {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BalanceDirection[] $VALUES;
    public static final BalanceDirection BALANCE;
    public static final BalanceDirection UNBALANCE;

    public static EnumEntries<BalanceDirection> getEntries() {
        return $ENTRIES;
    }

    public static BalanceDirection[] values() {
        return (BalanceDirection[]) $VALUES.clone();
    }

    static {
        BalanceDirection balanceDirection = new BalanceDirection("BALANCE", 0);
        BALANCE = balanceDirection;
        BalanceDirection balanceDirection2 = new BalanceDirection("UNBALANCE", 1);
        UNBALANCE = balanceDirection2;
        BalanceDirection[] balanceDirectionArr = {balanceDirection, balanceDirection2};
        $VALUES = balanceDirectionArr;
        $ENTRIES = EnumEntriesKt.enumEntries(balanceDirectionArr);
    }

    public static BalanceDirection valueOf(String str) {
        return (BalanceDirection) Enum.valueOf(BalanceDirection.class, str);
    }

    public BalanceDirection(String str, int i) {
    }
}
