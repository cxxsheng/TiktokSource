package com.ss.android.ugc.aweme.payment;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class SeriesNewPaymentStatusType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeriesNewPaymentStatusType[] $VALUES;
    public static final SeriesNewPaymentStatusType FREE_SERIES_HAS_PAYMENT_VIDEO;
    public static final SeriesNewPaymentStatusType NONE;
    public static final SeriesNewPaymentStatusType PAYMENT_SERIES;
    public static final SeriesNewPaymentStatusType PAYMENT_SERIES_WITHOUT_PAY;
    public final int value;

    public static EnumEntries<SeriesNewPaymentStatusType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SeriesNewPaymentStatusType[] values() {
        return (SeriesNewPaymentStatusType[]) $VALUES.clone();
    }

    static {
        SeriesNewPaymentStatusType seriesNewPaymentStatusType = new SeriesNewPaymentStatusType("NONE", 0, 0);
        NONE = seriesNewPaymentStatusType;
        SeriesNewPaymentStatusType seriesNewPaymentStatusType2 = new SeriesNewPaymentStatusType("PAYMENT_SERIES", 1, 1);
        PAYMENT_SERIES = seriesNewPaymentStatusType2;
        SeriesNewPaymentStatusType seriesNewPaymentStatusType3 = new SeriesNewPaymentStatusType("FREE_SERIES_HAS_PAYMENT_VIDEO", 2, 2);
        FREE_SERIES_HAS_PAYMENT_VIDEO = seriesNewPaymentStatusType3;
        SeriesNewPaymentStatusType seriesNewPaymentStatusType4 = new SeriesNewPaymentStatusType("PAYMENT_SERIES_WITHOUT_PAY", 3, 3);
        PAYMENT_SERIES_WITHOUT_PAY = seriesNewPaymentStatusType4;
        SeriesNewPaymentStatusType[] seriesNewPaymentStatusTypeArr = {seriesNewPaymentStatusType, seriesNewPaymentStatusType2, seriesNewPaymentStatusType3, seriesNewPaymentStatusType4};
        $VALUES = seriesNewPaymentStatusTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(seriesNewPaymentStatusTypeArr);
    }

    public static SeriesNewPaymentStatusType valueOf(String str) {
        return (SeriesNewPaymentStatusType) Enum.valueOf(SeriesNewPaymentStatusType.class, str);
    }

    public SeriesNewPaymentStatusType(String str, int i, int i2) {
        this.value = i2;
    }
}
