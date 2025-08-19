package com.ss.android.ugc.aweme.payment.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class TagType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TagType[] $VALUES;
    public static final TagType AD_CHARGED;
    public static final TagType LIMITED_FREE;
    public static final TagType LONG_VIDEO_VIP;
    public static final TagType NONE;
    public static final TagType PAID;
    public static final TagType SERIES_PLAY_AHEAD_NOT_UNLOCKED;
    public static final TagType SERIES_PLAY_AHEAD_UNLOCKED;
    public static final TagType SERIES_VIP;
    public static final TagType UNPAID;
    public static final TagType VIP;
    public final int value;

    public static EnumEntries<TagType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TagType[] values() {
        return (TagType[]) $VALUES.clone();
    }

    static {
        TagType tagType = new TagType("NONE", 0, -1);
        NONE = tagType;
        TagType tagType2 = new TagType("UNPAID", 1, 0);
        UNPAID = tagType2;
        TagType tagType3 = new TagType("PAID", 2, 1);
        PAID = tagType3;
        TagType tagType4 = new TagType("LIMITED_FREE", 3, 2);
        LIMITED_FREE = tagType4;
        TagType tagType5 = new TagType("VIP", 4, 3);
        VIP = tagType5;
        TagType tagType6 = new TagType("AD_CHARGED", 5, 4);
        AD_CHARGED = tagType6;
        TagType tagType7 = new TagType("SERIES_VIP", 6, 5);
        SERIES_VIP = tagType7;
        TagType tagType8 = new TagType("SERIES_PLAY_AHEAD_UNLOCKED", 7, 6);
        SERIES_PLAY_AHEAD_UNLOCKED = tagType8;
        TagType tagType9 = new TagType("SERIES_PLAY_AHEAD_NOT_UNLOCKED", 8, 7);
        SERIES_PLAY_AHEAD_NOT_UNLOCKED = tagType9;
        TagType tagType10 = new TagType("LONG_VIDEO_VIP", 9, 8);
        LONG_VIDEO_VIP = tagType10;
        TagType[] tagTypeArr = {tagType, tagType2, tagType3, tagType4, tagType5, tagType6, tagType7, tagType8, tagType9, tagType10};
        $VALUES = tagTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tagTypeArr);
    }

    public static TagType valueOf(String str) {
        return (TagType) Enum.valueOf(TagType.class, str);
    }

    public TagType(String str, int i, int i2) {
        this.value = i2;
    }
}
