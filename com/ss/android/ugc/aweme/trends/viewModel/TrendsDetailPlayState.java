package com.ss.android.ugc.aweme.trends.viewModel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class TrendsDetailPlayState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TrendsDetailPlayState[] $VALUES;
    public static final TrendsDetailPlayState INITIAL;
    public static final TrendsDetailPlayState PREPARED;
    public static final TrendsDetailPlayState START;
    public static final TrendsDetailPlayState STOP;

    public static EnumEntries<TrendsDetailPlayState> getEntries() {
        return $ENTRIES;
    }

    public static TrendsDetailPlayState[] values() {
        return (TrendsDetailPlayState[]) $VALUES.clone();
    }

    static {
        TrendsDetailPlayState trendsDetailPlayState = new TrendsDetailPlayState("INITIAL", 0);
        INITIAL = trendsDetailPlayState;
        TrendsDetailPlayState trendsDetailPlayState2 = new TrendsDetailPlayState("PREPARED", 1);
        PREPARED = trendsDetailPlayState2;
        TrendsDetailPlayState trendsDetailPlayState3 = new TrendsDetailPlayState("START", 2);
        START = trendsDetailPlayState3;
        TrendsDetailPlayState trendsDetailPlayState4 = new TrendsDetailPlayState("STOP", 3);
        STOP = trendsDetailPlayState4;
        TrendsDetailPlayState[] trendsDetailPlayStateArr = {trendsDetailPlayState, trendsDetailPlayState2, trendsDetailPlayState3, trendsDetailPlayState4};
        $VALUES = trendsDetailPlayStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(trendsDetailPlayStateArr);
    }

    public static TrendsDetailPlayState valueOf(String str) {
        return (TrendsDetailPlayState) Enum.valueOf(TrendsDetailPlayState.class, str);
    }

    public TrendsDetailPlayState(String str, int i) {
    }
}
