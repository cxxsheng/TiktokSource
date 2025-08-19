package com.ss.android.ugc.aweme.playlet.cinema.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class PlayletCinemaRequestType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlayletCinemaRequestType[] $VALUES;
    public static final PlayletCinemaRequestType INIT;
    public static final PlayletCinemaRequestType LOADMORE;
    public static final PlayletCinemaRequestType PRELOAD;
    public static final PlayletCinemaRequestType REFRESH;
    public final int value;

    public static EnumEntries<PlayletCinemaRequestType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PlayletCinemaRequestType[] values() {
        return (PlayletCinemaRequestType[]) $VALUES.clone();
    }

    static {
        PlayletCinemaRequestType playletCinemaRequestType = new PlayletCinemaRequestType("PRELOAD", 0, 0);
        PRELOAD = playletCinemaRequestType;
        PlayletCinemaRequestType playletCinemaRequestType2 = new PlayletCinemaRequestType("INIT", 1, 0);
        INIT = playletCinemaRequestType2;
        PlayletCinemaRequestType playletCinemaRequestType3 = new PlayletCinemaRequestType("REFRESH", 2, 1);
        REFRESH = playletCinemaRequestType3;
        PlayletCinemaRequestType playletCinemaRequestType4 = new PlayletCinemaRequestType("LOADMORE", 3, 2);
        LOADMORE = playletCinemaRequestType4;
        PlayletCinemaRequestType[] playletCinemaRequestTypeArr = {playletCinemaRequestType, playletCinemaRequestType2, playletCinemaRequestType3, playletCinemaRequestType4};
        $VALUES = playletCinemaRequestTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playletCinemaRequestTypeArr);
    }

    public static PlayletCinemaRequestType valueOf(String str) {
        return (PlayletCinemaRequestType) Enum.valueOf(PlayletCinemaRequestType.class, str);
    }

    public PlayletCinemaRequestType(String str, int i, int i2) {
        this.value = i2;
    }
}
