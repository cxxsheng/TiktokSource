package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class CardBottomInfo implements Serializable {

    @SerializedName("link_to")
    public String linkTo;

    @SerializedName("poster_url")
    public UrlModel posterUrl;

    @SerializedName("sub_title")
    public String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final String getLinkTo() {
        return this.linkTo;
    }

    public final UrlModel getPosterUrl() {
        return this.posterUrl;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setLinkTo(String str) {
        this.linkTo = str;
    }

    public final void setPosterUrl(UrlModel urlModel) {
        this.posterUrl = urlModel;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
