package com.ss.android.ugc.aweme.discover.mixfeed.components.video.viewmodel;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class PlayActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayActionType[] $VALUES;
    public static final PlayActionType AUTO_PLAY;
    public static final PlayActionType FORCE_PLAY;
    public static final PlayActionType MANUAL_PLAY;

    public static EnumEntries<PlayActionType> getEntries() {
        return $ENTRIES;
    }

    public static PlayActionType[] values() {
        return (PlayActionType[]) $VALUES.clone();
    }

    static {
        PlayActionType playActionType = new PlayActionType("AUTO_PLAY", 0);
        AUTO_PLAY = playActionType;
        PlayActionType playActionType2 = new PlayActionType("FORCE_PLAY", 1);
        FORCE_PLAY = playActionType2;
        PlayActionType playActionType3 = new PlayActionType("MANUAL_PLAY", 2);
        MANUAL_PLAY = playActionType3;
        PlayActionType[] playActionTypeArr = {playActionType, playActionType2, playActionType3};
        $VALUES = playActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playActionTypeArr);
    }

    public static PlayActionType valueOf(String str) {
        return (PlayActionType) Enum.valueOf(PlayActionType.class, str);
    }

    public PlayActionType(String str, int i) {
    }
}
