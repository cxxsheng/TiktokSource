package com.ss.android.ugc.aweme.container.common.fragment;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class C2StrategyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ C2StrategyType[] $VALUES;
    public static final C2StrategyType DUAL_NO_SEARCH;
    public static final C2StrategyType DUAL_WITH_SEARCH;
    public static final C2StrategyType FULL;
    public final int value;

    public static EnumEntries<C2StrategyType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static C2StrategyType[] values() {
        return (C2StrategyType[]) $VALUES.clone();
    }

    static {
        C2StrategyType c2StrategyType = new C2StrategyType("FULL", 0, 1);
        FULL = c2StrategyType;
        C2StrategyType c2StrategyType2 = new C2StrategyType("DUAL_NO_SEARCH", 1, 2);
        DUAL_NO_SEARCH = c2StrategyType2;
        C2StrategyType c2StrategyType3 = new C2StrategyType("DUAL_WITH_SEARCH", 2, 3);
        DUAL_WITH_SEARCH = c2StrategyType3;
        C2StrategyType[] c2StrategyTypeArr = {c2StrategyType, c2StrategyType2, c2StrategyType3};
        $VALUES = c2StrategyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(c2StrategyTypeArr);
    }

    public static C2StrategyType valueOf(String str) {
        return (C2StrategyType) Enum.valueOf(C2StrategyType.class, str);
    }

    public C2StrategyType(String str, int i, int i2) {
        this.value = i2;
    }
}
