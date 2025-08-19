package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class MicState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MicState[] $VALUES;
    public static final MicState CLOSE;
    public static final MicState OPEN;
    public final int state;

    public static EnumEntries<MicState> getEntries() {
        return $ENTRIES;
    }

    public final int getState() {
        return this.state;
    }

    public static MicState[] values() {
        return (MicState[]) $VALUES.clone();
    }

    static {
        MicState micState = new MicState("OPEN", 0, 0);
        OPEN = micState;
        MicState micState2 = new MicState("CLOSE", 1, 1);
        CLOSE = micState2;
        MicState[] micStateArr = {micState, micState2};
        $VALUES = micStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(micStateArr);
    }

    public static MicState valueOf(String str) {
        return (MicState) Enum.valueOf(MicState.class, str);
    }

    public MicState(String str, int i, int i2) {
        this.state = i2;
    }
}
