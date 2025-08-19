package com.bytedance.android.window.shop.widget;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FallbackStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FallbackStrategy[] $VALUES;
    public static final FallbackStrategy REMOVE;
    public static final FallbackStrategy REPLACE;

    public static EnumEntries<FallbackStrategy> getEntries() {
        return $ENTRIES;
    }

    public static FallbackStrategy[] values() {
        return (FallbackStrategy[]) $VALUES.clone();
    }

    static {
        FallbackStrategy fallbackStrategy = new FallbackStrategy("REPLACE", 0);
        REPLACE = fallbackStrategy;
        FallbackStrategy fallbackStrategy2 = new FallbackStrategy("REMOVE", 1);
        REMOVE = fallbackStrategy2;
        FallbackStrategy[] fallbackStrategyArr = {fallbackStrategy, fallbackStrategy2};
        $VALUES = fallbackStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fallbackStrategyArr);
    }

    public static FallbackStrategy valueOf(String str) {
        return (FallbackStrategy) Enum.valueOf(FallbackStrategy.class, str);
    }

    public FallbackStrategy(String str, int i) {
    }
}
