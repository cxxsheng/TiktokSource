package com.ss.android.ugc.aweme.localize.storage;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class LocalizeConflictStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LocalizeConflictStrategy[] $VALUES;
    public static final LocalizeConflictStrategy KeepOld;
    public static final LocalizeConflictStrategy Replace;

    public static EnumEntries<LocalizeConflictStrategy> getEntries() {
        return $ENTRIES;
    }

    public static LocalizeConflictStrategy[] values() {
        return (LocalizeConflictStrategy[]) $VALUES.clone();
    }

    static {
        LocalizeConflictStrategy localizeConflictStrategy = new LocalizeConflictStrategy("Replace", 0);
        Replace = localizeConflictStrategy;
        LocalizeConflictStrategy localizeConflictStrategy2 = new LocalizeConflictStrategy("KeepOld", 1);
        KeepOld = localizeConflictStrategy2;
        LocalizeConflictStrategy[] localizeConflictStrategyArr = {localizeConflictStrategy, localizeConflictStrategy2};
        $VALUES = localizeConflictStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(localizeConflictStrategyArr);
    }

    public static LocalizeConflictStrategy valueOf(String str) {
        return (LocalizeConflictStrategy) Enum.valueOf(LocalizeConflictStrategy.class, str);
    }

    public LocalizeConflictStrategy(String str, int i) {
    }
}
