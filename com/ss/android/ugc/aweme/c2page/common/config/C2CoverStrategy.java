package com.ss.android.ugc.aweme.c2page.common.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class C2CoverStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ C2CoverStrategy[] $VALUES;
    public static final C2CoverStrategy ADAPTION;
    public static final C2CoverStrategy DEFAULT;
    public static final C2CoverStrategy FIXED;

    public static EnumEntries<C2CoverStrategy> getEntries() {
        return $ENTRIES;
    }

    public static C2CoverStrategy[] values() {
        return (C2CoverStrategy[]) $VALUES.clone();
    }

    static {
        C2CoverStrategy c2CoverStrategy = new C2CoverStrategy("DEFAULT", 0);
        DEFAULT = c2CoverStrategy;
        C2CoverStrategy c2CoverStrategy2 = new C2CoverStrategy("ADAPTION", 1);
        ADAPTION = c2CoverStrategy2;
        C2CoverStrategy c2CoverStrategy3 = new C2CoverStrategy("FIXED", 2);
        FIXED = c2CoverStrategy3;
        C2CoverStrategy[] c2CoverStrategyArr = {c2CoverStrategy, c2CoverStrategy2, c2CoverStrategy3};
        $VALUES = c2CoverStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(c2CoverStrategyArr);
    }

    public static C2CoverStrategy valueOf(String str) {
        return (C2CoverStrategy) Enum.valueOf(C2CoverStrategy.class, str);
    }

    public C2CoverStrategy(String str, int i) {
    }
}
