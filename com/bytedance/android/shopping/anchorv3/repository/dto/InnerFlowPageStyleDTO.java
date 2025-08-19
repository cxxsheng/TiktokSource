package com.bytedance.android.shopping.anchorv3.repository.dto;

import X.C340480DGh;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class InnerFlowPageStyleDTO implements Serializable {
    public static final C340480DGh Companion = new Object() { // from class: X.0DGh
    };

    @SerializedName("feed_card_style")
    public FeedCardStyle feedCardStyle;

    @SerializedName("main_card_style")
    public MainCardStyle mainCardStyle;

    @SerializedName("page_style")
    public PageStyle pageStyle;

    public final FeedCardStyle getFeedCardStyle() {
        return this.feedCardStyle;
    }

    public final MainCardStyle getMainCardStyle() {
        return this.mainCardStyle;
    }

    public final PageStyle getPageStyle() {
        return this.pageStyle;
    }

    public final void setFeedCardStyle(FeedCardStyle feedCardStyle) {
        this.feedCardStyle = feedCardStyle;
    }

    public final void setMainCardStyle(MainCardStyle mainCardStyle) {
        this.mainCardStyle = mainCardStyle;
    }

    public final void setPageStyle(PageStyle pageStyle) {
        this.pageStyle = pageStyle;
    }
}
