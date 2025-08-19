package com.ss.android.ugc.aweme.pad_impl.channel.common.config;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class PadChannelCardDataType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PadChannelCardDataType[] $VALUES;
    public static final PadChannelCardDataType APPOINTMENT;
    public static final PadChannelCardDataType AWEME;
    public static final PadChannelCardDataType BANNER;
    public static final PadChannelCardDataType BANNER_LIVE_REPLAY;
    public static final PadChannelCardDataType CAMPAIGN;
    public static final PadChannelCardDataType EPISODE;
    public static final PadChannelCardDataType HIGH_LIGHT;
    public static final PadChannelCardDataType HISTORY;
    public static final PadChannelCardDataType LIVE_ROOM;
    public static final PadChannelCardDataType LONG_VIDEO;
    public static final PadChannelCardDataType MINI_GAME;
    public static final PadChannelCardDataType SERIES;
    public static final PadChannelCardDataType SKYLIGHT_GAME;
    public static final PadChannelCardDataType SKYLIGHT_LIVE;
    public static final PadChannelCardDataType TEEN_ALBUM;
    public static final PadChannelCardDataType USER;
    public static final PadChannelCardDataType VAJRA;
    public static final PadChannelCardDataType WEBCAST_LIVE_BANNER;
    public static final PadChannelCardDataType XIGUA;
    public final int value;

    public static EnumEntries<PadChannelCardDataType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static PadChannelCardDataType[] values() {
        return (PadChannelCardDataType[]) $VALUES.clone();
    }

    static {
        PadChannelCardDataType padChannelCardDataType = new PadChannelCardDataType("AWEME", 0, 1);
        AWEME = padChannelCardDataType;
        PadChannelCardDataType padChannelCardDataType2 = new PadChannelCardDataType("XIGUA", 1, 2);
        XIGUA = padChannelCardDataType2;
        PadChannelCardDataType padChannelCardDataType3 = new PadChannelCardDataType("CAMPAIGN", 2, 3);
        CAMPAIGN = padChannelCardDataType3;
        PadChannelCardDataType padChannelCardDataType4 = new PadChannelCardDataType("EPISODE", 3, 4);
        EPISODE = padChannelCardDataType4;
        PadChannelCardDataType padChannelCardDataType5 = new PadChannelCardDataType("SERIES", 4, 5);
        SERIES = padChannelCardDataType5;
        PadChannelCardDataType padChannelCardDataType6 = new PadChannelCardDataType("APPOINTMENT", 5, 6);
        APPOINTMENT = padChannelCardDataType6;
        PadChannelCardDataType padChannelCardDataType7 = new PadChannelCardDataType("BANNER", 6, 7);
        BANNER = padChannelCardDataType7;
        PadChannelCardDataType padChannelCardDataType8 = new PadChannelCardDataType("VAJRA", 7, 8);
        VAJRA = padChannelCardDataType8;
        PadChannelCardDataType padChannelCardDataType9 = new PadChannelCardDataType("LIVE_ROOM", 8, 9);
        LIVE_ROOM = padChannelCardDataType9;
        PadChannelCardDataType padChannelCardDataType10 = new PadChannelCardDataType("LONG_VIDEO", 9, 10);
        LONG_VIDEO = padChannelCardDataType10;
        PadChannelCardDataType padChannelCardDataType11 = new PadChannelCardDataType("HIGH_LIGHT", 10, 11);
        HIGH_LIGHT = padChannelCardDataType11;
        PadChannelCardDataType padChannelCardDataType12 = new PadChannelCardDataType("MINI_GAME", 11, 100);
        MINI_GAME = padChannelCardDataType12;
        PadChannelCardDataType padChannelCardDataType13 = new PadChannelCardDataType("HISTORY", 12, 201);
        HISTORY = padChannelCardDataType13;
        PadChannelCardDataType padChannelCardDataType14 = new PadChannelCardDataType("TEEN_ALBUM", 13, 202);
        TEEN_ALBUM = padChannelCardDataType14;
        PadChannelCardDataType padChannelCardDataType15 = new PadChannelCardDataType("WEBCAST_LIVE_BANNER", 14, 203);
        WEBCAST_LIVE_BANNER = padChannelCardDataType15;
        PadChannelCardDataType padChannelCardDataType16 = new PadChannelCardDataType("BANNER_LIVE_REPLAY", 15, 204);
        BANNER_LIVE_REPLAY = padChannelCardDataType16;
        PadChannelCardDataType padChannelCardDataType17 = new PadChannelCardDataType("SKYLIGHT_GAME", 16, 104);
        SKYLIGHT_GAME = padChannelCardDataType17;
        PadChannelCardDataType padChannelCardDataType18 = new PadChannelCardDataType("SKYLIGHT_LIVE", 17, 105);
        SKYLIGHT_LIVE = padChannelCardDataType18;
        PadChannelCardDataType padChannelCardDataType19 = new PadChannelCardDataType("USER", 18, 300);
        USER = padChannelCardDataType19;
        PadChannelCardDataType[] padChannelCardDataTypeArr = {padChannelCardDataType, padChannelCardDataType2, padChannelCardDataType3, padChannelCardDataType4, padChannelCardDataType5, padChannelCardDataType6, padChannelCardDataType7, padChannelCardDataType8, padChannelCardDataType9, padChannelCardDataType10, padChannelCardDataType11, padChannelCardDataType12, padChannelCardDataType13, padChannelCardDataType14, padChannelCardDataType15, padChannelCardDataType16, padChannelCardDataType17, padChannelCardDataType18, padChannelCardDataType19};
        $VALUES = padChannelCardDataTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(padChannelCardDataTypeArr);
    }

    public static PadChannelCardDataType valueOf(String str) {
        return (PadChannelCardDataType) Enum.valueOf(PadChannelCardDataType.class, str);
    }

    public PadChannelCardDataType(String str, int i, int i2) {
        this.value = i2;
    }
}
