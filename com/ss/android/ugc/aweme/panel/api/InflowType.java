package com.ss.android.ugc.aweme.panel.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class InflowType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InflowType[] $VALUES;
    public static final InflowType MUSIC;
    public static final InflowType MUSIC_RELATED_DETAIL;
    public static final InflowType MUSIC_RELATED_FEED;
    public static final InflowType TRENDS;
    public final int type;

    public static EnumEntries<InflowType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static InflowType[] values() {
        return (InflowType[]) $VALUES.clone();
    }

    static {
        InflowType inflowType = new InflowType("MUSIC", 0, 1);
        MUSIC = inflowType;
        InflowType inflowType2 = new InflowType("TRENDS", 1, 2);
        TRENDS = inflowType2;
        InflowType inflowType3 = new InflowType("MUSIC_RELATED_DETAIL", 2, 1);
        MUSIC_RELATED_DETAIL = inflowType3;
        InflowType inflowType4 = new InflowType("MUSIC_RELATED_FEED", 3, 1);
        MUSIC_RELATED_FEED = inflowType4;
        InflowType[] inflowTypeArr = {inflowType, inflowType2, inflowType3, inflowType4};
        $VALUES = inflowTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(inflowTypeArr);
    }

    public static InflowType valueOf(String str) {
        return (InflowType) Enum.valueOf(InflowType.class, str);
    }

    public InflowType(String str, int i, int i2) {
        this.type = i2;
    }
}
