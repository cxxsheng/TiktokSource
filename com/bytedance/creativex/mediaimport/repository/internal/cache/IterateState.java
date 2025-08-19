package com.bytedance.creativex.mediaimport.repository.internal.cache;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class IterateState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IterateState[] $VALUES;
    public static final IterateState CACHE_IDLE;
    public static final IterateState CACHE_REQUESTING;
    public static final IterateState IDLE;
    public static final IterateState REQUESTING;

    public static EnumEntries<IterateState> getEntries() {
        return $ENTRIES;
    }

    public static IterateState[] values() {
        return (IterateState[]) $VALUES.clone();
    }

    static {
        IterateState iterateState = new IterateState("IDLE", 0);
        IDLE = iterateState;
        IterateState iterateState2 = new IterateState("CACHE_IDLE", 1);
        CACHE_IDLE = iterateState2;
        IterateState iterateState3 = new IterateState("REQUESTING", 2);
        REQUESTING = iterateState3;
        IterateState iterateState4 = new IterateState("CACHE_REQUESTING", 3);
        CACHE_REQUESTING = iterateState4;
        IterateState[] iterateStateArr = {iterateState, iterateState2, iterateState3, iterateState4};
        $VALUES = iterateStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iterateStateArr);
    }

    public static IterateState valueOf(String str) {
        return (IterateState) Enum.valueOf(IterateState.class, str);
    }

    public IterateState(String str, int i) {
    }
}
