package com.ss.android.ugc.aweme.playlet;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class SeriesAwemePaymentStatusType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeriesAwemePaymentStatusType[] $VALUES;
    public static final SeriesAwemePaymentStatusType LIMITED_FREE_SERIES_AWEME;
    public static final SeriesAwemePaymentStatusType NONE;
    public static final SeriesAwemePaymentStatusType PAID_SERIES_AWEME;
    public static final SeriesAwemePaymentStatusType SPECIAL_USER_FREE_SERIES_AWEME;
    public static final SeriesAwemePaymentStatusType UNPAID_SERIES_AWEME;
    public final int value;

    public static EnumEntries<SeriesAwemePaymentStatusType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SeriesAwemePaymentStatusType[] values() {
        return (SeriesAwemePaymentStatusType[]) $VALUES.clone();
    }

    static {
        SeriesAwemePaymentStatusType seriesAwemePaymentStatusType = new SeriesAwemePaymentStatusType("NONE", 0, 0);
        NONE = seriesAwemePaymentStatusType;
        SeriesAwemePaymentStatusType seriesAwemePaymentStatusType2 = new SeriesAwemePaymentStatusType("UNPAID_SERIES_AWEME", 1, 1);
        UNPAID_SERIES_AWEME = seriesAwemePaymentStatusType2;
        SeriesAwemePaymentStatusType seriesAwemePaymentStatusType3 = new SeriesAwemePaymentStatusType("PAID_SERIES_AWEME", 2, 2);
        PAID_SERIES_AWEME = seriesAwemePaymentStatusType3;
        SeriesAwemePaymentStatusType seriesAwemePaymentStatusType4 = new SeriesAwemePaymentStatusType("LIMITED_FREE_SERIES_AWEME", 3, 3);
        LIMITED_FREE_SERIES_AWEME = seriesAwemePaymentStatusType4;
        SeriesAwemePaymentStatusType seriesAwemePaymentStatusType5 = new SeriesAwemePaymentStatusType("SPECIAL_USER_FREE_SERIES_AWEME", 4, 4);
        SPECIAL_USER_FREE_SERIES_AWEME = seriesAwemePaymentStatusType5;
        SeriesAwemePaymentStatusType[] seriesAwemePaymentStatusTypeArr = {seriesAwemePaymentStatusType, seriesAwemePaymentStatusType2, seriesAwemePaymentStatusType3, seriesAwemePaymentStatusType4, seriesAwemePaymentStatusType5};
        $VALUES = seriesAwemePaymentStatusTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(seriesAwemePaymentStatusTypeArr);
    }

    public static SeriesAwemePaymentStatusType valueOf(String str) {
        return (SeriesAwemePaymentStatusType) Enum.valueOf(SeriesAwemePaymentStatusType.class, str);
    }

    public SeriesAwemePaymentStatusType(String str, int i, int i2) {
        this.value = i2;
    }
}
