package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class AlbumType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AlbumType[] $VALUES;
    public static final AlbumType AnnualMemories;
    public static final AlbumType Date;
    public static final AlbumType Face;
    public static final AlbumType Festival;
    public static final AlbumType MultiTimePeriod;
    public static final AlbumType NonresidentCity;
    public static final AlbumType NonresidentCountry;
    public static final AlbumType PastYearsMonth;
    public static final AlbumType PastYearsToday;
    public static final AlbumType PastYearsWeek;
    public static final AlbumType ScenicSpot;
    public static final AlbumType SpringFestival;
    public static final AlbumType TimePeriod;

    public static EnumEntries<AlbumType> getEntries() {
        return $ENTRIES;
    }

    public static AlbumType[] values() {
        return (AlbumType[]) $VALUES.clone();
    }

    static {
        AlbumType albumType = new AlbumType("PastYearsToday", 0);
        PastYearsToday = albumType;
        AlbumType albumType2 = new AlbumType("PastYearsWeek", 1);
        PastYearsWeek = albumType2;
        AlbumType albumType3 = new AlbumType("PastYearsMonth", 2);
        PastYearsMonth = albumType3;
        AlbumType albumType4 = new AlbumType("ScenicSpot", 3);
        ScenicSpot = albumType4;
        AlbumType albumType5 = new AlbumType("NonresidentCity", 4);
        NonresidentCity = albumType5;
        AlbumType albumType6 = new AlbumType("NonresidentCountry", 5);
        NonresidentCountry = albumType6;
        AlbumType albumType7 = new AlbumType("Festival", 6);
        Festival = albumType7;
        AlbumType albumType8 = new AlbumType("Date", 7);
        Date = albumType8;
        AlbumType albumType9 = new AlbumType("Face", 8);
        Face = albumType9;
        AlbumType albumType10 = new AlbumType("AnnualMemories", 9);
        AnnualMemories = albumType10;
        AlbumType albumType11 = new AlbumType("SpringFestival", 10);
        SpringFestival = albumType11;
        AlbumType albumType12 = new AlbumType("TimePeriod", 11);
        TimePeriod = albumType12;
        AlbumType albumType13 = new AlbumType("MultiTimePeriod", 12);
        MultiTimePeriod = albumType13;
        AlbumType[] albumTypeArr = {albumType, albumType2, albumType3, albumType4, albumType5, albumType6, albumType7, albumType8, albumType9, albumType10, albumType11, albumType12, albumType13};
        $VALUES = albumTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(albumTypeArr);
    }

    public static AlbumType valueOf(String str) {
        return (AlbumType) Enum.valueOf(AlbumType.class, str);
    }

    public AlbumType(String str, int i) {
    }
}
