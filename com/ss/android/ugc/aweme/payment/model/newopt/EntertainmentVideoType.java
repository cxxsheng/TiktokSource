package com.ss.android.ugc.aweme.payment.model.newopt;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class EntertainmentVideoType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntertainmentVideoType[] $VALUES;
    public static final EntertainmentVideoType LongVideo;
    public static final EntertainmentVideoType MixAweme;
    public static final EntertainmentVideoType SeriesAweme;
    public static final EntertainmentVideoType SingleVideo;
    public final int type;

    public static EnumEntries<EntertainmentVideoType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static EntertainmentVideoType[] values() {
        return (EntertainmentVideoType[]) $VALUES.clone();
    }

    static {
        EntertainmentVideoType entertainmentVideoType = new EntertainmentVideoType("SeriesAweme", 0, 1);
        SeriesAweme = entertainmentVideoType;
        EntertainmentVideoType entertainmentVideoType2 = new EntertainmentVideoType("MixAweme", 1, 2);
        MixAweme = entertainmentVideoType2;
        EntertainmentVideoType entertainmentVideoType3 = new EntertainmentVideoType("SingleVideo", 2, 3);
        SingleVideo = entertainmentVideoType3;
        EntertainmentVideoType entertainmentVideoType4 = new EntertainmentVideoType("LongVideo", 3, 4);
        LongVideo = entertainmentVideoType4;
        EntertainmentVideoType[] entertainmentVideoTypeArr = {entertainmentVideoType, entertainmentVideoType2, entertainmentVideoType3, entertainmentVideoType4};
        $VALUES = entertainmentVideoTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entertainmentVideoTypeArr);
    }

    public static EntertainmentVideoType valueOf(String str) {
        return (EntertainmentVideoType) Enum.valueOf(EntertainmentVideoType.class, str);
    }

    public EntertainmentVideoType(String str, int i, int i2) {
        this.type = i2;
    }
}
