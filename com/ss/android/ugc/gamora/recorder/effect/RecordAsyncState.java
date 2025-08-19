package com.ss.android.ugc.gamora.recorder.effect;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class RecordAsyncState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecordAsyncState[] $VALUES;
    public static final RecordAsyncState CLOSE;
    public static final RecordAsyncState OPEN;

    public static EnumEntries<RecordAsyncState> getEntries() {
        return $ENTRIES;
    }

    public static RecordAsyncState[] values() {
        return (RecordAsyncState[]) $VALUES.clone();
    }

    static {
        RecordAsyncState recordAsyncState = new RecordAsyncState("OPEN", 0);
        OPEN = recordAsyncState;
        RecordAsyncState recordAsyncState2 = new RecordAsyncState("CLOSE", 1);
        CLOSE = recordAsyncState2;
        RecordAsyncState[] recordAsyncStateArr = {recordAsyncState, recordAsyncState2};
        $VALUES = recordAsyncStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recordAsyncStateArr);
    }

    public static RecordAsyncState valueOf(String str) {
        return (RecordAsyncState) Enum.valueOf(RecordAsyncState.class, str);
    }

    public RecordAsyncState(String str, int i) {
    }
}
