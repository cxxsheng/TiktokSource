package com.bytedance.ies.im.core.api.net;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes31.dex */
public final class NetworkState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NetworkState[] $VALUES;
    public static final NetworkState CONNECTED;
    public static final NetworkState DISCONNECTED;

    public static EnumEntries<NetworkState> getEntries() {
        return $ENTRIES;
    }

    public static NetworkState[] values() {
        return (NetworkState[]) $VALUES.clone();
    }

    static {
        NetworkState networkState = new NetworkState("CONNECTED", 0);
        CONNECTED = networkState;
        NetworkState networkState2 = new NetworkState("DISCONNECTED", 1);
        DISCONNECTED = networkState2;
        NetworkState[] networkStateArr = {networkState, networkState2};
        $VALUES = networkStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(networkStateArr);
    }

    public static NetworkState valueOf(String str) {
        return (NetworkState) Enum.valueOf(NetworkState.class, str);
    }

    public NetworkState(String str, int i) {
    }
}
