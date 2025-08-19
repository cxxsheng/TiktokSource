package com.ss.ugc.android.editor.core.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class MonitorState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MonitorState[] $VALUES;
    public static final MonitorState ERROR;
    public static final MonitorState OK;

    public static EnumEntries<MonitorState> getEntries() {
        return $ENTRIES;
    }

    public static MonitorState[] values() {
        return (MonitorState[]) $VALUES.clone();
    }

    static {
        MonitorState monitorState = new MonitorState("OK", 0);
        OK = monitorState;
        MonitorState monitorState2 = new MonitorState("ERROR", 1);
        ERROR = monitorState2;
        MonitorState[] monitorStateArr = {monitorState, monitorState2};
        $VALUES = monitorStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(monitorStateArr);
    }

    public static MonitorState valueOf(String str) {
        return (MonitorState) Enum.valueOf(MonitorState.class, str);
    }

    public MonitorState(String str, int i) {
    }
}
