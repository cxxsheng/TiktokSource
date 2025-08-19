package com.ss.android.ugc.aweme.closefriends.notes.bubble;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class StrategyID {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StrategyID[] $VALUES;
    public static final StrategyID COLOR_RING;
    public static final StrategyID UNKNOWN;
    public final int value;

    public static EnumEntries<StrategyID> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static StrategyID[] values() {
        return (StrategyID[]) $VALUES.clone();
    }

    static {
        StrategyID strategyID = new StrategyID("UNKNOWN", 0, 0);
        UNKNOWN = strategyID;
        StrategyID strategyID2 = new StrategyID("COLOR_RING", 1, 1);
        COLOR_RING = strategyID2;
        StrategyID[] strategyIDArr = {strategyID, strategyID2};
        $VALUES = strategyIDArr;
        $ENTRIES = EnumEntriesKt.enumEntries(strategyIDArr);
    }

    public static StrategyID valueOf(String str) {
        return (StrategyID) Enum.valueOf(StrategyID.class, str);
    }

    public StrategyID(String str, int i, int i2) {
        this.value = i2;
    }
}
