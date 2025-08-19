package com.ss.android.ugc.aweme.ad.insertionad;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes36.dex */
public final class AdVideoPlayerState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AdVideoPlayerState[] $VALUES;
    public static final AdVideoPlayerState NOT_INIT;
    public static final AdVideoPlayerState PLAY;
    public static final AdVideoPlayerState PLAY_BREAK;
    public static final AdVideoPlayerState PLAY_CONTINUE;
    public static final AdVideoPlayerState PLAY_FAILED;
    public static final AdVideoPlayerState PLAY_OVER;
    public static final AdVideoPlayerState PLAY_PAUSE;

    public static EnumEntries<AdVideoPlayerState> getEntries() {
        return $ENTRIES;
    }

    public static AdVideoPlayerState[] values() {
        return (AdVideoPlayerState[]) $VALUES.clone();
    }

    static {
        AdVideoPlayerState adVideoPlayerState = new AdVideoPlayerState("PLAY", 0);
        PLAY = adVideoPlayerState;
        AdVideoPlayerState adVideoPlayerState2 = new AdVideoPlayerState("PLAY_PAUSE", 1);
        PLAY_PAUSE = adVideoPlayerState2;
        AdVideoPlayerState adVideoPlayerState3 = new AdVideoPlayerState("PLAY_OVER", 2);
        PLAY_OVER = adVideoPlayerState3;
        AdVideoPlayerState adVideoPlayerState4 = new AdVideoPlayerState("PLAY_FAILED", 3);
        PLAY_FAILED = adVideoPlayerState4;
        AdVideoPlayerState adVideoPlayerState5 = new AdVideoPlayerState("PLAY_CONTINUE", 4);
        PLAY_CONTINUE = adVideoPlayerState5;
        AdVideoPlayerState adVideoPlayerState6 = new AdVideoPlayerState("PLAY_BREAK", 5);
        PLAY_BREAK = adVideoPlayerState6;
        AdVideoPlayerState adVideoPlayerState7 = new AdVideoPlayerState("NOT_INIT", 6);
        NOT_INIT = adVideoPlayerState7;
        AdVideoPlayerState[] adVideoPlayerStateArr = {adVideoPlayerState, adVideoPlayerState2, adVideoPlayerState3, adVideoPlayerState4, adVideoPlayerState5, adVideoPlayerState6, adVideoPlayerState7};
        $VALUES = adVideoPlayerStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(adVideoPlayerStateArr);
    }

    public static AdVideoPlayerState valueOf(String str) {
        return (AdVideoPlayerState) Enum.valueOf(AdVideoPlayerState.class, str);
    }

    public AdVideoPlayerState(String str, int i) {
    }
}
