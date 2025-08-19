package com.ss.android.ugc.aweme.payment.feedrefresh.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class EntertainmentPaidDataBusinessType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntertainmentPaidDataBusinessType[] $VALUES;
    public static final EntertainmentPaidDataBusinessType LongVideo;
    public static final EntertainmentPaidDataBusinessType LongVideoVip;
    public static final EntertainmentPaidDataBusinessType Mix;
    public static final EntertainmentPaidDataBusinessType Series;
    public static final EntertainmentPaidDataBusinessType SeriesVip;
    public static final EntertainmentPaidDataBusinessType ShortVideo;
    public final int value;

    public static EnumEntries<EntertainmentPaidDataBusinessType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EntertainmentPaidDataBusinessType[] values() {
        return (EntertainmentPaidDataBusinessType[]) $VALUES.clone();
    }

    static {
        EntertainmentPaidDataBusinessType entertainmentPaidDataBusinessType = new EntertainmentPaidDataBusinessType("ShortVideo", 0, 2);
        ShortVideo = entertainmentPaidDataBusinessType;
        EntertainmentPaidDataBusinessType entertainmentPaidDataBusinessType2 = new EntertainmentPaidDataBusinessType("LongVideo", 1, 3);
        LongVideo = entertainmentPaidDataBusinessType2;
        EntertainmentPaidDataBusinessType entertainmentPaidDataBusinessType3 = new EntertainmentPaidDataBusinessType("Series", 2, 4);
        Series = entertainmentPaidDataBusinessType3;
        EntertainmentPaidDataBusinessType entertainmentPaidDataBusinessType4 = new EntertainmentPaidDataBusinessType("Mix", 3, 5);
        Mix = entertainmentPaidDataBusinessType4;
        EntertainmentPaidDataBusinessType entertainmentPaidDataBusinessType5 = new EntertainmentPaidDataBusinessType("SeriesVip", 4, 101);
        SeriesVip = entertainmentPaidDataBusinessType5;
        EntertainmentPaidDataBusinessType entertainmentPaidDataBusinessType6 = new EntertainmentPaidDataBusinessType("LongVideoVip", 5, 111);
        LongVideoVip = entertainmentPaidDataBusinessType6;
        EntertainmentPaidDataBusinessType[] entertainmentPaidDataBusinessTypeArr = {entertainmentPaidDataBusinessType, entertainmentPaidDataBusinessType2, entertainmentPaidDataBusinessType3, entertainmentPaidDataBusinessType4, entertainmentPaidDataBusinessType5, entertainmentPaidDataBusinessType6};
        $VALUES = entertainmentPaidDataBusinessTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entertainmentPaidDataBusinessTypeArr);
    }

    public static EntertainmentPaidDataBusinessType valueOf(String str) {
        return (EntertainmentPaidDataBusinessType) Enum.valueOf(EntertainmentPaidDataBusinessType.class, str);
    }

    public EntertainmentPaidDataBusinessType(String str, int i, int i2) {
        this.value = i2;
    }
}
