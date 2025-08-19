package com.bytedance.android.shopping.store.home.entity;

import com.bytedance.android.ec.model.ECUrlModel;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class MoreEntryInfo implements Serializable {

    @SerializedName("coupon_entrance_white")
    public ECUrlModel immerceIcon;

    @SerializedName("coupon_entrance_black")
    public ECUrlModel normalIcon;

    public final ECUrlModel getImmerceIcon() {
        return this.immerceIcon;
    }

    public final ECUrlModel getNormalIcon() {
        return this.normalIcon;
    }

    public final void setImmerceIcon(ECUrlModel eCUrlModel) {
        this.immerceIcon = eCUrlModel;
    }

    public final void setNormalIcon(ECUrlModel eCUrlModel) {
        this.normalIcon = eCUrlModel;
    }
}
