package com.ss.android.ugc.aweme.payment.popup;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class CouponPageErrorCode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CouponPageErrorCode[] $VALUES;
    public static final CouponPageErrorCode CE_COUPON_PAGE_SHOW_EXPIRE;
    public static final CouponPageErrorCode CE_COUPON_PAGE_SHOW_SUCCESS;
    public static final CouponPageErrorCode CE_COUPON_PAGE_SHOW_TIME_OUT;
    public final String code;

    public static EnumEntries<CouponPageErrorCode> getEntries() {
        return $ENTRIES;
    }

    public final String getCode() {
        return this.code;
    }

    public static CouponPageErrorCode[] values() {
        return (CouponPageErrorCode[]) $VALUES.clone();
    }

    static {
        CouponPageErrorCode couponPageErrorCode = new CouponPageErrorCode("CE_COUPON_PAGE_SHOW_SUCCESS", 0, "0");
        CE_COUPON_PAGE_SHOW_SUCCESS = couponPageErrorCode;
        CouponPageErrorCode couponPageErrorCode2 = new CouponPageErrorCode("CE_COUPON_PAGE_SHOW_TIME_OUT", 1, ProfileManager.VERSION);
        CE_COUPON_PAGE_SHOW_TIME_OUT = couponPageErrorCode2;
        CouponPageErrorCode couponPageErrorCode3 = new CouponPageErrorCode("CE_COUPON_PAGE_SHOW_EXPIRE", 2, "2");
        CE_COUPON_PAGE_SHOW_EXPIRE = couponPageErrorCode3;
        CouponPageErrorCode[] couponPageErrorCodeArr = {couponPageErrorCode, couponPageErrorCode2, couponPageErrorCode3};
        $VALUES = couponPageErrorCodeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(couponPageErrorCodeArr);
    }

    public static CouponPageErrorCode valueOf(String str) {
        return (CouponPageErrorCode) Enum.valueOf(CouponPageErrorCode.class, str);
    }

    public CouponPageErrorCode(String str, int i, String str2) {
        this.code = str2;
    }
}
