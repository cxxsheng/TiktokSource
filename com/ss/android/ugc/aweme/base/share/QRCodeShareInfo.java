package com.ss.android.ugc.aweme.base.share;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class QRCodeShareInfo implements Serializable {

    @SerializedName("backgroud_image")
    public UrlModel backgroudImage;

    @SerializedName("head_image")
    public UrlModel headImage;

    @SerializedName("head_image_masking_layer")
    public UrlModel headImageMaskingLayer;

    @SerializedName("icon")
    public UrlModel icon;

    @SerializedName("poi_score")
    public String poiScore;

    @SerializedName("style")
    public int style;

    @SerializedName("template_url")
    public String templateUrl;

    public final UrlModel getBackgroudImage() {
        return this.backgroudImage;
    }

    public final UrlModel getHeadImage() {
        return this.headImage;
    }

    public final UrlModel getHeadImageMaskingLayer() {
        return this.headImageMaskingLayer;
    }

    public final UrlModel getIcon() {
        return this.icon;
    }

    public final String getPoiScore() {
        return this.poiScore;
    }

    public final int getStyle() {
        return this.style;
    }

    public final String getTemplateUrl() {
        return this.templateUrl;
    }

    public final void setBackgroudImage(UrlModel urlModel) {
        this.backgroudImage = urlModel;
    }

    public final void setHeadImage(UrlModel urlModel) {
        this.headImage = urlModel;
    }

    public final void setHeadImageMaskingLayer(UrlModel urlModel) {
        this.headImageMaskingLayer = urlModel;
    }

    public final void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public final void setPoiScore(String str) {
        this.poiScore = str;
    }

    public final void setStyle(int i) {
        this.style = i;
    }

    public final void setTemplateUrl(String str) {
        this.templateUrl = str;
    }
}
