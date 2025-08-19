package com.ss.android.ugc.aweme.playlet.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PlayletDesktopSeriesType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayletDesktopSeriesType[] $VALUES;
    public static final PlayletDesktopSeriesType MINI_APP;
    public static final PlayletDesktopSeriesType NATIVE;
    public static final PlayletDesktopSeriesType NATIVE_HISTORY;
    public final int value;

    public static EnumEntries<PlayletDesktopSeriesType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PlayletDesktopSeriesType[] values() {
        return (PlayletDesktopSeriesType[]) $VALUES.clone();
    }

    static {
        PlayletDesktopSeriesType playletDesktopSeriesType = new PlayletDesktopSeriesType("NATIVE", 0, 0);
        NATIVE = playletDesktopSeriesType;
        PlayletDesktopSeriesType playletDesktopSeriesType2 = new PlayletDesktopSeriesType("MINI_APP", 1, 1);
        MINI_APP = playletDesktopSeriesType2;
        PlayletDesktopSeriesType playletDesktopSeriesType3 = new PlayletDesktopSeriesType("NATIVE_HISTORY", 2, 2);
        NATIVE_HISTORY = playletDesktopSeriesType3;
        PlayletDesktopSeriesType[] playletDesktopSeriesTypeArr = {playletDesktopSeriesType, playletDesktopSeriesType2, playletDesktopSeriesType3};
        $VALUES = playletDesktopSeriesTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playletDesktopSeriesTypeArr);
    }

    public static PlayletDesktopSeriesType valueOf(String str) {
        return (PlayletDesktopSeriesType) Enum.valueOf(PlayletDesktopSeriesType.class, str);
    }

    public PlayletDesktopSeriesType(String str, int i, int i2) {
        this.value = i2;
    }
}
