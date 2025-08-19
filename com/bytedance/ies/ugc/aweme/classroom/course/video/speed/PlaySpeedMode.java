package com.bytedance.ies.ugc.aweme.classroom.course.video.speed;

import X.C842980WvN;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class PlaySpeedMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlaySpeedMode[] $VALUES;
    public static final C842980WvN Companion;
    public static final PlaySpeedMode ONE;
    public static final PlaySpeedMode ONE_POINT_FIVE;
    public static final PlaySpeedMode ONE_POINT_TWENTY_FIVE;
    public static final PlaySpeedMode THREE;
    public static final PlaySpeedMode TWO;
    public static final PlaySpeedMode ZERO_POINT_SEVENTY_FIVE;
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
        PlaySpeedMode playSpeedMode = new PlaySpeedMode("ZERO_POINT_SEVENTY_FIVE", 0, 0.75f);
        ZERO_POINT_SEVENTY_FIVE = playSpeedMode;
        PlaySpeedMode playSpeedMode2 = new PlaySpeedMode("ONE", 1, 1.0f);
        ONE = playSpeedMode2;
        PlaySpeedMode playSpeedMode3 = new PlaySpeedMode("ONE_POINT_TWENTY_FIVE", 2, 1.25f);
        ONE_POINT_TWENTY_FIVE = playSpeedMode3;
        PlaySpeedMode playSpeedMode4 = new PlaySpeedMode("ONE_POINT_FIVE", 3, 1.5f);
        ONE_POINT_FIVE = playSpeedMode4;
        PlaySpeedMode playSpeedMode5 = new PlaySpeedMode("TWO", 4, 2.0f);
        TWO = playSpeedMode5;
        PlaySpeedMode playSpeedMode6 = new PlaySpeedMode("THREE", 5, 3.0f);
        THREE = playSpeedMode6;
        PlaySpeedMode[] playSpeedModeArr = {playSpeedMode, playSpeedMode2, playSpeedMode3, playSpeedMode4, playSpeedMode5, playSpeedMode6};
        $VALUES = playSpeedModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playSpeedModeArr);
        Companion = new C842980WvN();
    }

    public static PlaySpeedMode valueOf(String str) {
        return (PlaySpeedMode) Enum.valueOf(PlaySpeedMode.class, str);
    }

    public PlaySpeedMode(String str, int i, float f) {
        this.speedValue = f;
    }
}
