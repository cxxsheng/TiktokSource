package com.ss.android.ugc.aweme.helper.ambient;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class PreLoadViewState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PreLoadViewState[] $VALUES;
    public static final PreLoadViewState BIND;
    public static final PreLoadViewState INITIALIZED;
    public static final PreLoadViewState PRELOADED;

    public static EnumEntries<PreLoadViewState> getEntries() {
        return $ENTRIES;
    }

    public static PreLoadViewState[] values() {
        return (PreLoadViewState[]) $VALUES.clone();
    }

    static {
        PreLoadViewState preLoadViewState = new PreLoadViewState("INITIALIZED", 0);
        INITIALIZED = preLoadViewState;
        PreLoadViewState preLoadViewState2 = new PreLoadViewState("PRELOADED", 1);
        PRELOADED = preLoadViewState2;
        PreLoadViewState preLoadViewState3 = new PreLoadViewState("BIND", 2);
        BIND = preLoadViewState3;
        PreLoadViewState[] preLoadViewStateArr = {preLoadViewState, preLoadViewState2, preLoadViewState3};
        $VALUES = preLoadViewStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(preLoadViewStateArr);
    }

    public static PreLoadViewState valueOf(String str) {
        return (PreLoadViewState) Enum.valueOf(PreLoadViewState.class, str);
    }

    public PreLoadViewState(String str, int i) {
    }
}
