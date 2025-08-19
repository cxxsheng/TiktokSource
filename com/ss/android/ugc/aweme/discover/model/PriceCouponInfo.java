package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class PriceCouponInfo implements Serializable {

    @SerializedName("icon")
    public UrlModel icon;

    @SerializedName("info")
    public CommonText info;

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final CommonText getInfo() {
        return this.info;
    }

    public final void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public final void setInfo(CommonText commonText) {
        this.info = commonText;
    }
}
