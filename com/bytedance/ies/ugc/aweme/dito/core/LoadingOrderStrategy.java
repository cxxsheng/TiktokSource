package com.bytedance.ies.ugc.aweme.dito.core;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LoadingOrderStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LoadingOrderStrategy[] $VALUES;
    public static final LoadingOrderStrategy BODYFIRST;
    public static final LoadingOrderStrategy BODYLAST;
    public static final LoadingOrderStrategy FOOTERBODYFIRST;

    public static EnumEntries<LoadingOrderStrategy> getEntries() {
        return $ENTRIES;
    }

    public static LoadingOrderStrategy[] values() {
        return (LoadingOrderStrategy[]) $VALUES.clone();
    }

    static {
        LoadingOrderStrategy loadingOrderStrategy = new LoadingOrderStrategy("BODYLAST", 0);
        BODYLAST = loadingOrderStrategy;
        LoadingOrderStrategy loadingOrderStrategy2 = new LoadingOrderStrategy("FOOTERBODYFIRST", 1);
        FOOTERBODYFIRST = loadingOrderStrategy2;
        LoadingOrderStrategy loadingOrderStrategy3 = new LoadingOrderStrategy("BODYFIRST", 2);
        BODYFIRST = loadingOrderStrategy3;
        LoadingOrderStrategy[] loadingOrderStrategyArr = {loadingOrderStrategy, loadingOrderStrategy2, loadingOrderStrategy3};
        $VALUES = loadingOrderStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(loadingOrderStrategyArr);
    }

    public static LoadingOrderStrategy valueOf(String str) {
        return (LoadingOrderStrategy) Enum.valueOf(LoadingOrderStrategy.class, str);
    }

    public LoadingOrderStrategy(String str, int i) {
    }
}
