package com.ss.android.ugc.aweme.playlet.lynx_payment;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class SeriesPaymentButtonType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SeriesPaymentButtonType[] $VALUES;
    public static final SeriesPaymentButtonType BUY_ALL;
    public static final SeriesPaymentButtonType BUY_MANY;
    public static final SeriesPaymentButtonType BUY_ONE;
    public final int value;

    public static EnumEntries<SeriesPaymentButtonType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static SeriesPaymentButtonType[] values() {
        return (SeriesPaymentButtonType[]) $VALUES.clone();
    }

    static {
        SeriesPaymentButtonType seriesPaymentButtonType = new SeriesPaymentButtonType("BUY_ALL", 0, 1);
        BUY_ALL = seriesPaymentButtonType;
        SeriesPaymentButtonType seriesPaymentButtonType2 = new SeriesPaymentButtonType("BUY_ONE", 1, 2);
        BUY_ONE = seriesPaymentButtonType2;
        SeriesPaymentButtonType seriesPaymentButtonType3 = new SeriesPaymentButtonType("BUY_MANY", 2, 3);
        BUY_MANY = seriesPaymentButtonType3;
        SeriesPaymentButtonType[] seriesPaymentButtonTypeArr = {seriesPaymentButtonType, seriesPaymentButtonType2, seriesPaymentButtonType3};
        $VALUES = seriesPaymentButtonTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(seriesPaymentButtonTypeArr);
    }

    public static SeriesPaymentButtonType valueOf(String str) {
        return (SeriesPaymentButtonType) Enum.valueOf(SeriesPaymentButtonType.class, str);
    }

    public SeriesPaymentButtonType(String str, int i, int i2) {
        this.value = i2;
    }
}
