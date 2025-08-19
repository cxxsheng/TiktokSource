package com.bytedance.android.livesdk.livecommerce.room.model;

import X.C2346781Gmv;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes48.dex */
public final class ShortTouchCouponInfo implements Serializable {
    public static final C2346781Gmv Companion = new Object() { // from class: X.1Gmv
    };

    @SerializedName("ecom_list_apply_type")
    public final int applyType;

    public final int getApplyType() {
        return this.applyType;
    }

    public ShortTouchCouponInfo() {
        this(1);
    }

    public ShortTouchCouponInfo(int i) {
        this.applyType = i;
    }
}
