package com.ss.android.ugc.aweme.video.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PlayActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayActionType[] $VALUES;
    public static final PlayActionType CLICK;
    public static final PlayActionType COLD_START;
    public static final PlayActionType DOWN;
    public static final PlayActionType UP;

    public static EnumEntries<PlayActionType> getEntries() {
        return $ENTRIES;
    }

    public static PlayActionType[] values() {
        return (PlayActionType[]) $VALUES.clone();
    }

    static {
        PlayActionType playActionType = new PlayActionType("CLICK", 0);
        CLICK = playActionType;
        PlayActionType playActionType2 = new PlayActionType("UP", 1);
        UP = playActionType2;
        PlayActionType playActionType3 = new PlayActionType("DOWN", 2);
        DOWN = playActionType3;
        PlayActionType playActionType4 = new PlayActionType("COLD_START", 3);
        COLD_START = playActionType4;
        PlayActionType[] playActionTypeArr = {playActionType, playActionType2, playActionType3, playActionType4};
        $VALUES = playActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playActionTypeArr);
    }

    public static PlayActionType valueOf(String str) {
        return (PlayActionType) Enum.valueOf(PlayActionType.class, str);
    }

    public PlayActionType(String str, int i) {
    }
}
