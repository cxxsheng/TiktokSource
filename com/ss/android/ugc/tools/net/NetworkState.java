package com.ss.android.ugc.tools.net;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class NetworkState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NetworkState[] $VALUES;
    public static final NetworkState AVAILABLE;
    public static final NetworkState FAKE;
    public static final NetworkState NOT_AVAILABLE;
    public static final NetworkState UNKNOWN;

    public static EnumEntries<NetworkState> getEntries() {
        return $ENTRIES;
    }

    public static NetworkState[] values() {
        return (NetworkState[]) $VALUES.clone();
    }

    static {
        NetworkState networkState = new NetworkState("UNKNOWN", 0);
        UNKNOWN = networkState;
        NetworkState networkState2 = new NetworkState("AVAILABLE", 1);
        AVAILABLE = networkState2;
        NetworkState networkState3 = new NetworkState("NOT_AVAILABLE", 2);
        NOT_AVAILABLE = networkState3;
        NetworkState networkState4 = new NetworkState("FAKE", 3);
        FAKE = networkState4;
        NetworkState[] networkStateArr = {networkState, networkState2, networkState3, networkState4};
        $VALUES = networkStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(networkStateArr);
    }

    public static NetworkState valueOf(String str) {
        return (NetworkState) Enum.valueOf(NetworkState.class, str);
    }

    public NetworkState(String str, int i) {
    }
}
