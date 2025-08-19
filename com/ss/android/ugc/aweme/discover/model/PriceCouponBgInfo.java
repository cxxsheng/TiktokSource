package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class PriceCouponBgInfo implements Serializable {

    @SerializedName("background_image")
    public UrlModel backgroundImage;

    @SerializedName("icon_double_column")
    public UrlModel iconDoubleColumn;

    @SerializedName("icon_single_column")
    public UrlModel iconSingleColumn;

    public final UrlModel getBackgroundImage() {
        return this.backgroundImage;
    }

    public final UrlModel getIconDoubleColumn() {
        return this.iconDoubleColumn;
    }

    public final UrlModel getIconSingleColumn() {
        return this.iconSingleColumn;
    }

    public final void setBackgroundImage(UrlModel urlModel) {
        this.backgroundImage = urlModel;
    }

    public final void setIconDoubleColumn(UrlModel urlModel) {
        this.iconDoubleColumn = urlModel;
    }

    public final void setIconSingleColumn(UrlModel urlModel) {
        this.iconSingleColumn = urlModel;
    }
}
