package com.ss.android.ugc.aweme.payment.popup;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes45.dex */
public final class CouponPageEvent {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CouponPageEvent[] $VALUES;
    public static final CouponPageEvent COUPON_PAGE_GOT_EVENT;
    public static final CouponPageEvent COUPON_PAGE_LEAVE_EVENT;
    public static final CouponPageEvent COUPON_PAGE_OPEN_EVENT;
    public static final CouponPageEvent COUPON_PAGE_QUIT_EVENT;
    public static final CouponPageEvent COUPON_PAGE_USE_EVENT;
    public final int type;

    public static EnumEntries<CouponPageEvent> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static CouponPageEvent[] values() {
        return (CouponPageEvent[]) $VALUES.clone();
    }

    static {
        CouponPageEvent couponPageEvent = new CouponPageEvent("COUPON_PAGE_GOT_EVENT", 0, 1);
        COUPON_PAGE_GOT_EVENT = couponPageEvent;
        CouponPageEvent couponPageEvent2 = new CouponPageEvent("COUPON_PAGE_LEAVE_EVENT", 1, 2);
        COUPON_PAGE_LEAVE_EVENT = couponPageEvent2;
        CouponPageEvent couponPageEvent3 = new CouponPageEvent("COUPON_PAGE_USE_EVENT", 2, 3);
        COUPON_PAGE_USE_EVENT = couponPageEvent3;
        CouponPageEvent couponPageEvent4 = new CouponPageEvent("COUPON_PAGE_QUIT_EVENT", 3, 4);
        COUPON_PAGE_QUIT_EVENT = couponPageEvent4;
        CouponPageEvent couponPageEvent5 = new CouponPageEvent("COUPON_PAGE_OPEN_EVENT", 4, 5);
        COUPON_PAGE_OPEN_EVENT = couponPageEvent5;
        CouponPageEvent[] couponPageEventArr = {couponPageEvent, couponPageEvent2, couponPageEvent3, couponPageEvent4, couponPageEvent5};
        $VALUES = couponPageEventArr;
        $ENTRIES = EnumEntriesKt.enumEntries(couponPageEventArr);
    }

    public static CouponPageEvent valueOf(String str) {
        return (CouponPageEvent) Enum.valueOf(CouponPageEvent.class, str);
    }

    public CouponPageEvent(String str, int i, int i2) {
        this.type = i2;
    }
}
