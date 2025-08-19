package com.ss.android.ugc.aweme.pad_impl.channel.common.section;

import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class PadChannelSectionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PadChannelSectionType[] $VALUES;
    public static final PadChannelSectionType APPOINTMENT;
    public static final PadChannelSectionType BANNER;
    public static final PadChannelSectionType FEED;
    public static final PadChannelSectionType FILTER;
    public static final PadChannelSectionType GRID_FOUR_COLUMN;
    public static final PadChannelSectionType GRID_FOUR_SINGLE_LINE_COLUMN;
    public static final PadChannelSectionType GRID_MINI_GAME;
    public static final PadChannelSectionType GRID_NORMAL_SECTION;
    public static final PadChannelSectionType GRID_THREE_COLUMN;
    public static final PadChannelSectionType HIGHLIGHT_FEED;
    public static final PadChannelSectionType HISTORY;
    public static final PadChannelSectionType MINI_GAME_COLLECTION;
    public static final PadChannelSectionType MINI_GAME_LAST_PLAY;
    public static final PadChannelSectionType MULTI_ROW;
    public static final PadChannelSectionType NORMAL;
    public static final PadChannelSectionType RADIUS_BANNER;
    public static final PadChannelSectionType THREE_BANNER;
    public static final PadChannelSectionType VAJRA;
    public final int type;

    public static EnumEntries<PadChannelSectionType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static PadChannelSectionType[] values() {
        return (PadChannelSectionType[]) $VALUES.clone();
    }

    static {
        PadChannelSectionType padChannelSectionType = new PadChannelSectionType("NORMAL", 0, 0);
        NORMAL = padChannelSectionType;
        PadChannelSectionType padChannelSectionType2 = new PadChannelSectionType("FILTER", 1, 1);
        FILTER = padChannelSectionType2;
        PadChannelSectionType padChannelSectionType3 = new PadChannelSectionType("FEED", 2, 2);
        FEED = padChannelSectionType3;
        PadChannelSectionType padChannelSectionType4 = new PadChannelSectionType("VAJRA", 3, 3);
        VAJRA = padChannelSectionType4;
        PadChannelSectionType padChannelSectionType5 = new PadChannelSectionType("HISTORY", 4, 4);
        HISTORY = padChannelSectionType5;
        PadChannelSectionType padChannelSectionType6 = new PadChannelSectionType("MULTI_ROW", 5, 5);
        MULTI_ROW = padChannelSectionType6;
        PadChannelSectionType padChannelSectionType7 = new PadChannelSectionType("BANNER", 6, 6);
        BANNER = padChannelSectionType7;
        PadChannelSectionType padChannelSectionType8 = new PadChannelSectionType("RADIUS_BANNER", 7, 7);
        RADIUS_BANNER = padChannelSectionType8;
        PadChannelSectionType padChannelSectionType9 = new PadChannelSectionType("THREE_BANNER", 8, 8);
        THREE_BANNER = padChannelSectionType9;
        PadChannelSectionType padChannelSectionType10 = new PadChannelSectionType("APPOINTMENT", 9, 10);
        APPOINTMENT = padChannelSectionType10;
        PadChannelSectionType padChannelSectionType11 = new PadChannelSectionType("HIGHLIGHT_FEED", 10, 11);
        HIGHLIGHT_FEED = padChannelSectionType11;
        PadChannelSectionType padChannelSectionType12 = new PadChannelSectionType("MINI_GAME_LAST_PLAY", 11, 100);
        MINI_GAME_LAST_PLAY = padChannelSectionType12;
        PadChannelSectionType padChannelSectionType13 = new PadChannelSectionType("MINI_GAME_COLLECTION", 12, 101);
        MINI_GAME_COLLECTION = padChannelSectionType13;
        PadChannelSectionType padChannelSectionType14 = new PadChannelSectionType("GRID_THREE_COLUMN", 13, CameraPositionSearchWaitTime.DEFAULT);
        GRID_THREE_COLUMN = padChannelSectionType14;
        PadChannelSectionType padChannelSectionType15 = new PadChannelSectionType("GRID_FOUR_COLUMN", 14, 201);
        GRID_FOUR_COLUMN = padChannelSectionType15;
        PadChannelSectionType padChannelSectionType16 = new PadChannelSectionType("GRID_MINI_GAME", 15, 202);
        GRID_MINI_GAME = padChannelSectionType16;
        PadChannelSectionType padChannelSectionType17 = new PadChannelSectionType("GRID_FOUR_SINGLE_LINE_COLUMN", 16, 203);
        GRID_FOUR_SINGLE_LINE_COLUMN = padChannelSectionType17;
        PadChannelSectionType padChannelSectionType18 = new PadChannelSectionType("GRID_NORMAL_SECTION", 17, 300);
        GRID_NORMAL_SECTION = padChannelSectionType18;
        PadChannelSectionType[] padChannelSectionTypeArr = {padChannelSectionType, padChannelSectionType2, padChannelSectionType3, padChannelSectionType4, padChannelSectionType5, padChannelSectionType6, padChannelSectionType7, padChannelSectionType8, padChannelSectionType9, padChannelSectionType10, padChannelSectionType11, padChannelSectionType12, padChannelSectionType13, padChannelSectionType14, padChannelSectionType15, padChannelSectionType16, padChannelSectionType17, padChannelSectionType18};
        $VALUES = padChannelSectionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(padChannelSectionTypeArr);
    }

    public static PadChannelSectionType valueOf(String str) {
        return (PadChannelSectionType) Enum.valueOf(PadChannelSectionType.class, str);
    }

    public PadChannelSectionType(String str, int i, int i2) {
        this.type = i2;
    }
}
