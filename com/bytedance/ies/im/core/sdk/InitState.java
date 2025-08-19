package com.bytedance.ies.im.core.sdk;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class InitState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InitState[] $VALUES;
    public static final InitState DEFAULT;
    public static final InitState INIT_END;
    public static final InitState INIT_START;

    public static EnumEntries<InitState> getEntries() {
        return $ENTRIES;
    }

    public static InitState[] values() {
        return (InitState[]) $VALUES.clone();
    }

    static {
        InitState initState = new InitState("DEFAULT", 0);
        DEFAULT = initState;
        InitState initState2 = new InitState("INIT_START", 1);
        INIT_START = initState2;
        InitState initState3 = new InitState("INIT_END", 2);
        INIT_END = initState3;
        InitState[] initStateArr = {initState, initState2, initState3};
        $VALUES = initStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(initStateArr);
    }

    public static InitState valueOf(String str) {
        return (InitState) Enum.valueOf(InitState.class, str);
    }

    public InitState(String str, int i) {
    }
}
