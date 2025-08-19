package com.ss.android.ugc.aweme.playlet.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class SeriesMaterialType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeriesMaterialType[] $VALUES;
    public static final SeriesMaterialType AuthorClip;
    public static final SeriesMaterialType AuthorMain;
    public static final SeriesMaterialType PlatformHighlight_SingleEpisode;
    public static final SeriesMaterialType PlatformMerge_AllFree;
    public static final SeriesMaterialType PlatformMerge_Part;
    public final int value;

    public static EnumEntries<SeriesMaterialType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SeriesMaterialType[] values() {
        return (SeriesMaterialType[]) $VALUES.clone();
    }

    static {
        SeriesMaterialType seriesMaterialType = new SeriesMaterialType("AuthorMain", 0, 101);
        AuthorMain = seriesMaterialType;
        SeriesMaterialType seriesMaterialType2 = new SeriesMaterialType("AuthorClip", 1, 102);
        AuthorClip = seriesMaterialType2;
        SeriesMaterialType seriesMaterialType3 = new SeriesMaterialType("PlatformHighlight_SingleEpisode", 2, 201);
        PlatformHighlight_SingleEpisode = seriesMaterialType3;
        SeriesMaterialType seriesMaterialType4 = new SeriesMaterialType("PlatformMerge_AllFree", 3, 202);
        PlatformMerge_AllFree = seriesMaterialType4;
        SeriesMaterialType seriesMaterialType5 = new SeriesMaterialType("PlatformMerge_Part", 4, 203);
        PlatformMerge_Part = seriesMaterialType5;
        SeriesMaterialType[] seriesMaterialTypeArr = {seriesMaterialType, seriesMaterialType2, seriesMaterialType3, seriesMaterialType4, seriesMaterialType5};
        $VALUES = seriesMaterialTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(seriesMaterialTypeArr);
    }

    public static SeriesMaterialType valueOf(String str) {
        return (SeriesMaterialType) Enum.valueOf(SeriesMaterialType.class, str);
    }

    public SeriesMaterialType(String str, int i, int i2) {
        this.value = i2;
    }
}
