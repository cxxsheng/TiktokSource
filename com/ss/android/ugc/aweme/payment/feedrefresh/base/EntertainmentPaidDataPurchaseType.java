package com.ss.android.ugc.aweme.payment.feedrefresh.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class EntertainmentPaidDataPurchaseType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntertainmentPaidDataPurchaseType[] $VALUES;
    public static final EntertainmentPaidDataPurchaseType Recharge;
    public static final EntertainmentPaidDataPurchaseType Repurchase;
    public final int value;

    public static EnumEntries<EntertainmentPaidDataPurchaseType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EntertainmentPaidDataPurchaseType[] values() {
        return (EntertainmentPaidDataPurchaseType[]) $VALUES.clone();
    }

    static {
        EntertainmentPaidDataPurchaseType entertainmentPaidDataPurchaseType = new EntertainmentPaidDataPurchaseType("Repurchase", 0, 1);
        Repurchase = entertainmentPaidDataPurchaseType;
        EntertainmentPaidDataPurchaseType entertainmentPaidDataPurchaseType2 = new EntertainmentPaidDataPurchaseType("Recharge", 1, 2);
        Recharge = entertainmentPaidDataPurchaseType2;
        EntertainmentPaidDataPurchaseType[] entertainmentPaidDataPurchaseTypeArr = {entertainmentPaidDataPurchaseType, entertainmentPaidDataPurchaseType2};
        $VALUES = entertainmentPaidDataPurchaseTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entertainmentPaidDataPurchaseTypeArr);
    }

    public static EntertainmentPaidDataPurchaseType valueOf(String str) {
        return (EntertainmentPaidDataPurchaseType) Enum.valueOf(EntertainmentPaidDataPurchaseType.class, str);
    }

    public EntertainmentPaidDataPurchaseType(String str, int i, int i2) {
        this.value = i2;
    }
}
