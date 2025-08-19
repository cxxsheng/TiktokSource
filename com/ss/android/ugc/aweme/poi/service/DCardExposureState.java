package com.ss.android.ugc.aweme.poi.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class DCardExposureState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DCardExposureState[] $VALUES;
    public static final DCardExposureState EXPOSED;
    public static final DCardExposureState NOT_EXPOSED;

    public static EnumEntries<DCardExposureState> getEntries() {
        return $ENTRIES;
    }

    public static DCardExposureState[] values() {
        return (DCardExposureState[]) $VALUES.clone();
    }

    static {
        DCardExposureState dCardExposureState = new DCardExposureState("NOT_EXPOSED", 0);
        NOT_EXPOSED = dCardExposureState;
        DCardExposureState dCardExposureState2 = new DCardExposureState("EXPOSED", 1);
        EXPOSED = dCardExposureState2;
        DCardExposureState[] dCardExposureStateArr = {dCardExposureState, dCardExposureState2};
        $VALUES = dCardExposureStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dCardExposureStateArr);
    }

    public static DCardExposureState valueOf(String str) {
        return (DCardExposureState) Enum.valueOf(DCardExposureState.class, str);
    }

    public DCardExposureState(String str, int i) {
    }
}
