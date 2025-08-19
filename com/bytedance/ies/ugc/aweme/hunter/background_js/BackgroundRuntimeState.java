package com.bytedance.ies.ugc.aweme.hunter.background_js;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class BackgroundRuntimeState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BackgroundRuntimeState[] $VALUES;
    public static final BackgroundRuntimeState DESTROY;
    public static final BackgroundRuntimeState ERROR;
    public static final BackgroundRuntimeState INIT;
    public static final BackgroundRuntimeState LOADING;
    public static final BackgroundRuntimeState SUCCESS;

    public static EnumEntries<BackgroundRuntimeState> getEntries() {
        return $ENTRIES;
    }

    public static BackgroundRuntimeState[] values() {
        return (BackgroundRuntimeState[]) $VALUES.clone();
    }

    static {
        BackgroundRuntimeState backgroundRuntimeState = new BackgroundRuntimeState("INIT", 0);
        INIT = backgroundRuntimeState;
        BackgroundRuntimeState backgroundRuntimeState2 = new BackgroundRuntimeState("LOADING", 1);
        LOADING = backgroundRuntimeState2;
        BackgroundRuntimeState backgroundRuntimeState3 = new BackgroundRuntimeState("SUCCESS", 2);
        SUCCESS = backgroundRuntimeState3;
        BackgroundRuntimeState backgroundRuntimeState4 = new BackgroundRuntimeState("ERROR", 3);
        ERROR = backgroundRuntimeState4;
        BackgroundRuntimeState backgroundRuntimeState5 = new BackgroundRuntimeState("DESTROY", 4);
        DESTROY = backgroundRuntimeState5;
        BackgroundRuntimeState[] backgroundRuntimeStateArr = {backgroundRuntimeState, backgroundRuntimeState2, backgroundRuntimeState3, backgroundRuntimeState4, backgroundRuntimeState5};
        $VALUES = backgroundRuntimeStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(backgroundRuntimeStateArr);
    }

    public static BackgroundRuntimeState valueOf(String str) {
        return (BackgroundRuntimeState) Enum.valueOf(BackgroundRuntimeState.class, str);
    }

    public BackgroundRuntimeState(String str, int i) {
    }
}
