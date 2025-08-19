package com.ugc.android.clientai.lang.model.engine;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class EngineState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EngineState[] $VALUES;
    public static final EngineState ERROR;
    public static final EngineState INIT;
    public static final EngineState MODEL_LOADED;
    public static final EngineState MODEL_UNLOADED;
    public static final EngineState NOT_INIT;

    /* renamed from: int, reason: not valid java name */
    public int f92int;

    public static EnumEntries<EngineState> getEntries() {
        return $ENTRIES;
    }

    public final int getInt() {
        return this.f92int;
    }

    public static EngineState[] values() {
        return (EngineState[]) $VALUES.clone();
    }

    static {
        EngineState engineState = new EngineState("ERROR", 0, -1);
        ERROR = engineState;
        EngineState engineState2 = new EngineState("NOT_INIT", 1, 1);
        NOT_INIT = engineState2;
        EngineState engineState3 = new EngineState("INIT", 2, 2);
        INIT = engineState3;
        EngineState engineState4 = new EngineState("MODEL_LOADED", 3, 3);
        MODEL_LOADED = engineState4;
        EngineState engineState5 = new EngineState("MODEL_UNLOADED", 4, 4);
        MODEL_UNLOADED = engineState5;
        EngineState[] engineStateArr = {engineState, engineState2, engineState3, engineState4, engineState5};
        $VALUES = engineStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(engineStateArr);
    }

    public final void setInt(int i) {
        this.f92int = i;
    }

    public static EngineState valueOf(String str) {
        return (EngineState) Enum.valueOf(EngineState.class, str);
    }

    public EngineState(String str, int i, int i2) {
        this.f92int = i2;
    }
}
