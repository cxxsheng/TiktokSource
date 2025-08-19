package com.ss.android.ugc.aweme.network;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class NetworkInitState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NetworkInitState[] $VALUES;
    public static final NetworkInitState INIT_FAIL;
    public static final NetworkInitState INIT_START;
    public static final NetworkInitState INIT_SUCCESS;
    public static final NetworkInitState INIT_TTNET_END;
    public static final NetworkInitState INIT_TTNET_START;
    public static final NetworkInitState NOT_INIT;

    public static EnumEntries<NetworkInitState> getEntries() {
        return $ENTRIES;
    }

    public static NetworkInitState[] values() {
        return (NetworkInitState[]) $VALUES.clone();
    }

    static {
        NetworkInitState networkInitState = new NetworkInitState("NOT_INIT", 0);
        NOT_INIT = networkInitState;
        NetworkInitState networkInitState2 = new NetworkInitState("INIT_START", 1);
        INIT_START = networkInitState2;
        NetworkInitState networkInitState3 = new NetworkInitState("INIT_TTNET_START", 2);
        INIT_TTNET_START = networkInitState3;
        NetworkInitState networkInitState4 = new NetworkInitState("INIT_TTNET_END", 3);
        INIT_TTNET_END = networkInitState4;
        NetworkInitState networkInitState5 = new NetworkInitState("INIT_SUCCESS", 4);
        INIT_SUCCESS = networkInitState5;
        NetworkInitState networkInitState6 = new NetworkInitState("INIT_FAIL", 5);
        INIT_FAIL = networkInitState6;
        NetworkInitState[] networkInitStateArr = {networkInitState, networkInitState2, networkInitState3, networkInitState4, networkInitState5, networkInitState6};
        $VALUES = networkInitStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(networkInitStateArr);
    }

    public static NetworkInitState valueOf(String str) {
        return (NetworkInitState) Enum.valueOf(NetworkInitState.class, str);
    }

    public NetworkInitState(String str, int i) {
    }
}
