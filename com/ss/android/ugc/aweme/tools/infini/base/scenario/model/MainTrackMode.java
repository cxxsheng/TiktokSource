package com.ss.android.ugc.aweme.tools.infini.base.scenario.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class MainTrackMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MainTrackMode[] $VALUES;
    public static final MainTrackMode LIVE;
    public static final MainTrackMode LOOP;
    public static final MainTrackMode NORMAL;
    public static final MainTrackMode STATIC;
    public final int modeValue;

    public static EnumEntries<MainTrackMode> getEntries() {
        return $ENTRIES;
    }

    public final int getModeValue() {
        return this.modeValue;
    }

    public static MainTrackMode[] values() {
        return (MainTrackMode[]) $VALUES.clone();
    }

    public final boolean isLive() {
        if (this != LIVE && this != LOOP && this != STATIC) {
            return false;
        }
        return true;
    }

    static {
        MainTrackMode mainTrackMode = new MainTrackMode("NORMAL", 0, 0);
        NORMAL = mainTrackMode;
        MainTrackMode mainTrackMode2 = new MainTrackMode("LIVE", 1, 1);
        LIVE = mainTrackMode2;
        MainTrackMode mainTrackMode3 = new MainTrackMode("LOOP", 2, 2);
        LOOP = mainTrackMode3;
        MainTrackMode mainTrackMode4 = new MainTrackMode("STATIC", 3, 3);
        STATIC = mainTrackMode4;
        MainTrackMode[] mainTrackModeArr = {mainTrackMode, mainTrackMode2, mainTrackMode3, mainTrackMode4};
        $VALUES = mainTrackModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mainTrackModeArr);
    }

    public static MainTrackMode valueOf(String str) {
        return (MainTrackMode) Enum.valueOf(MainTrackMode.class, str);
    }

    public MainTrackMode(String str, int i, int i2) {
        this.modeValue = i2;
    }
}
