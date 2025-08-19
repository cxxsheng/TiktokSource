package com.bytedance.android.livesdk.livecommerce.promotionlist.model;

import com.bytedance.android.ec.model.live.ligo.DynamicRegion;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes48.dex */
public final class LivePromotionPageDynamicOpenRegion implements Serializable {

    @SerializedName("list_open_cover")
    public DynamicRegion listOpenCover;

    @SerializedName("list_open_float_bottom")
    public DynamicRegion listOpenFloatBottom;

    @SerializedName("list_open_sidebar")
    public DynamicRegion listOpenSidebar;

    @SerializedName("list_open_tab")
    public DynamicRegion listOpenTab;

    @SerializedName("list_open_tab_content")
    public DynamicRegion listOpenTabContent;

    @SerializedName("list_open_top")
    public DynamicRegion listOpenTop;

    public final DynamicRegion getListOpenCover() {
        return this.listOpenCover;
    }

    public final DynamicRegion getListOpenFloatBottom() {
        return this.listOpenFloatBottom;
    }

    public final DynamicRegion getListOpenSidebar() {
        return this.listOpenSidebar;
    }

    public final DynamicRegion getListOpenTab() {
        return this.listOpenTab;
    }

    public final DynamicRegion getListOpenTabContent() {
        return this.listOpenTabContent;
    }

    public final DynamicRegion getListOpenTop() {
        return this.listOpenTop;
    }

    public final void setListOpenCover(DynamicRegion dynamicRegion) {
        this.listOpenCover = dynamicRegion;
    }

    public final void setListOpenFloatBottom(DynamicRegion dynamicRegion) {
        this.listOpenFloatBottom = dynamicRegion;
    }

    public final void setListOpenSidebar(DynamicRegion dynamicRegion) {
        this.listOpenSidebar = dynamicRegion;
    }

    public final void setListOpenTab(DynamicRegion dynamicRegion) {
        this.listOpenTab = dynamicRegion;
    }

    public final void setListOpenTabContent(DynamicRegion dynamicRegion) {
        this.listOpenTabContent = dynamicRegion;
    }

    public final void setListOpenTop(DynamicRegion dynamicRegion) {
        this.listOpenTop = dynamicRegion;
    }
}
