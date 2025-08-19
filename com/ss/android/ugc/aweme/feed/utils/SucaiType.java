package com.ss.android.ugc.aweme.feed.utils;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class SucaiType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SucaiType[] $VALUES;
    public static final SucaiType TrendsMaterialSourceHot;
    public static final SucaiType TrendsMaterialSourceOperation;
    public static final SucaiType TrendsMaterialSourceVideo;
    public final int source;

    public static EnumEntries<SucaiType> getEntries() {
        return $ENTRIES;
    }

    public final int getSource() {
        return this.source;
    }

    public static SucaiType[] values() {
        return (SucaiType[]) $VALUES.clone();
    }

    static {
        SucaiType sucaiType = new SucaiType("TrendsMaterialSourceHot", 0, 1);
        TrendsMaterialSourceHot = sucaiType;
        SucaiType sucaiType2 = new SucaiType("TrendsMaterialSourceOperation", 1, 2);
        TrendsMaterialSourceOperation = sucaiType2;
        SucaiType sucaiType3 = new SucaiType("TrendsMaterialSourceVideo", 2, 3);
        TrendsMaterialSourceVideo = sucaiType3;
        SucaiType[] sucaiTypeArr = {sucaiType, sucaiType2, sucaiType3};
        $VALUES = sucaiTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sucaiTypeArr);
    }

    public static SucaiType valueOf(String str) {
        return (SucaiType) Enum.valueOf(SucaiType.class, str);
    }

    public SucaiType(String str, int i, int i2) {
        this.source = i2;
    }
}
