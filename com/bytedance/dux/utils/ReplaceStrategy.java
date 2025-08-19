package com.bytedance.dux.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class ReplaceStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReplaceStrategy[] $VALUES;
    public static final ReplaceStrategy ALL;
    public static final ReplaceStrategy DOUYIN_EMOJI;
    public static final ReplaceStrategy SYSTEM_EMOJI;
    public final int value;

    public static EnumEntries<ReplaceStrategy> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ReplaceStrategy[] values() {
        return (ReplaceStrategy[]) $VALUES.clone();
    }

    public final boolean replaceDouyinEmoji() {
        if (this != DOUYIN_EMOJI && this != ALL) {
            return false;
        }
        return true;
    }

    public final boolean replaceSystemEmoji() {
        if (this != SYSTEM_EMOJI && this != ALL) {
            return false;
        }
        return true;
    }

    static {
        ReplaceStrategy replaceStrategy = new ReplaceStrategy("SYSTEM_EMOJI", 0, 0);
        SYSTEM_EMOJI = replaceStrategy;
        ReplaceStrategy replaceStrategy2 = new ReplaceStrategy("DOUYIN_EMOJI", 1, 1);
        DOUYIN_EMOJI = replaceStrategy2;
        ReplaceStrategy replaceStrategy3 = new ReplaceStrategy("ALL", 2, 2);
        ALL = replaceStrategy3;
        ReplaceStrategy[] replaceStrategyArr = {replaceStrategy, replaceStrategy2, replaceStrategy3};
        $VALUES = replaceStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(replaceStrategyArr);
    }

    public static ReplaceStrategy valueOf(String str) {
        return (ReplaceStrategy) Enum.valueOf(ReplaceStrategy.class, str);
    }

    public ReplaceStrategy(String str, int i, int i2) {
        this.value = i2;
    }
}
