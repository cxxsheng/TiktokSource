package com.bytedance.android.livesdk.livecommerce.room.coupon;

import com.bytedance.android.ec.model.response.LocalApplyCouponState;
import com.bytedance.android.ec.model.response.LocalIconState;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes48.dex */
public final class LocalEnterRoomInfoState implements Serializable {

    @SerializedName("apply_coupon")
    public LocalApplyCouponState applyCoupon;

    @SerializedName("icons")
    public Map<String, LocalIconState> iconMap;

    public final LocalApplyCouponState getApplyCoupon() {
        return this.applyCoupon;
    }

    public final Map<String, LocalIconState> getIconMap() {
        return this.iconMap;
    }

    public final void setApplyCoupon(LocalApplyCouponState localApplyCouponState) {
        this.applyCoupon = localApplyCouponState;
    }

    public final void setIconMap(Map<String, LocalIconState> map) {
        this.iconMap = map;
    }
}
