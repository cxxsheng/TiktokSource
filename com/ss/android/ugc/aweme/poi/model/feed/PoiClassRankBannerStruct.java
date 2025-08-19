package com.ss.android.ugc.aweme.poi.model.feed;

import X.C0DV9;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes38.dex */
public class PoiClassRankBannerStruct implements Serializable {

    @SerializedName("banner_url")
    public UrlModel bannerUrl;

    @SerializedName("bid")
    public String bid;

    @SerializedName("business_area_option")
    public PoiOptionStruct businessAreaOption;

    @SerializedName("class_option")
    public PoiOptionStruct classOption;

    @SerializedName(MiPushMessage.KEY_DESC)
    public String description;

    @SerializedName("district_code")
    public String districtCode;

    @SerializedName("explanation")
    public String explanation;

    @SerializedName("height")
    public int height;

    @SerializedName("notch_banner_url")
    public UrlModel notchBannerUrl;

    @SerializedName("banner_extra")
    public PoiBannerExtraStruct poiBannerExtra;

    @SerializedName("schema")
    public String schema;

    @SerializedName("share_title")
    public String shareTitle;

    @SerializedName("share_url")
    public String shareUrl;

    @SerializedName("tag_list")
    public List<C0DV9> tags;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("width")
    public int width;

    public UrlModel getBannerUrl() {
        return this.bannerUrl;
    }

    public String getBid() {
        return this.bid;
    }

    public PoiOptionStruct getBusinessAreaOption() {
        return this.businessAreaOption;
    }

    public PoiOptionStruct getClassOption() {
        return this.classOption;
    }

    public String getDescription() {
        return this.description;
    }

    public String getDistrictCode() {
        return this.districtCode;
    }

    public String getExplanation() {
        return this.explanation;
    }

    public int getHeight() {
        return this.height;
    }

    public UrlModel getNotchBannerUrl() {
        return this.notchBannerUrl;
    }

    public PoiBannerExtraStruct getPoiBannerExtra() {
        return this.poiBannerExtra;
    }

    public String getSchema() {
        return this.schema;
    }

    public String getShareTitle() {
        return this.shareTitle;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public int getWidth() {
        return this.width;
    }

    public String getTag() {
        if (CollectionUtils.isEmpty(this.tags)) {
            return "";
        }
        return this.tags.get(0).LIZIZ();
    }

    public void setPoiBannerExtra(PoiBannerExtraStruct poiBannerExtraStruct) {
        this.poiBannerExtra = poiBannerExtraStruct;
    }

    public void updateSchema(String str) {
        this.schema = str;
    }
}
