package com.bytedance.locallife.aweme.groupon.struct;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class RSState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RSState[] $VALUES;
    public static final RSState IDLE;
    public static final RSState JUMP_FINISH;
    public static final RSState PRE_OPEN;
    public static final RSState PRE_OPEN_SUBPAGE;
    public static final RSState ROUTE_INTERCEPT;
    public static final RSState ROUTE_START;
    public static final RSState SUBPAGE_CALLBACK;
    public static final RSState SUBPAGE_CALLBACK_OPEN;
    public static final RSState SUBPAGE_FMP_END;
    public static final RSState SUBPAGE_JUMP_TASK;
    public static final RSState SUBPAGE_JUMP_TASK_START;
    public static final RSState SUBPAGE_OPEN_ERROR;

    public static EnumEntries<RSState> getEntries() {
        return $ENTRIES;
    }

    public static RSState[] values() {
        return (RSState[]) $VALUES.clone();
    }

    static {
        RSState rSState = new RSState("IDLE", 0);
        IDLE = rSState;
        RSState rSState2 = new RSState("ROUTE_START", 1);
        ROUTE_START = rSState2;
        RSState rSState3 = new RSState("ROUTE_INTERCEPT", 2);
        ROUTE_INTERCEPT = rSState3;
        RSState rSState4 = new RSState("PRE_OPEN", 3);
        PRE_OPEN = rSState4;
        RSState rSState5 = new RSState("PRE_OPEN_SUBPAGE", 4);
        PRE_OPEN_SUBPAGE = rSState5;
        RSState rSState6 = new RSState("SUBPAGE_FMP_END", 5);
        SUBPAGE_FMP_END = rSState6;
        RSState rSState7 = new RSState("SUBPAGE_JUMP_TASK_START", 6);
        SUBPAGE_JUMP_TASK_START = rSState7;
        RSState rSState8 = new RSState("SUBPAGE_JUMP_TASK", 7);
        SUBPAGE_JUMP_TASK = rSState8;
        RSState rSState9 = new RSState("SUBPAGE_CALLBACK", 8);
        SUBPAGE_CALLBACK = rSState9;
        RSState rSState10 = new RSState("SUBPAGE_CALLBACK_OPEN", 9);
        SUBPAGE_CALLBACK_OPEN = rSState10;
        RSState rSState11 = new RSState("SUBPAGE_OPEN_ERROR", 10);
        SUBPAGE_OPEN_ERROR = rSState11;
        RSState rSState12 = new RSState("JUMP_FINISH", 11);
        JUMP_FINISH = rSState12;
        RSState[] rSStateArr = {rSState, rSState2, rSState3, rSState4, rSState5, rSState6, rSState7, rSState8, rSState9, rSState10, rSState11, rSState12};
        $VALUES = rSStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(rSStateArr);
    }

    public static RSState valueOf(String str) {
        return (RSState) Enum.valueOf(RSState.class, str);
    }

    public RSState(String str, int i) {
    }
}
