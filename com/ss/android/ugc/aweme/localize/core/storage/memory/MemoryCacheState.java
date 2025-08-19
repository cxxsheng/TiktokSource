package com.ss.android.ugc.aweme.localize.core.storage.memory;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class MemoryCacheState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MemoryCacheState[] $VALUES;
    public static final MemoryCacheState Idle;
    public static final MemoryCacheState Incomplete;
    public static final MemoryCacheState Ready;
    public final String state;

    public static EnumEntries<MemoryCacheState> getEntries() {
        return $ENTRIES;
    }

    public final String getState() {
        return this.state;
    }

    public static MemoryCacheState[] values() {
        return (MemoryCacheState[]) $VALUES.clone();
    }

    static {
        MemoryCacheState memoryCacheState = new MemoryCacheState("Idle", 0, "idle");
        Idle = memoryCacheState;
        MemoryCacheState memoryCacheState2 = new MemoryCacheState("Incomplete", 1, "Incomplete");
        Incomplete = memoryCacheState2;
        MemoryCacheState memoryCacheState3 = new MemoryCacheState("Ready", 2, "ready");
        Ready = memoryCacheState3;
        MemoryCacheState[] memoryCacheStateArr = {memoryCacheState, memoryCacheState2, memoryCacheState3};
        $VALUES = memoryCacheStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(memoryCacheStateArr);
    }

    public static MemoryCacheState valueOf(String str) {
        return (MemoryCacheState) Enum.valueOf(MemoryCacheState.class, str);
    }

    public MemoryCacheState(String str, int i, String str2) {
        this.state = str2;
    }
}
