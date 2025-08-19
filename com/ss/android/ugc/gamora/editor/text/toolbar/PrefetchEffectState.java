package com.ss.android.ugc.gamora.editor.text.toolbar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PrefetchEffectState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PrefetchEffectState[] $VALUES;
    public static final PrefetchEffectState Exist;
    public static final PrefetchEffectState Fail;
    public static final PrefetchEffectState Success;
    public final int state;

    public static EnumEntries<PrefetchEffectState> getEntries() {
        return $ENTRIES;
    }

    public final int getState() {
        return this.state;
    }

    public static PrefetchEffectState[] values() {
        return (PrefetchEffectState[]) $VALUES.clone();
    }

    static {
        PrefetchEffectState prefetchEffectState = new PrefetchEffectState("Success", 0, 1);
        Success = prefetchEffectState;
        PrefetchEffectState prefetchEffectState2 = new PrefetchEffectState("Fail", 1, 0);
        Fail = prefetchEffectState2;
        PrefetchEffectState prefetchEffectState3 = new PrefetchEffectState("Exist", 2, -1);
        Exist = prefetchEffectState3;
        PrefetchEffectState[] prefetchEffectStateArr = {prefetchEffectState, prefetchEffectState2, prefetchEffectState3};
        $VALUES = prefetchEffectStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(prefetchEffectStateArr);
    }

    public static PrefetchEffectState valueOf(String str) {
        return (PrefetchEffectState) Enum.valueOf(PrefetchEffectState.class, str);
    }

    public PrefetchEffectState(String str, int i, int i2) {
        this.state = i2;
    }
}
