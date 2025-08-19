package com.ss.android.ugc.aweme.pad_impl.channel.common.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class PadChannelSectionHeaderType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PadChannelSectionHeaderType[] $VALUES;
    public static final PadChannelSectionHeaderType BUTTON;
    public static final PadChannelSectionHeaderType CHILD_AWEME_MORE;
    public static final PadChannelSectionHeaderType FILTER;
    public static final PadChannelSectionHeaderType LIMITED_TIME_FREE;
    public static final PadChannelSectionHeaderType MIX;
    public static final PadChannelSectionHeaderType MORE;
    public static final PadChannelSectionHeaderType NEW_YEAR_SHOW;
    public static final PadChannelSectionHeaderType NO;
    public static final PadChannelSectionHeaderType NORMAL;
    public static final PadChannelSectionHeaderType REFRESH;
    public final int value;

    public static EnumEntries<PadChannelSectionHeaderType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PadChannelSectionHeaderType[] values() {
        return (PadChannelSectionHeaderType[]) $VALUES.clone();
    }

    static {
        PadChannelSectionHeaderType padChannelSectionHeaderType = new PadChannelSectionHeaderType("NO", 0, 0);
        NO = padChannelSectionHeaderType;
        PadChannelSectionHeaderType padChannelSectionHeaderType2 = new PadChannelSectionHeaderType("NORMAL", 1, 1);
        NORMAL = padChannelSectionHeaderType2;
        PadChannelSectionHeaderType padChannelSectionHeaderType3 = new PadChannelSectionHeaderType("MIX", 2, 2);
        MIX = padChannelSectionHeaderType3;
        PadChannelSectionHeaderType padChannelSectionHeaderType4 = new PadChannelSectionHeaderType("REFRESH", 3, 3);
        REFRESH = padChannelSectionHeaderType4;
        PadChannelSectionHeaderType padChannelSectionHeaderType5 = new PadChannelSectionHeaderType("FILTER", 4, 5);
        FILTER = padChannelSectionHeaderType5;
        PadChannelSectionHeaderType padChannelSectionHeaderType6 = new PadChannelSectionHeaderType("NEW_YEAR_SHOW", 5, 6);
        NEW_YEAR_SHOW = padChannelSectionHeaderType6;
        PadChannelSectionHeaderType padChannelSectionHeaderType7 = new PadChannelSectionHeaderType("LIMITED_TIME_FREE", 6, 7);
        LIMITED_TIME_FREE = padChannelSectionHeaderType7;
        PadChannelSectionHeaderType padChannelSectionHeaderType8 = new PadChannelSectionHeaderType("BUTTON", 7, 8);
        BUTTON = padChannelSectionHeaderType8;
        PadChannelSectionHeaderType padChannelSectionHeaderType9 = new PadChannelSectionHeaderType("MORE", 8, 9);
        MORE = padChannelSectionHeaderType9;
        PadChannelSectionHeaderType padChannelSectionHeaderType10 = new PadChannelSectionHeaderType("CHILD_AWEME_MORE", 9, 10);
        CHILD_AWEME_MORE = padChannelSectionHeaderType10;
        PadChannelSectionHeaderType[] padChannelSectionHeaderTypeArr = {padChannelSectionHeaderType, padChannelSectionHeaderType2, padChannelSectionHeaderType3, padChannelSectionHeaderType4, padChannelSectionHeaderType5, padChannelSectionHeaderType6, padChannelSectionHeaderType7, padChannelSectionHeaderType8, padChannelSectionHeaderType9, padChannelSectionHeaderType10};
        $VALUES = padChannelSectionHeaderTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(padChannelSectionHeaderTypeArr);
    }

    public static PadChannelSectionHeaderType valueOf(String str) {
        return (PadChannelSectionHeaderType) Enum.valueOf(PadChannelSectionHeaderType.class, str);
    }

    public PadChannelSectionHeaderType(String str, int i, int i2) {
        this.value = i2;
    }
}
