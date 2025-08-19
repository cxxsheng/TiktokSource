package com.ss.android.ugc.aweme.live.shortvideo;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class ILiveShortVideoComponent$IOnlinePlayerState$MicState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ILiveShortVideoComponent$IOnlinePlayerState$MicState[] $VALUES;
    public static final ILiveShortVideoComponent$IOnlinePlayerState$MicState IDLE;
    public static final ILiveShortVideoComponent$IOnlinePlayerState$MicState SPEAKING;
    public static final ILiveShortVideoComponent$IOnlinePlayerState$MicState TURNED_OFF;

    public static EnumEntries<ILiveShortVideoComponent$IOnlinePlayerState$MicState> getEntries() {
        return $ENTRIES;
    }

    public static ILiveShortVideoComponent$IOnlinePlayerState$MicState[] values() {
        return (ILiveShortVideoComponent$IOnlinePlayerState$MicState[]) $VALUES.clone();
    }

    static {
        ILiveShortVideoComponent$IOnlinePlayerState$MicState iLiveShortVideoComponent$IOnlinePlayerState$MicState = new ILiveShortVideoComponent$IOnlinePlayerState$MicState("SPEAKING", 0);
        SPEAKING = iLiveShortVideoComponent$IOnlinePlayerState$MicState;
        ILiveShortVideoComponent$IOnlinePlayerState$MicState iLiveShortVideoComponent$IOnlinePlayerState$MicState2 = new ILiveShortVideoComponent$IOnlinePlayerState$MicState("IDLE", 1);
        IDLE = iLiveShortVideoComponent$IOnlinePlayerState$MicState2;
        ILiveShortVideoComponent$IOnlinePlayerState$MicState iLiveShortVideoComponent$IOnlinePlayerState$MicState3 = new ILiveShortVideoComponent$IOnlinePlayerState$MicState("TURNED_OFF", 2);
        TURNED_OFF = iLiveShortVideoComponent$IOnlinePlayerState$MicState3;
        ILiveShortVideoComponent$IOnlinePlayerState$MicState[] iLiveShortVideoComponent$IOnlinePlayerState$MicStateArr = {iLiveShortVideoComponent$IOnlinePlayerState$MicState, iLiveShortVideoComponent$IOnlinePlayerState$MicState2, iLiveShortVideoComponent$IOnlinePlayerState$MicState3};
        $VALUES = iLiveShortVideoComponent$IOnlinePlayerState$MicStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iLiveShortVideoComponent$IOnlinePlayerState$MicStateArr);
    }

    public static ILiveShortVideoComponent$IOnlinePlayerState$MicState valueOf(String str) {
        return (ILiveShortVideoComponent$IOnlinePlayerState$MicState) Enum.valueOf(ILiveShortVideoComponent$IOnlinePlayerState$MicState.class, str);
    }

    public ILiveShortVideoComponent$IOnlinePlayerState$MicState(String str, int i) {
    }
}
