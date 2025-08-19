package com.ss.android.ugc.aweme.trends.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class TrendsType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TrendsType[] $VALUES;
    public static final TrendsType FLASH;
    public static final TrendsType HOT;
    public static final TrendsType MUSIC;
    public static final TrendsType UGID;
    public final String typeName;

    public static EnumEntries<TrendsType> getEntries() {
        return $ENTRIES;
    }

    public final String getTypeName() {
        return this.typeName;
    }

    public static TrendsType[] values() {
        return (TrendsType[]) $VALUES.clone();
    }

    static {
        TrendsType trendsType = new TrendsType("HOT", 0, "hot");
        HOT = trendsType;
        TrendsType trendsType2 = new TrendsType("FLASH", 1, "ugc_flash");
        FLASH = trendsType2;
        TrendsType trendsType3 = new TrendsType("UGID", 2, "ugid");
        UGID = trendsType3;
        TrendsType trendsType4 = new TrendsType("MUSIC", 3, "music_id");
        MUSIC = trendsType4;
        TrendsType[] trendsTypeArr = {trendsType, trendsType2, trendsType3, trendsType4};
        $VALUES = trendsTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(trendsTypeArr);
    }

    public static TrendsType valueOf(String str) {
        return (TrendsType) Enum.valueOf(TrendsType.class, str);
    }

    public TrendsType(String str, int i, String str2) {
        this.typeName = str2;
    }
}
