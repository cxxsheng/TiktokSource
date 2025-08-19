package com.ss.ugc.android.editor.components.base.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes10.dex */
public final class MusicType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MusicType[] $VALUES;
    public static final MusicType EFFECT;
    public static final MusicType SONG;

    public static EnumEntries<MusicType> getEntries() {
        return $ENTRIES;
    }

    public static MusicType[] values() {
        return (MusicType[]) $VALUES.clone();
    }

    static {
        MusicType musicType = new MusicType("SONG", 0);
        SONG = musicType;
        MusicType musicType2 = new MusicType("EFFECT", 1);
        EFFECT = musicType2;
        MusicType[] musicTypeArr = {musicType, musicType2};
        $VALUES = musicTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(musicTypeArr);
    }

    public static MusicType valueOf(String str) {
        return (MusicType) Enum.valueOf(MusicType.class, str);
    }

    public MusicType(String str, int i) {
    }
}
