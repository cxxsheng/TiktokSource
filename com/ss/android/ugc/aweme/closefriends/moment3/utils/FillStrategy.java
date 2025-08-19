package com.ss.android.ugc.aweme.closefriends.moment3.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class FillStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FillStrategy[] $VALUES;
    public static final FillStrategy WITH_CONTENT;

    public static EnumEntries<FillStrategy> getEntries() {
        return $ENTRIES;
    }

    public static FillStrategy[] values() {
        return (FillStrategy[]) $VALUES.clone();
    }

    static {
        FillStrategy fillStrategy = new FillStrategy();
        WITH_CONTENT = fillStrategy;
        FillStrategy[] fillStrategyArr = {fillStrategy};
        $VALUES = fillStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(fillStrategyArr);
    }

    public static FillStrategy valueOf(String str) {
        return (FillStrategy) Enum.valueOf(FillStrategy.class, str);
    }
}
