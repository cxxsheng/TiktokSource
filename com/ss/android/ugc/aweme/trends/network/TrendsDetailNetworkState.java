package com.ss.android.ugc.aweme.trends.network;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class TrendsDetailNetworkState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TrendsDetailNetworkState[] $VALUES;
    public static final TrendsDetailNetworkState Error;
    public static final TrendsDetailNetworkState HasMore;
    public static final TrendsDetailNetworkState Initial;
    public static final TrendsDetailNetworkState Loading;
    public static final TrendsDetailNetworkState NoMore;

    public static EnumEntries<TrendsDetailNetworkState> getEntries() {
        return $ENTRIES;
    }

    public static TrendsDetailNetworkState[] values() {
        return (TrendsDetailNetworkState[]) $VALUES.clone();
    }

    static {
        TrendsDetailNetworkState trendsDetailNetworkState = new TrendsDetailNetworkState("Initial", 0);
        Initial = trendsDetailNetworkState;
        TrendsDetailNetworkState trendsDetailNetworkState2 = new TrendsDetailNetworkState("Loading", 1);
        Loading = trendsDetailNetworkState2;
        TrendsDetailNetworkState trendsDetailNetworkState3 = new TrendsDetailNetworkState("Error", 2);
        Error = trendsDetailNetworkState3;
        TrendsDetailNetworkState trendsDetailNetworkState4 = new TrendsDetailNetworkState("HasMore", 3);
        HasMore = trendsDetailNetworkState4;
        TrendsDetailNetworkState trendsDetailNetworkState5 = new TrendsDetailNetworkState("NoMore", 4);
        NoMore = trendsDetailNetworkState5;
        TrendsDetailNetworkState[] trendsDetailNetworkStateArr = {trendsDetailNetworkState, trendsDetailNetworkState2, trendsDetailNetworkState3, trendsDetailNetworkState4, trendsDetailNetworkState5};
        $VALUES = trendsDetailNetworkStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(trendsDetailNetworkStateArr);
    }

    public static TrendsDetailNetworkState valueOf(String str) {
        return (TrendsDetailNetworkState) Enum.valueOf(TrendsDetailNetworkState.class, str);
    }

    public TrendsDetailNetworkState(String str, int i) {
    }
}
