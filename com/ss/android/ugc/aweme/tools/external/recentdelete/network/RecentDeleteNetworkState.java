package com.ss.android.ugc.aweme.tools.external.recentdelete.network;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class RecentDeleteNetworkState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RecentDeleteNetworkState[] $VALUES;
    public static final RecentDeleteNetworkState Error;
    public static final RecentDeleteNetworkState HasMore;
    public static final RecentDeleteNetworkState Initial;
    public static final RecentDeleteNetworkState Loading;
    public static final RecentDeleteNetworkState NoMore;

    public static EnumEntries<RecentDeleteNetworkState> getEntries() {
        return $ENTRIES;
    }

    public static RecentDeleteNetworkState[] values() {
        return (RecentDeleteNetworkState[]) $VALUES.clone();
    }

    static {
        RecentDeleteNetworkState recentDeleteNetworkState = new RecentDeleteNetworkState("Initial", 0);
        Initial = recentDeleteNetworkState;
        RecentDeleteNetworkState recentDeleteNetworkState2 = new RecentDeleteNetworkState("Loading", 1);
        Loading = recentDeleteNetworkState2;
        RecentDeleteNetworkState recentDeleteNetworkState3 = new RecentDeleteNetworkState("Error", 2);
        Error = recentDeleteNetworkState3;
        RecentDeleteNetworkState recentDeleteNetworkState4 = new RecentDeleteNetworkState("NoMore", 3);
        NoMore = recentDeleteNetworkState4;
        RecentDeleteNetworkState recentDeleteNetworkState5 = new RecentDeleteNetworkState("HasMore", 4);
        HasMore = recentDeleteNetworkState5;
        RecentDeleteNetworkState[] recentDeleteNetworkStateArr = {recentDeleteNetworkState, recentDeleteNetworkState2, recentDeleteNetworkState3, recentDeleteNetworkState4, recentDeleteNetworkState5};
        $VALUES = recentDeleteNetworkStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(recentDeleteNetworkStateArr);
    }

    public static RecentDeleteNetworkState valueOf(String str) {
        return (RecentDeleteNetworkState) Enum.valueOf(RecentDeleteNetworkState.class, str);
    }

    public RecentDeleteNetworkState(String str, int i) {
    }
}
