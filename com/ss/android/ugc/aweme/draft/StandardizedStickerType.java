package com.ss.android.ugc.aweme.draft;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class StandardizedStickerType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ StandardizedStickerType[] $VALUES;
    public static final StandardizedStickerType COMMENT_REPLY;
    public static final StandardizedStickerType COMMENT_REPLY_NEW;
    public static final StandardizedStickerType CUSTOM;
    public static final StandardizedStickerType DAILY;
    public static final StandardizedStickerType EFFECT_POI;
    public static final StandardizedStickerType GROOT;
    public static final StandardizedStickerType HASH_TAG;
    public static final StandardizedStickerType INFO;
    public static final StandardizedStickerType LIVE_NOTICE;
    public static final StandardizedStickerType LYRIC;
    public static final StandardizedStickerType MAGNIFIER;
    public static final StandardizedStickerType MENTION;
    public static final StandardizedStickerType NEARBY_HASH_TAG;
    public static final StandardizedStickerType POI;
    public static final StandardizedStickerType SCAN_OBJECT;
    public static final StandardizedStickerType SUBTITLE;
    public static final StandardizedStickerType TEXT;
    public static final StandardizedStickerType TEXT_TEMPLATE;
    public static final StandardizedStickerType VIDEO_REPLY;
    public static final StandardizedStickerType VOTE;
    public final int type;

    public static EnumEntries<StandardizedStickerType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static StandardizedStickerType[] values() {
        return (StandardizedStickerType[]) $VALUES.clone();
    }

    static {
        StandardizedStickerType standardizedStickerType = new StandardizedStickerType("INFO", 0, 0);
        INFO = standardizedStickerType;
        StandardizedStickerType standardizedStickerType2 = new StandardizedStickerType("LYRIC", 1, 1);
        LYRIC = standardizedStickerType2;
        StandardizedStickerType standardizedStickerType3 = new StandardizedStickerType("SUBTITLE", 2, 2);
        SUBTITLE = standardizedStickerType3;
        StandardizedStickerType standardizedStickerType4 = new StandardizedStickerType("TEXT", 3, 3);
        TEXT = standardizedStickerType4;
        StandardizedStickerType standardizedStickerType5 = new StandardizedStickerType("POI", 4, 4);
        POI = standardizedStickerType5;
        StandardizedStickerType standardizedStickerType6 = new StandardizedStickerType("EFFECT_POI", 5, 5);
        EFFECT_POI = standardizedStickerType6;
        StandardizedStickerType standardizedStickerType7 = new StandardizedStickerType("MENTION", 6, 6);
        MENTION = standardizedStickerType7;
        StandardizedStickerType standardizedStickerType8 = new StandardizedStickerType("HASH_TAG", 7, 7);
        HASH_TAG = standardizedStickerType8;
        StandardizedStickerType standardizedStickerType9 = new StandardizedStickerType("VOTE", 8, 8);
        VOTE = standardizedStickerType9;
        StandardizedStickerType standardizedStickerType10 = new StandardizedStickerType("CUSTOM", 9, 9);
        CUSTOM = standardizedStickerType10;
        StandardizedStickerType standardizedStickerType11 = new StandardizedStickerType("DAILY", 10, 10);
        DAILY = standardizedStickerType11;
        StandardizedStickerType standardizedStickerType12 = new StandardizedStickerType("MAGNIFIER", 11, 11);
        MAGNIFIER = standardizedStickerType12;
        StandardizedStickerType standardizedStickerType13 = new StandardizedStickerType("NEARBY_HASH_TAG", 12, 12);
        NEARBY_HASH_TAG = standardizedStickerType13;
        StandardizedStickerType standardizedStickerType14 = new StandardizedStickerType("LIVE_NOTICE", 13, 13);
        LIVE_NOTICE = standardizedStickerType14;
        StandardizedStickerType standardizedStickerType15 = new StandardizedStickerType("COMMENT_REPLY", 14, 14);
        COMMENT_REPLY = standardizedStickerType15;
        StandardizedStickerType standardizedStickerType16 = new StandardizedStickerType("GROOT", 15, 15);
        GROOT = standardizedStickerType16;
        StandardizedStickerType standardizedStickerType17 = new StandardizedStickerType("VIDEO_REPLY", 16, 16);
        VIDEO_REPLY = standardizedStickerType17;
        StandardizedStickerType standardizedStickerType18 = new StandardizedStickerType("COMMENT_REPLY_NEW", 17, 17);
        COMMENT_REPLY_NEW = standardizedStickerType18;
        StandardizedStickerType standardizedStickerType19 = new StandardizedStickerType("TEXT_TEMPLATE", 18, 18);
        TEXT_TEMPLATE = standardizedStickerType19;
        StandardizedStickerType standardizedStickerType20 = new StandardizedStickerType("SCAN_OBJECT", 19, 21);
        SCAN_OBJECT = standardizedStickerType20;
        StandardizedStickerType[] standardizedStickerTypeArr = {standardizedStickerType, standardizedStickerType2, standardizedStickerType3, standardizedStickerType4, standardizedStickerType5, standardizedStickerType6, standardizedStickerType7, standardizedStickerType8, standardizedStickerType9, standardizedStickerType10, standardizedStickerType11, standardizedStickerType12, standardizedStickerType13, standardizedStickerType14, standardizedStickerType15, standardizedStickerType16, standardizedStickerType17, standardizedStickerType18, standardizedStickerType19, standardizedStickerType20};
        $VALUES = standardizedStickerTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(standardizedStickerTypeArr);
    }

    public static StandardizedStickerType valueOf(String str) {
        return (StandardizedStickerType) Enum.valueOf(StandardizedStickerType.class, str);
    }

    public StandardizedStickerType(String str, int i, int i2) {
        this.type = i2;
    }
}
