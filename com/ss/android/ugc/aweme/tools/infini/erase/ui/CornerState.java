package com.ss.android.ugc.aweme.tools.infini.erase.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CornerState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CornerState[] $VALUES;
    public static final CornerState IDLE;
    public static final CornerState NEAR_LEFT_CORNER;
    public static final CornerState NEAR_RIGHT_CORNER;

    public static EnumEntries<CornerState> getEntries() {
        return $ENTRIES;
    }

    public static CornerState[] values() {
        return (CornerState[]) $VALUES.clone();
    }

    static {
        CornerState cornerState = new CornerState("IDLE", 0);
        IDLE = cornerState;
        CornerState cornerState2 = new CornerState("NEAR_LEFT_CORNER", 1);
        NEAR_LEFT_CORNER = cornerState2;
        CornerState cornerState3 = new CornerState("NEAR_RIGHT_CORNER", 2);
        NEAR_RIGHT_CORNER = cornerState3;
        CornerState[] cornerStateArr = {cornerState, cornerState2, cornerState3};
        $VALUES = cornerStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(cornerStateArr);
    }

    public static CornerState valueOf(String str) {
        return (CornerState) Enum.valueOf(CornerState.class, str);
    }

    public CornerState(String str, int i) {
    }
}
