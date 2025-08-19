package com.ss.android.ugc.aweme.listen.player;

import X.C1CVL;
import com.ss.android.ugc.aweme.R;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes43.dex */
public final class PlaySpeedMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlaySpeedMode[] $VALUES;
    public static final C1CVL Companion;
    public static final PlaySpeedMode ONE;
    public static final PlaySpeedMode ONE_POINT_FIVE;
    public static final PlaySpeedMode P100;
    public static final PlaySpeedMode P125;
    public static final PlaySpeedMode P150;
    public static final PlaySpeedMode P200;
    public static final PlaySpeedMode P300;
    public static final PlaySpeedMode P50;
    public static final PlaySpeedMode P75;
    public static final PlaySpeedMode TWO;
    public static final PlaySpeedMode ZERO_POINT_FIVE;
    public final int resId;
    public final float speedValue;
    public final String tips;

    public static EnumEntries<PlaySpeedMode> getEntries() {
        return $ENTRIES;
    }

    public final int getResId() {
        return this.resId;
    }

    public final float getSpeedValue() {
        return this.speedValue;
    }

    public final String getTips() {
        return this.tips;
    }

    public static PlaySpeedMode[] values() {
        return (PlaySpeedMode[]) $VALUES.clone();
    }

    static {
        PlaySpeedMode playSpeedMode = new PlaySpeedMode("ZERO_POINT_FIVE", 0, R.drawable.__res_0x7f082eee, 0.5f, "慢");
        ZERO_POINT_FIVE = playSpeedMode;
        PlaySpeedMode playSpeedMode2 = new PlaySpeedMode("ONE", 1, R.drawable.__res_0x7f082ee8, 1.0f, "正常");
        ONE = playSpeedMode2;
        PlaySpeedMode playSpeedMode3 = new PlaySpeedMode("ONE_POINT_FIVE", 2, R.drawable.__res_0x7f082eea, 1.5f, "稍快");
        ONE_POINT_FIVE = playSpeedMode3;
        PlaySpeedMode playSpeedMode4 = new PlaySpeedMode("TWO", 3, R.drawable.__res_0x7f082eeb, 2.0f, "快");
        TWO = playSpeedMode4;
        PlaySpeedMode playSpeedMode5 = new PlaySpeedMode("P50", 4, R.drawable.__res_0x7f082eee, 0.5f, "0.5x");
        P50 = playSpeedMode5;
        PlaySpeedMode playSpeedMode6 = new PlaySpeedMode("P75", 5, R.drawable.__res_0x7f082eef, 0.75f, "0.75x");
        P75 = playSpeedMode6;
        PlaySpeedMode playSpeedMode7 = new PlaySpeedMode("P100", 6, R.drawable.__res_0x7f082ee8, 1.0f, "1.0x");
        P100 = playSpeedMode7;
        PlaySpeedMode playSpeedMode8 = new PlaySpeedMode("P125", 7, R.drawable.__res_0x7f082ee9, 1.25f, "1.25x");
        P125 = playSpeedMode8;
        PlaySpeedMode playSpeedMode9 = new PlaySpeedMode("P150", 8, R.drawable.__res_0x7f082eea, 1.5f, "1.5x");
        P150 = playSpeedMode9;
        PlaySpeedMode playSpeedMode10 = new PlaySpeedMode("P200", 9, R.drawable.__res_0x7f082eeb, 2.0f, "2.0x");
        P200 = playSpeedMode10;
        PlaySpeedMode playSpeedMode11 = new PlaySpeedMode("P300", 10, R.drawable.__res_0x7f082eed, 3.0f, "3.0x");
        P300 = playSpeedMode11;
        PlaySpeedMode[] playSpeedModeArr = {playSpeedMode, playSpeedMode2, playSpeedMode3, playSpeedMode4, playSpeedMode5, playSpeedMode6, playSpeedMode7, playSpeedMode8, playSpeedMode9, playSpeedMode10, playSpeedMode11};
        $VALUES = playSpeedModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playSpeedModeArr);
        Companion = new C1CVL();
    }

    public static PlaySpeedMode valueOf(String str) {
        return (PlaySpeedMode) Enum.valueOf(PlaySpeedMode.class, str);
    }

    public PlaySpeedMode(String str, int i, int i2, float f, String str2) {
        this.speedValue = f;
        this.tips = str2;
        this.resId = i2;
    }
}
