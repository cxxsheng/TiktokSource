package com.bytedance.android.livesdk.livecommerce.livereplay.repository;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class NetState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NetState[] $VALUES;
    public static final NetState COUNT_EMPTY;
    public static final NetState ERROR;
    public static final NetState LOAD_MORE_ERROR;
    public static final NetState PAGE_SIZE_ERROR;
    public static final NetState PAGE_TIMESTAMP_EMPTY;
    public static final NetState REPLAY_CARDS_EMPTY;
    public static final NetState SUCCESS;

    public static EnumEntries<NetState> getEntries() {
        return $ENTRIES;
    }

    public static NetState[] values() {
        return (NetState[]) $VALUES.clone();
    }

    static {
        NetState netState = new NetState("SUCCESS", 0);
        SUCCESS = netState;
        NetState netState2 = new NetState("ERROR", 1);
        ERROR = netState2;
        NetState netState3 = new NetState("PAGE_TIMESTAMP_EMPTY", 2);
        PAGE_TIMESTAMP_EMPTY = netState3;
        NetState netState4 = new NetState("COUNT_EMPTY", 3);
        COUNT_EMPTY = netState4;
        NetState netState5 = new NetState("PAGE_SIZE_ERROR", 4);
        PAGE_SIZE_ERROR = netState5;
        NetState netState6 = new NetState("REPLAY_CARDS_EMPTY", 5);
        REPLAY_CARDS_EMPTY = netState6;
        NetState netState7 = new NetState("LOAD_MORE_ERROR", 6);
        LOAD_MORE_ERROR = netState7;
        NetState[] netStateArr = {netState, netState2, netState3, netState4, netState5, netState6, netState7};
        $VALUES = netStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(netStateArr);
    }

    public static NetState valueOf(String str) {
        return (NetState) Enum.valueOf(NetState.class, str);
    }

    public NetState(String str, int i) {
    }
}
