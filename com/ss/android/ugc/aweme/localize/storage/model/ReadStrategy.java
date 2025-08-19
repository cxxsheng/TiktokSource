package com.ss.android.ugc.aweme.localize.storage.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes52.dex */
public final class ReadStrategy {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReadStrategy[] $VALUES;
    public static final ReadStrategy Default;
    public static final ReadStrategy ErrorIfNotSync;
    public static final ReadStrategy IgnoreSyncState;

    public static EnumEntries<ReadStrategy> getEntries() {
        return $ENTRIES;
    }

    public static ReadStrategy[] values() {
        return (ReadStrategy[]) $VALUES.clone();
    }

    static {
        ReadStrategy readStrategy = new ReadStrategy("Default", 0);
        Default = readStrategy;
        ReadStrategy readStrategy2 = new ReadStrategy("ErrorIfNotSync", 1);
        ErrorIfNotSync = readStrategy2;
        ReadStrategy readStrategy3 = new ReadStrategy("IgnoreSyncState", 2);
        IgnoreSyncState = readStrategy3;
        ReadStrategy[] readStrategyArr = {readStrategy, readStrategy2, readStrategy3};
        $VALUES = readStrategyArr;
        $ENTRIES = EnumEntriesKt.enumEntries(readStrategyArr);
    }

    public static ReadStrategy valueOf(String str) {
        return (ReadStrategy) Enum.valueOf(ReadStrategy.class, str);
    }

    public ReadStrategy(String str, int i) {
    }
}
