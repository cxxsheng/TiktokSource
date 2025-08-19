package com.ss.android.ugc.aweme.horizon.playcontrol;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class StrategyResult {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StrategyResult[] $VALUES;
    public static final StrategyResult Continue;
    public static final StrategyResult Error;
    public static final StrategyResult Finish;

    public static EnumEntries<StrategyResult> getEntries() {
        return $ENTRIES;
    }

    public static StrategyResult[] values() {
        return (StrategyResult[]) $VALUES.clone();
    }

    static {
        StrategyResult strategyResult = new StrategyResult("Continue", 0);
        Continue = strategyResult;
        StrategyResult strategyResult2 = new StrategyResult("Finish", 1);
        Finish = strategyResult2;
        StrategyResult strategyResult3 = new StrategyResult("Error", 2);
        Error = strategyResult3;
        StrategyResult[] strategyResultArr = {strategyResult, strategyResult2, strategyResult3};
        $VALUES = strategyResultArr;
        $ENTRIES = EnumEntriesKt.enumEntries(strategyResultArr);
    }

    public static StrategyResult valueOf(String str) {
        return (StrategyResult) Enum.valueOf(StrategyResult.class, str);
    }

    public StrategyResult(String str, int i) {
    }
}
