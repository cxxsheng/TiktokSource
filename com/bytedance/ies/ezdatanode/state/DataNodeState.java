package com.bytedance.ies.ezdatanode.state;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class DataNodeState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DataNodeState[] $VALUES;
    public static final DataNodeState FINISHED;
    public static final DataNodeState IDLE;
    public static final DataNodeState LOADING;
    public static final DataNodeState PAUSED;

    public static EnumEntries<DataNodeState> getEntries() {
        return $ENTRIES;
    }

    public static DataNodeState[] values() {
        return (DataNodeState[]) $VALUES.clone();
    }

    static {
        DataNodeState dataNodeState = new DataNodeState("IDLE", 0);
        IDLE = dataNodeState;
        DataNodeState dataNodeState2 = new DataNodeState("LOADING", 1);
        LOADING = dataNodeState2;
        DataNodeState dataNodeState3 = new DataNodeState("PAUSED", 2);
        PAUSED = dataNodeState3;
        DataNodeState dataNodeState4 = new DataNodeState("FINISHED", 3);
        FINISHED = dataNodeState4;
        DataNodeState[] dataNodeStateArr = {dataNodeState, dataNodeState2, dataNodeState3, dataNodeState4};
        $VALUES = dataNodeStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dataNodeStateArr);
    }

    public static DataNodeState valueOf(String str) {
        return (DataNodeState) Enum.valueOf(DataNodeState.class, str);
    }

    public DataNodeState(String str, int i) {
    }
}
