package com.ss.android.ugc.aweme.playlet.tab;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PlayletTabRequestType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayletTabRequestType[] $VALUES;
    public static final PlayletTabRequestType INIT;
    public static final PlayletTabRequestType NORMAL;
    public static final PlayletTabRequestType PRELOAD;
    public static final PlayletTabRequestType REFRESH;
    public final int value;

    public static EnumEntries<PlayletTabRequestType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PlayletTabRequestType[] values() {
        return (PlayletTabRequestType[]) $VALUES.clone();
    }

    static {
        PlayletTabRequestType playletTabRequestType = new PlayletTabRequestType("NORMAL", 0, 0);
        NORMAL = playletTabRequestType;
        PlayletTabRequestType playletTabRequestType2 = new PlayletTabRequestType("INIT", 1, 0);
        INIT = playletTabRequestType2;
        PlayletTabRequestType playletTabRequestType3 = new PlayletTabRequestType("PRELOAD", 2, 1);
        PRELOAD = playletTabRequestType3;
        PlayletTabRequestType playletTabRequestType4 = new PlayletTabRequestType("REFRESH", 3, 2);
        REFRESH = playletTabRequestType4;
        PlayletTabRequestType[] playletTabRequestTypeArr = {playletTabRequestType, playletTabRequestType2, playletTabRequestType3, playletTabRequestType4};
        $VALUES = playletTabRequestTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playletTabRequestTypeArr);
    }

    public static PlayletTabRequestType valueOf(String str) {
        return (PlayletTabRequestType) Enum.valueOf(PlayletTabRequestType.class, str);
    }

    public PlayletTabRequestType(String str, int i, int i2) {
        this.value = i2;
    }
}
