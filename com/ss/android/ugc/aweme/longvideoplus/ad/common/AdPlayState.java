package com.ss.android.ugc.aweme.longvideoplus.ad.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class AdPlayState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AdPlayState[] $VALUES;
    public static final AdPlayState NOT_INIT;
    public static final AdPlayState PLAY;
    public static final AdPlayState PLAY_BREAK;
    public static final AdPlayState PLAY_CONTINUE;
    public static final AdPlayState PLAY_FAILED;
    public static final AdPlayState PLAY_OVER;
    public static final AdPlayState PLAY_PAUSE;

    public static EnumEntries<AdPlayState> getEntries() {
        return $ENTRIES;
    }

    public static AdPlayState[] values() {
        return (AdPlayState[]) $VALUES.clone();
    }

    static {
        AdPlayState adPlayState = new AdPlayState("PLAY", 0);
        PLAY = adPlayState;
        AdPlayState adPlayState2 = new AdPlayState("PLAY_PAUSE", 1);
        PLAY_PAUSE = adPlayState2;
        AdPlayState adPlayState3 = new AdPlayState("PLAY_OVER", 2);
        PLAY_OVER = adPlayState3;
        AdPlayState adPlayState4 = new AdPlayState("PLAY_FAILED", 3);
        PLAY_FAILED = adPlayState4;
        AdPlayState adPlayState5 = new AdPlayState("PLAY_CONTINUE", 4);
        PLAY_CONTINUE = adPlayState5;
        AdPlayState adPlayState6 = new AdPlayState("PLAY_BREAK", 5);
        PLAY_BREAK = adPlayState6;
        AdPlayState adPlayState7 = new AdPlayState("NOT_INIT", 6);
        NOT_INIT = adPlayState7;
        AdPlayState[] adPlayStateArr = {adPlayState, adPlayState2, adPlayState3, adPlayState4, adPlayState5, adPlayState6, adPlayState7};
        $VALUES = adPlayStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(adPlayStateArr);
    }

    public static AdPlayState valueOf(String str) {
        return (AdPlayState) Enum.valueOf(AdPlayState.class, str);
    }

    public AdPlayState(String str, int i) {
    }
}
