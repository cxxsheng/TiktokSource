package com.bytedance.android.window.shop.home.tab.event;

import com.bytedance.android.ec.core.event.BaseMetricsEvent2;
import com.bytedance.android.ec.core.event.eventdumper.EventKey;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowCouponBannerEvent extends BaseMetricsEvent2 {

    @EventKey("coupon_group")
    public final String couponGroup;

    @EventKey("follow_status")
    public final String followStatus;

    public final String getCouponGroup() {
        return this.couponGroup;
    }

    public final String getFollowStatus() {
        return this.followStatus;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowCouponBannerEvent(String name) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
        this.couponGroup = "fans_102";
    }
}
