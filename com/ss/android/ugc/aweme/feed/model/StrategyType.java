package com.ss.android.ugc.aweme.feed.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class StrategyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StrategyType[] $VALUES;
    public static final StrategyType ASYNC_AD;
    public static final StrategyType CONTEXT_TARGET;
    public static final StrategyType NORMAL;
    public static final StrategyType SIMILAR_AD;
    public static final StrategyType SIMILAR_AD_GAP_N;
    public static final StrategyType SIMILAR_AD_GAP_O;
    public final int type;

    public static EnumEntries<StrategyType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static StrategyType[] values() {
        return (StrategyType[]) $VALUES.clone();
    }

    static {
        StrategyType strategyType = new StrategyType("NORMAL", 0, 0);
        NORMAL = strategyType;
        StrategyType strategyType2 = new StrategyType("CONTEXT_TARGET", 1, 1);
        CONTEXT_TARGET = strategyType2;
        StrategyType strategyType3 = new StrategyType("ASYNC_AD", 2, 2);
        ASYNC_AD = strategyType3;
        StrategyType strategyType4 = new StrategyType("SIMILAR_AD", 3, 3);
        SIMILAR_AD = strategyType4;
        StrategyType strategyType5 = new StrategyType("SIMILAR_AD_GAP_O", 4, 4);
        SIMILAR_AD_GAP_O = strategyType5;
        StrategyType strategyType6 = new StrategyType("SIMILAR_AD_GAP_N", 5, 5);
        SIMILAR_AD_GAP_N = strategyType6;
        StrategyType[] strategyTypeArr = {strategyType, strategyType2, strategyType3, strategyType4, strategyType5, strategyType6};
        $VALUES = strategyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(strategyTypeArr);
    }

    public static StrategyType valueOf(String str) {
        return (StrategyType) Enum.valueOf(StrategyType.class, str);
    }

    public StrategyType(String str, int i, int i2) {
        this.type = i2;
    }
}
