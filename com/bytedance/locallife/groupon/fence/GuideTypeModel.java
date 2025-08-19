package com.bytedance.locallife.groupon.fence;

import com.bytedance.locallife.dito.common.data.UrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes17.dex */
public final class GuideTypeModel {

    @SerializedName("banner_schema")
    public String bannerSchema;

    @SerializedName("banner_title")
    public String bannerTitle;

    @SerializedName("button")
    public String button;
    public int dataFrom;

    @SerializedName("show_time")
    public Integer firstShowTime = 5;

    @SerializedName("frequency")
    public MovingGuideFrequency frequency;

    @SerializedName("guide_type")
    public int guideType;

    @SerializedName("images")
    public List<? extends UrlModel> images;

    @SerializedName("lynx_url")
    public String lynxUrl;

    @SerializedName("schema")
    public String schema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String tittle;

    public final String getBannerSchema() {
        return this.bannerSchema;
    }

    public final String getBannerTitle() {
        return this.bannerTitle;
    }

    public final String getButton() {
        return this.button;
    }

    public final int getDataFrom() {
        return this.dataFrom;
    }

    public final Integer getFirstShowTime() {
        return this.firstShowTime;
    }

    public final MovingGuideFrequency getFrequency() {
        return this.frequency;
    }

    public final int getGuideType() {
        return this.guideType;
    }

    public final List<UrlModel> getImages() {
        return this.images;
    }

    public final String getLynxUrl() {
        return this.lynxUrl;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTittle() {
        return this.tittle;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{guideType=");
        sb.append(this.guideType);
        sb.append(", tittle=");
        sb.append(this.tittle);
        sb.append(", button=");
        sb.append(this.button);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", lynxUrl=");
        sb.append(this.lynxUrl);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setBannerSchema(String str) {
        this.bannerSchema = str;
    }

    public final void setBannerTitle(String str) {
        this.bannerTitle = str;
    }

    public final void setButton(String str) {
        this.button = str;
    }

    public final void setDataFrom(int i) {
        this.dataFrom = i;
    }

    public final void setFirstShowTime(Integer num) {
        this.firstShowTime = num;
    }

    public final void setFrequency(MovingGuideFrequency movingGuideFrequency) {
        this.frequency = movingGuideFrequency;
    }

    public final void setGuideType(int i) {
        this.guideType = i;
    }

    public final void setImages(List<? extends UrlModel> list) {
        this.images = list;
    }

    public final void setLynxUrl(String str) {
        this.lynxUrl = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setTittle(String str) {
        this.tittle = str;
    }
}
