package com.ss.android.ugc.aweme.tools.external.anchor.imagefilter;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes44.dex */
public final class ImageFilterAnchorDetailPageModel implements Serializable {

    @SerializedName("after_filter")
    public UrlModel afterFilter;

    @SerializedName("before_filter")
    public UrlModel beforeFilter;

    @SerializedName("filter_id")
    public String filterId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("usage_amount")
    public String usageAmount;

    public final UrlModel getAfterFilter() {
        return this.afterFilter;
    }

    public final UrlModel getBeforeFilter() {
        return this.beforeFilter;
    }

    public final String getFilterId() {
        return this.filterId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUsageAmount() {
        return this.usageAmount;
    }

    public final void setAfterFilter(UrlModel urlModel) {
        this.afterFilter = urlModel;
    }

    public final void setBeforeFilter(UrlModel urlModel) {
        this.beforeFilter = urlModel;
    }

    public final void setFilterId(String str) {
        this.filterId = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUsageAmount(String str) {
        this.usageAmount = str;
    }
}
