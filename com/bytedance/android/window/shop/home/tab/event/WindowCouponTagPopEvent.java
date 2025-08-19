package com.bytedance.android.window.shop.home.tab.event;

import com.bytedance.android.ec.core.event.BaseMetricsEvent2;
import com.bytedance.android.ec.core.event.eventdumper.EventKey;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowCouponTagPopEvent extends BaseMetricsEvent2 {

    @EventKey("coupon_group")
    public final String couponGroup;

    @EventKey("coupon_id_list")
    public String couponId;

    @EventKey("follow_status")
    public String followStatus;

    public final String getCouponGroup() {
        return this.couponGroup;
    }

    public final String getCouponId() {
        return this.couponId;
    }

    public final String getFollowStatus() {
        return this.followStatus;
    }

    public final void setCouponId(String str) {
        this.couponId = str;
    }

    public final void setFollowStatus(String str) {
        this.followStatus = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowCouponTagPopEvent(String name) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
        this.couponGroup = "fans_103";
    }
}
