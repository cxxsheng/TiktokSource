package com.bytedance.ug.sdk.luckybird.atomicservice;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LuckyVideoPlayState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LuckyVideoPlayState[] $VALUES;
    public static final LuckyVideoPlayState COMPLETED;
    public static final LuckyVideoPlayState IDLE;
    public static final LuckyVideoPlayState PAUSED;
    public static final LuckyVideoPlayState PLAYING;

    public static EnumEntries<LuckyVideoPlayState> getEntries() {
        return $ENTRIES;
    }

    public static LuckyVideoPlayState[] values() {
        return (LuckyVideoPlayState[]) $VALUES.clone();
    }

    static {
        LuckyVideoPlayState luckyVideoPlayState = new LuckyVideoPlayState("IDLE", 0);
        IDLE = luckyVideoPlayState;
        LuckyVideoPlayState luckyVideoPlayState2 = new LuckyVideoPlayState("PLAYING", 1);
        PLAYING = luckyVideoPlayState2;
        LuckyVideoPlayState luckyVideoPlayState3 = new LuckyVideoPlayState("PAUSED", 2);
        PAUSED = luckyVideoPlayState3;
        LuckyVideoPlayState luckyVideoPlayState4 = new LuckyVideoPlayState("COMPLETED", 3);
        COMPLETED = luckyVideoPlayState4;
        LuckyVideoPlayState[] luckyVideoPlayStateArr = {luckyVideoPlayState, luckyVideoPlayState2, luckyVideoPlayState3, luckyVideoPlayState4};
        $VALUES = luckyVideoPlayStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(luckyVideoPlayStateArr);
    }

    public static LuckyVideoPlayState valueOf(String str) {
        return (LuckyVideoPlayState) Enum.valueOf(LuckyVideoPlayState.class, str);
    }

    public LuckyVideoPlayState(String str, int i) {
    }
}
