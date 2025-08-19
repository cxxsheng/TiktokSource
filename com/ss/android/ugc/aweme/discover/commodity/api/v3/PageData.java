package com.ss.android.ugc.aweme.discover.commodity.api.v3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class PageData implements Serializable {

    @SerializedName("feed_layer")
    public FeedLayer feedLayer;

    @SerializedName("outer_card_layer")
    public OuterCardLayer outerCardLayer;

    @SerializedName("style")
    public Style style;

    @SerializedName("suspension_layer")
    public SuspensionLayer suspensionLayer;

    public final FeedLayer getFeedLayer() {
        return this.feedLayer;
    }

    public final OuterCardLayer getOuterCardLayer() {
        return this.outerCardLayer;
    }

    public final Style getStyle() {
        return this.style;
    }

    public final SuspensionLayer getSuspensionLayer() {
        return this.suspensionLayer;
    }

    public final void setFeedLayer(FeedLayer feedLayer) {
        this.feedLayer = feedLayer;
    }

    public final void setOuterCardLayer(OuterCardLayer outerCardLayer) {
        this.outerCardLayer = outerCardLayer;
    }

    public final void setStyle(Style style) {
        this.style = style;
    }

    public final void setSuspensionLayer(SuspensionLayer suspensionLayer) {
        this.suspensionLayer = suspensionLayer;
    }
}
