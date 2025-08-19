package com.ss.android.ugc.aweme.familiar.feed.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class PlayMobType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayMobType[] $VALUES;
    public static final PlayMobType ACTIVE;
    public static final PlayMobType DRIVEN;
    public static final PlayMobType NONE;

    public static EnumEntries<PlayMobType> getEntries() {
        return $ENTRIES;
    }

    public static PlayMobType[] values() {
        return (PlayMobType[]) $VALUES.clone();
    }

    static {
        PlayMobType playMobType = new PlayMobType("NONE", 0);
        NONE = playMobType;
        PlayMobType playMobType2 = new PlayMobType("ACTIVE", 1);
        ACTIVE = playMobType2;
        PlayMobType playMobType3 = new PlayMobType("DRIVEN", 2);
        DRIVEN = playMobType3;
        PlayMobType[] playMobTypeArr = {playMobType, playMobType2, playMobType3};
        $VALUES = playMobTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playMobTypeArr);
    }

    public static PlayMobType valueOf(String str) {
        return (PlayMobType) Enum.valueOf(PlayMobType.class, str);
    }

    public PlayMobType(String str, int i) {
    }
}
