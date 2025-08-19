package com.ss.android.ugc.aweme.search.vision.model.data;

import X.C1197860hAT;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.commodity.api.SuspensionItemsSection;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.VideoQueryData;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.ToastInfo;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.goods.GoodsBusinessConfig;
import java.util.List;

/* loaded from: classes20.dex */
public final class PhotoSearchBusinessConfig extends GoodsBusinessConfig {

    @SerializedName("ecom_search_all_pass_through")
    public String ecomSearchAllPassThrough;

    @SerializedName("ecom_search_pass_through")
    public String ecomSearchPassThrough;

    @SerializedName("image_query_detections")
    public final List<String> imageQueryDetections;

    @SerializedName("image_query_uri")
    public final String imageQueryUri;

    @SerializedName("load_more_product_index")
    public final Integer loadMoreProductIndex;

    @SerializedName("play_mode")
    public final Integer playMode;

    @SerializedName("search_channel")
    public final String searchChannel;

    @SerializedName("search_marketing_component")
    public C1197860hAT searchMarketingComponent;

    @SerializedName("suspension_items_section")
    public SuspensionItemsSection suspensionItemsSection;

    @SerializedName("toast_info")
    public ToastInfo toastInfo;

    @SerializedName("video_query_list")
    public final List<VideoQueryData> videoQueryDataList;

    public final String getEcomSearchAllPassThrough() {
        return this.ecomSearchAllPassThrough;
    }

    public final String getEcomSearchPassThrough() {
        return this.ecomSearchPassThrough;
    }

    public final List<String> getImageQueryDetections() {
        return this.imageQueryDetections;
    }

    public final String getImageQueryUri() {
        return this.imageQueryUri;
    }

    public final Integer getLoadMoreProductIndex() {
        return this.loadMoreProductIndex;
    }

    public final Integer getPlayMode() {
        return this.playMode;
    }

    public final String getSearchChannel() {
        return this.searchChannel;
    }

    public final C1197860hAT getSearchMarketingComponent() {
        return this.searchMarketingComponent;
    }

    public final SuspensionItemsSection getSuspensionItemsSection() {
        return this.suspensionItemsSection;
    }

    public final ToastInfo getToastInfo() {
        return this.toastInfo;
    }

    public final List<VideoQueryData> getVideoQueryDataList() {
        return this.videoQueryDataList;
    }

    public final void setEcomSearchAllPassThrough(String str) {
        this.ecomSearchAllPassThrough = str;
    }

    public final void setEcomSearchPassThrough(String str) {
        this.ecomSearchPassThrough = str;
    }

    public final void setSearchMarketingComponent(C1197860hAT c1197860hAT) {
        this.searchMarketingComponent = c1197860hAT;
    }

    public final void setSuspensionItemsSection(SuspensionItemsSection suspensionItemsSection) {
        this.suspensionItemsSection = suspensionItemsSection;
    }

    public final void setToastInfo(ToastInfo toastInfo) {
        this.toastInfo = toastInfo;
    }
}
