package com.ss.ugc.aweme.music;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class MusicType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MusicType[] $VALUES;
    public static final MusicType COMMERCIAL;
    public static final MusicType DEFAULT;
    public final int value;

    public static EnumEntries<MusicType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MusicType[] values() {
        return (MusicType[]) $VALUES.clone();
    }

    static {
        MusicType musicType = new MusicType("DEFAULT", 0, 0);
        DEFAULT = musicType;
        MusicType musicType2 = new MusicType("COMMERCIAL", 1, 1);
        COMMERCIAL = musicType2;
        MusicType[] musicTypeArr = {musicType, musicType2};
        $VALUES = musicTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(musicTypeArr);
    }

    public static MusicType valueOf(String str) {
        return (MusicType) Enum.valueOf(MusicType.class, str);
    }

    public MusicType(String str, int i, int i2) {
        this.value = i2;
    }
}
