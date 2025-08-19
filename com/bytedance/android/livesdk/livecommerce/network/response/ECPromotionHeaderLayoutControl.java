package com.bytedance.android.livesdk.livecommerce.network.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECPromotionHeaderLayoutControl implements Serializable {

    @SerializedName("browsing_style")
    public final int browsingStyle;

    @SerializedName("entry_inner_spacing")
    public final int entryInnerSpacing;

    @SerializedName("header_style")
    public final int headerStyle;

    @SerializedName("tab_style")
    public final int tabStyle;

    public final int getBrowsingStyle() {
        return this.browsingStyle;
    }

    public final int getEntryInnerSpacing() {
        return this.entryInnerSpacing;
    }

    public final int getHeaderStyle() {
        return this.headerStyle;
    }

    public final int getTabStyle() {
        return this.tabStyle;
    }
}
