package com.ss.android.ugc.aweme.payment.util;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class EntertainmentLabelType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntertainmentLabelType[] $VALUES;
    public static final EntertainmentLabelType AD_CHARGE_NOT_UNLOCKED;
    public static final EntertainmentLabelType AD_CHARGE_UNLOCKED;
    public static final EntertainmentLabelType LONG_VIDEO_VIP_LABEL_NOT_PAID;
    public static final EntertainmentLabelType LONG_VIDEO_VIP_LABEL_PAID;
    public static final EntertainmentLabelType SERIES_PLAY_AHEAD_COVER_LABEL_NOT_UNLOCKED;
    public static final EntertainmentLabelType SERIES_PLAY_AHEAD_COVER_LABEL_UNLOCKED;
    public static final EntertainmentLabelType SERIES_PLAY_AHEAD_VIDEO_LABEL_NOT_UNLOCKED;
    public static final EntertainmentLabelType SERIES_PLAY_AHEAD_VIDEO_LABEL_UNLOCKED;
    public static final EntertainmentLabelType SERIES_VIP_COVER_LABEL;
    public static final EntertainmentLabelType SERIES_VIP_NOT_PAID;
    public static final EntertainmentLabelType SERIES_VIP_PAID;
    public static final EntertainmentLabelType WATCH_FOR_FREE_COVER_LABEL;
    public static final EntertainmentLabelType WATCH_FOR_FREE_VIDEO_LABEL;
    public final int value;

    public static EnumEntries<EntertainmentLabelType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EntertainmentLabelType[] values() {
        return (EntertainmentLabelType[]) $VALUES.clone();
    }

    static {
        EntertainmentLabelType entertainmentLabelType = new EntertainmentLabelType("AD_CHARGE_NOT_UNLOCKED", 0, 1);
        AD_CHARGE_NOT_UNLOCKED = entertainmentLabelType;
        EntertainmentLabelType entertainmentLabelType2 = new EntertainmentLabelType("AD_CHARGE_UNLOCKED", 1, 2);
        AD_CHARGE_UNLOCKED = entertainmentLabelType2;
        EntertainmentLabelType entertainmentLabelType3 = new EntertainmentLabelType("SERIES_VIP_NOT_PAID", 2, 3);
        SERIES_VIP_NOT_PAID = entertainmentLabelType3;
        EntertainmentLabelType entertainmentLabelType4 = new EntertainmentLabelType("SERIES_VIP_PAID", 3, 4);
        SERIES_VIP_PAID = entertainmentLabelType4;
        EntertainmentLabelType entertainmentLabelType5 = new EntertainmentLabelType("SERIES_VIP_COVER_LABEL", 4, 5);
        SERIES_VIP_COVER_LABEL = entertainmentLabelType5;
        EntertainmentLabelType entertainmentLabelType6 = new EntertainmentLabelType("SERIES_PLAY_AHEAD_VIDEO_LABEL_NOT_UNLOCKED", 5, 6);
        SERIES_PLAY_AHEAD_VIDEO_LABEL_NOT_UNLOCKED = entertainmentLabelType6;
        EntertainmentLabelType entertainmentLabelType7 = new EntertainmentLabelType("SERIES_PLAY_AHEAD_VIDEO_LABEL_UNLOCKED", 6, 7);
        SERIES_PLAY_AHEAD_VIDEO_LABEL_UNLOCKED = entertainmentLabelType7;
        EntertainmentLabelType entertainmentLabelType8 = new EntertainmentLabelType("SERIES_PLAY_AHEAD_COVER_LABEL_NOT_UNLOCKED", 7, 8);
        SERIES_PLAY_AHEAD_COVER_LABEL_NOT_UNLOCKED = entertainmentLabelType8;
        EntertainmentLabelType entertainmentLabelType9 = new EntertainmentLabelType("SERIES_PLAY_AHEAD_COVER_LABEL_UNLOCKED", 8, 9);
        SERIES_PLAY_AHEAD_COVER_LABEL_UNLOCKED = entertainmentLabelType9;
        EntertainmentLabelType entertainmentLabelType10 = new EntertainmentLabelType("WATCH_FOR_FREE_VIDEO_LABEL", 9, 10);
        WATCH_FOR_FREE_VIDEO_LABEL = entertainmentLabelType10;
        EntertainmentLabelType entertainmentLabelType11 = new EntertainmentLabelType("WATCH_FOR_FREE_COVER_LABEL", 10, 11);
        WATCH_FOR_FREE_COVER_LABEL = entertainmentLabelType11;
        EntertainmentLabelType entertainmentLabelType12 = new EntertainmentLabelType("LONG_VIDEO_VIP_LABEL_NOT_PAID", 11, 16);
        LONG_VIDEO_VIP_LABEL_NOT_PAID = entertainmentLabelType12;
        EntertainmentLabelType entertainmentLabelType13 = new EntertainmentLabelType("LONG_VIDEO_VIP_LABEL_PAID", 12, 17);
        LONG_VIDEO_VIP_LABEL_PAID = entertainmentLabelType13;
        EntertainmentLabelType[] entertainmentLabelTypeArr = {entertainmentLabelType, entertainmentLabelType2, entertainmentLabelType3, entertainmentLabelType4, entertainmentLabelType5, entertainmentLabelType6, entertainmentLabelType7, entertainmentLabelType8, entertainmentLabelType9, entertainmentLabelType10, entertainmentLabelType11, entertainmentLabelType12, entertainmentLabelType13};
        $VALUES = entertainmentLabelTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entertainmentLabelTypeArr);
    }

    public static EntertainmentLabelType valueOf(String str) {
        return (EntertainmentLabelType) Enum.valueOf(EntertainmentLabelType.class, str);
    }

    public EntertainmentLabelType(String str, int i, int i2) {
        this.value = i2;
    }
}
