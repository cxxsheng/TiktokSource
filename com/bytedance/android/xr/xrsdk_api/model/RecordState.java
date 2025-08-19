package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class RecordState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecordState[] $VALUES;
    public static final RecordState IS_RECORDING;
    public static final RecordState UN_RECORD;
    public final int state;

    public static EnumEntries<RecordState> getEntries() {
        return $ENTRIES;
    }

    public final int getState() {
        return this.state;
    }

    public static RecordState[] values() {
        return (RecordState[]) $VALUES.clone();
    }

    static {
        RecordState recordState = new RecordState("UN_RECORD", 0, 0);
        UN_RECORD = recordState;
        RecordState recordState2 = new RecordState("IS_RECORDING", 1, 1);
        IS_RECORDING = recordState2;
        RecordState[] recordStateArr = {recordState, recordState2};
        $VALUES = recordStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recordStateArr);
    }

    public static RecordState valueOf(String str) {
        return (RecordState) Enum.valueOf(RecordState.class, str);
    }

    public RecordState(String str, int i, int i2) {
        this.state = i2;
    }
}
