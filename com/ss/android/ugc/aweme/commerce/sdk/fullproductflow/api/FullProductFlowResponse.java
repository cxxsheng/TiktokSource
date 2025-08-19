package com.ss.android.ugc.aweme.commerce.sdk.fullproductflow.api;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class FullProductFlowResponse implements Serializable {

    @SerializedName("anchor_products")
    public List<FeedProduct> anchorProducts;

    @SerializedName("cursor")
    public Cursor cursor;

    @Expose(deserialize = false, serialize = false)
    public List<Aweme> customList = new ArrayList();

    @SerializedName("feeds")
    public List<FeedProduct> feedData;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("status_msg")
    public String statusMsg;

    public final List<FeedProduct> getAnchorProducts() {
        return this.anchorProducts;
    }

    public final Cursor getCursor() {
        return this.cursor;
    }

    public final List<Aweme> getCustomList() {
        return this.customList;
    }

    public final List<FeedProduct> getFeedData() {
        return this.feedData;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public final void setAnchorProducts(List<FeedProduct> list) {
        this.anchorProducts = list;
    }

    public final void setCursor(Cursor cursor) {
        this.cursor = cursor;
    }

    public final void setFeedData(List<FeedProduct> list) {
        this.feedData = list;
    }

    public final void setStatusCode(int i) {
        this.statusCode = i;
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }

    public final void setCustomList(List<Aweme> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.customList = list;
    }
}
