package com.ss.android.ugc.aweme.entertainment.basement.apm;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ApmLifeState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ApmLifeState[] $VALUES;
    public static final ApmLifeState ON_CREATE;
    public static final ApmLifeState ON_DESTROY;
    public static final ApmLifeState ON_FRAGMENT_CREATE;
    public static final ApmLifeState ON_FRAGMENT_CREATE_VIEW;
    public static final ApmLifeState ON_FRAGMENT_DESTROY;
    public static final ApmLifeState ON_FRAGMENT_PAUSE;
    public static final ApmLifeState ON_FRAGMENT_RESUME;
    public static final ApmLifeState ON_FRAGMENT_STOP;
    public static final ApmLifeState ON_FRAGMENT_VIEW_CREATE;
    public static final ApmLifeState ON_PAUSE;
    public static final ApmLifeState ON_RESUME;
    public static final ApmLifeState ON_START;
    public static final ApmLifeState ON_STOP;

    public static EnumEntries<ApmLifeState> getEntries() {
        return $ENTRIES;
    }

    public static ApmLifeState[] values() {
        return (ApmLifeState[]) $VALUES.clone();
    }

    static {
        ApmLifeState apmLifeState = new ApmLifeState("ON_CREATE", 0);
        ON_CREATE = apmLifeState;
        ApmLifeState apmLifeState2 = new ApmLifeState("ON_START", 1);
        ON_START = apmLifeState2;
        ApmLifeState apmLifeState3 = new ApmLifeState("ON_RESUME", 2);
        ON_RESUME = apmLifeState3;
        ApmLifeState apmLifeState4 = new ApmLifeState("ON_PAUSE", 3);
        ON_PAUSE = apmLifeState4;
        ApmLifeState apmLifeState5 = new ApmLifeState("ON_STOP", 4);
        ON_STOP = apmLifeState5;
        ApmLifeState apmLifeState6 = new ApmLifeState("ON_DESTROY", 5);
        ON_DESTROY = apmLifeState6;
        ApmLifeState apmLifeState7 = new ApmLifeState("ON_FRAGMENT_CREATE", 6);
        ON_FRAGMENT_CREATE = apmLifeState7;
        ApmLifeState apmLifeState8 = new ApmLifeState("ON_FRAGMENT_CREATE_VIEW", 7);
        ON_FRAGMENT_CREATE_VIEW = apmLifeState8;
        ApmLifeState apmLifeState9 = new ApmLifeState("ON_FRAGMENT_VIEW_CREATE", 8);
        ON_FRAGMENT_VIEW_CREATE = apmLifeState9;
        ApmLifeState apmLifeState10 = new ApmLifeState("ON_FRAGMENT_RESUME", 9);
        ON_FRAGMENT_RESUME = apmLifeState10;
        ApmLifeState apmLifeState11 = new ApmLifeState("ON_FRAGMENT_PAUSE", 10);
        ON_FRAGMENT_PAUSE = apmLifeState11;
        ApmLifeState apmLifeState12 = new ApmLifeState("ON_FRAGMENT_STOP", 11);
        ON_FRAGMENT_STOP = apmLifeState12;
        ApmLifeState apmLifeState13 = new ApmLifeState("ON_FRAGMENT_DESTROY", 12);
        ON_FRAGMENT_DESTROY = apmLifeState13;
        ApmLifeState[] apmLifeStateArr = {apmLifeState, apmLifeState2, apmLifeState3, apmLifeState4, apmLifeState5, apmLifeState6, apmLifeState7, apmLifeState8, apmLifeState9, apmLifeState10, apmLifeState11, apmLifeState12, apmLifeState13};
        $VALUES = apmLifeStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(apmLifeStateArr);
    }

    public static ApmLifeState valueOf(String str) {
        return (ApmLifeState) Enum.valueOf(ApmLifeState.class, str);
    }

    public ApmLifeState(String str, int i) {
    }
}
