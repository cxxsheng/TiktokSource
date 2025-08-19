package com.ss.android.ugc.aweme.feed.anchor.framework.util.animation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class StrategyTypeEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StrategyTypeEnum[] $VALUES;
    public static final StrategyTypeEnum ManualControl;
    public static final StrategyTypeEnum NUll;
    public static final StrategyTypeEnum ShowAfterMilliSeconds;
    public static final StrategyTypeEnum ShowAfterWatchFullVideo;
    public final int value;

    public static EnumEntries<StrategyTypeEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static StrategyTypeEnum[] values() {
        return (StrategyTypeEnum[]) $VALUES.clone();
    }

    static {
        StrategyTypeEnum strategyTypeEnum = new StrategyTypeEnum("NUll", 0, 0);
        NUll = strategyTypeEnum;
        StrategyTypeEnum strategyTypeEnum2 = new StrategyTypeEnum("ShowAfterMilliSeconds", 1, 1);
        ShowAfterMilliSeconds = strategyTypeEnum2;
        StrategyTypeEnum strategyTypeEnum3 = new StrategyTypeEnum("ShowAfterWatchFullVideo", 2, 2);
        ShowAfterWatchFullVideo = strategyTypeEnum3;
        StrategyTypeEnum strategyTypeEnum4 = new StrategyTypeEnum("ManualControl", 3, 100);
        ManualControl = strategyTypeEnum4;
        StrategyTypeEnum[] strategyTypeEnumArr = {strategyTypeEnum, strategyTypeEnum2, strategyTypeEnum3, strategyTypeEnum4};
        $VALUES = strategyTypeEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(strategyTypeEnumArr);
    }

    public static StrategyTypeEnum valueOf(String str) {
        return (StrategyTypeEnum) Enum.valueOf(StrategyTypeEnum.class, str);
    }

    public StrategyTypeEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
