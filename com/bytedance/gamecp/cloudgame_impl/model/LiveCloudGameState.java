package com.bytedance.gamecp.cloudgame_impl.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class LiveCloudGameState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveCloudGameState[] $VALUES;
    public static final LiveCloudGameState GAME_CLOSE;
    public static final LiveCloudGameState INIT;
    public static final LiveCloudGameState INITIALIZE;
    public static final LiveCloudGameState INIT_FAIL;
    public static final LiveCloudGameState START;
    public static final LiveCloudGameState START_FAIL;
    public static final LiveCloudGameState START_SUCCESS;

    public static EnumEntries<LiveCloudGameState> getEntries() {
        return $ENTRIES;
    }

    public static LiveCloudGameState[] values() {
        return (LiveCloudGameState[]) $VALUES.clone();
    }

    static {
        LiveCloudGameState liveCloudGameState = new LiveCloudGameState("INITIALIZE", 0);
        INITIALIZE = liveCloudGameState;
        LiveCloudGameState liveCloudGameState2 = new LiveCloudGameState("INIT", 1);
        INIT = liveCloudGameState2;
        LiveCloudGameState liveCloudGameState3 = new LiveCloudGameState("INIT_FAIL", 2);
        INIT_FAIL = liveCloudGameState3;
        LiveCloudGameState liveCloudGameState4 = new LiveCloudGameState("START", 3);
        START = liveCloudGameState4;
        LiveCloudGameState liveCloudGameState5 = new LiveCloudGameState("START_SUCCESS", 4);
        START_SUCCESS = liveCloudGameState5;
        LiveCloudGameState liveCloudGameState6 = new LiveCloudGameState("START_FAIL", 5);
        START_FAIL = liveCloudGameState6;
        LiveCloudGameState liveCloudGameState7 = new LiveCloudGameState("GAME_CLOSE", 6);
        GAME_CLOSE = liveCloudGameState7;
        LiveCloudGameState[] liveCloudGameStateArr = {liveCloudGameState, liveCloudGameState2, liveCloudGameState3, liveCloudGameState4, liveCloudGameState5, liveCloudGameState6, liveCloudGameState7};
        $VALUES = liveCloudGameStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveCloudGameStateArr);
    }

    public static LiveCloudGameState valueOf(String str) {
        return (LiveCloudGameState) Enum.valueOf(LiveCloudGameState.class, str);
    }

    public LiveCloudGameState(String str, int i) {
    }
}
