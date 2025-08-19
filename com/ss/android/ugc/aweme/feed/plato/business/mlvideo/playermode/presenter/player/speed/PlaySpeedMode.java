package com.ss.android.ugc.aweme.feed.plato.business.mlvideo.playermode.presenter.player.speed;

import X.C2369361HiF;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes49.dex */
public final class PlaySpeedMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlaySpeedMode[] $VALUES;
    public static final C2369361HiF Companion;
    public static final PlaySpeedMode ONE;
    public static final PlaySpeedMode ONE_POINT_FIVE;
    public static final PlaySpeedMode ONE_POINT_TWO_FIVE;
    public static final PlaySpeedMode THREE;
    public static final PlaySpeedMode TWO;
    public static final PlaySpeedMode ZERO_POINT_FIVE;
    public static final PlaySpeedMode ZERO_POINT_SEVEN_FIVE;
    public final float speedValue;

    public static EnumEntries<PlaySpeedMode> getEntries() {
        return $ENTRIES;
    }

    public final float getSpeedValue() {
        return this.speedValue;
    }

    public static PlaySpeedMode[] values() {
        return (PlaySpeedMode[]) $VALUES.clone();
    }

    static {
        PlaySpeedMode playSpeedMode = new PlaySpeedMode("ZERO_POINT_FIVE", 0, 0.5f);
        ZERO_POINT_FIVE = playSpeedMode;
        PlaySpeedMode playSpeedMode2 = new PlaySpeedMode("ZERO_POINT_SEVEN_FIVE", 1, 0.75f);
        ZERO_POINT_SEVEN_FIVE = playSpeedMode2;
        PlaySpeedMode playSpeedMode3 = new PlaySpeedMode("ONE", 2, 1.0f);
        ONE = playSpeedMode3;
        PlaySpeedMode playSpeedMode4 = new PlaySpeedMode("ONE_POINT_TWO_FIVE", 3, 1.25f);
        ONE_POINT_TWO_FIVE = playSpeedMode4;
        PlaySpeedMode playSpeedMode5 = new PlaySpeedMode("ONE_POINT_FIVE", 4, 1.5f);
        ONE_POINT_FIVE = playSpeedMode5;
        PlaySpeedMode playSpeedMode6 = new PlaySpeedMode("TWO", 5, 2.0f);
        TWO = playSpeedMode6;
        PlaySpeedMode playSpeedMode7 = new PlaySpeedMode("THREE", 6, 3.0f);
        THREE = playSpeedMode7;
        PlaySpeedMode[] playSpeedModeArr = {playSpeedMode, playSpeedMode2, playSpeedMode3, playSpeedMode4, playSpeedMode5, playSpeedMode6, playSpeedMode7};
        $VALUES = playSpeedModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playSpeedModeArr);
        Companion = new C2369361HiF();
    }

    public static PlaySpeedMode valueOf(String str) {
        return (PlaySpeedMode) Enum.valueOf(PlaySpeedMode.class, str);
    }

    public PlaySpeedMode(String str, int i, float f) {
        this.speedValue = f;
    }
}
