package com.bytedance.ies.ugc.aweme.hunter.component;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class LynxVideoState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LynxVideoState[] $VALUES;
    public static final LynxVideoState CREATE;
    public static final LynxVideoState DESTROY;
    public static final LynxVideoState INIT;
    public static final LynxVideoState PLAYING;
    public static final LynxVideoState READY;
    public static final LynxVideoState STOP;

    public static EnumEntries<LynxVideoState> getEntries() {
        return $ENTRIES;
    }

    public static LynxVideoState[] values() {
        return (LynxVideoState[]) $VALUES.clone();
    }

    static {
        LynxVideoState lynxVideoState = new LynxVideoState("INIT", 0);
        INIT = lynxVideoState;
        LynxVideoState lynxVideoState2 = new LynxVideoState("CREATE", 1);
        CREATE = lynxVideoState2;
        LynxVideoState lynxVideoState3 = new LynxVideoState("READY", 2);
        READY = lynxVideoState3;
        LynxVideoState lynxVideoState4 = new LynxVideoState("PLAYING", 3);
        PLAYING = lynxVideoState4;
        LynxVideoState lynxVideoState5 = new LynxVideoState("STOP", 4);
        STOP = lynxVideoState5;
        LynxVideoState lynxVideoState6 = new LynxVideoState("DESTROY", 5);
        DESTROY = lynxVideoState6;
        LynxVideoState[] lynxVideoStateArr = {lynxVideoState, lynxVideoState2, lynxVideoState3, lynxVideoState4, lynxVideoState5, lynxVideoState6};
        $VALUES = lynxVideoStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lynxVideoStateArr);
    }

    public static LynxVideoState valueOf(String str) {
        return (LynxVideoState) Enum.valueOf(LynxVideoState.class, str);
    }

    public LynxVideoState(String str, int i) {
    }
}
