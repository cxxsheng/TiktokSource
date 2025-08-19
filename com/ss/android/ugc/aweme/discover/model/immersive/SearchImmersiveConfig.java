package com.ss.android.ugc.aweme.discover.model.immersive;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commercialize.model.AdPopConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes15.dex */
public final class SearchImmersiveConfig implements Serializable {

    @SerializedName("ad_egg")
    public AdPopConfig adEgg;

    @SerializedName("aweme")
    public final Aweme aweme;

    @SerializedName("business_type")
    public final String businessType;

    @SerializedName("dynamic_patch")
    public SearchDynamicPatch dynamicPatch;

    @SerializedName("header_content_type")
    public final Integer headerContentType;

    @SerializedName("image_list")
    public final List<String> imageList;

    @SerializedName("image_url")
    public final String imageURL;

    @SerializedName("log_extra")
    public final HashMap<String, ?> logExtra;

    @SerializedName("media_video_time")
    public MediaVideoTimeModel mediaVideoTime;

    @SerializedName("ratio")
    public final double ratio;

    @SerializedName("type")
    public final String type;

    public final AdPopConfig getAdEgg() {
        return this.adEgg;
    }

    public final Aweme getAweme() {
        return this.aweme;
    }

    public final String getBusinessType() {
        return this.businessType;
    }

    public final SearchDynamicPatch getDynamicPatch() {
        return this.dynamicPatch;
    }

    public final Integer getHeaderContentType() {
        return this.headerContentType;
    }

    public final List<String> getImageList() {
        return this.imageList;
    }

    public final String getImageURL() {
        return this.imageURL;
    }

    public final HashMap<String, ?> getLogExtra() {
        return this.logExtra;
    }

    public final MediaVideoTimeModel getMediaVideoTime() {
        return this.mediaVideoTime;
    }

    public final double getRatio() {
        return this.ratio;
    }

    public final String getType() {
        return this.type;
    }

    public final void setAdEgg(AdPopConfig adPopConfig) {
        this.adEgg = adPopConfig;
    }

    public final void setDynamicPatch(SearchDynamicPatch searchDynamicPatch) {
        this.dynamicPatch = searchDynamicPatch;
    }

    public final void setMediaVideoTime(MediaVideoTimeModel mediaVideoTimeModel) {
        this.mediaVideoTime = mediaVideoTimeModel;
    }
}
