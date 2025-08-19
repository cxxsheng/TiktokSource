package com.ss.android.ugc.aweme.payment.repurchase.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class EntCouponPopUpType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntCouponPopUpType[] $VALUES;
    public static final EntCouponPopUpType PopUpTypeEnterPopup;
    public static final EntCouponPopUpType PopUpTypeRetentionPopup;
    public final int popType;

    public static EnumEntries<EntCouponPopUpType> getEntries() {
        return $ENTRIES;
    }

    public final int getPopType() {
        return this.popType;
    }

    public static EntCouponPopUpType[] values() {
        return (EntCouponPopUpType[]) $VALUES.clone();
    }

    static {
        EntCouponPopUpType entCouponPopUpType = new EntCouponPopUpType("PopUpTypeRetentionPopup", 0, 1);
        PopUpTypeRetentionPopup = entCouponPopUpType;
        EntCouponPopUpType entCouponPopUpType2 = new EntCouponPopUpType("PopUpTypeEnterPopup", 1, 2);
        PopUpTypeEnterPopup = entCouponPopUpType2;
        EntCouponPopUpType[] entCouponPopUpTypeArr = {entCouponPopUpType, entCouponPopUpType2};
        $VALUES = entCouponPopUpTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entCouponPopUpTypeArr);
    }

    public static EntCouponPopUpType valueOf(String str) {
        return (EntCouponPopUpType) Enum.valueOf(EntCouponPopUpType.class, str);
    }

    public EntCouponPopUpType(String str, int i, int i2) {
        this.popType = i2;
    }
}
