package com.bytedance.locallife.aweme.groupon.basicmodule.task.expression;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CheckFailStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CheckFailStrategy[] $VALUES;
    public static final CheckFailStrategy DISCARD;
    public static final CheckFailStrategy SKIP;

    public static EnumEntries<CheckFailStrategy> getEntries() {
        return $ENTRIES;
    }

    public static CheckFailStrategy[] values() {
        return (CheckFailStrategy[]) $VALUES.clone();
    }

    static {
        CheckFailStrategy checkFailStrategy = new CheckFailStrategy("SKIP", 0);
        SKIP = checkFailStrategy;
        CheckFailStrategy checkFailStrategy2 = new CheckFailStrategy("DISCARD", 1);
        DISCARD = checkFailStrategy2;
        CheckFailStrategy[] checkFailStrategyArr = {checkFailStrategy, checkFailStrategy2};
        $VALUES = checkFailStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(checkFailStrategyArr);
    }

    public static CheckFailStrategy valueOf(String str) {
        return (CheckFailStrategy) Enum.valueOf(CheckFailStrategy.class, str);
    }

    public CheckFailStrategy(String str, int i) {
    }
}
