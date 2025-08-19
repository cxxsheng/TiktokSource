package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes22.dex */
public class AwemeFEConfigs {

    @SerializedName("business_ec")
    public BusinessEC businessEc;

    @SerializedName("goods_report")
    public GoodsReport goodsReport;

    @SerializedName("link_plan")
    public LinkPlan linkPlan;

    @SerializedName("live")
    public ShopLiveConfig live;

    @SerializedName("mp_tab")
    public MpTab mpTab;

    @SerializedName("poi_error_report")
    public PoiConfig poiErrorReport;

    @SerializedName("seed_label")
    public String seedLabel;

    @SerializedName("seeding")
    public Seeding seeding;

    @SerializedName("star_atlas_order")
    public StarAtlasOrder starAtlasOrder;

    @SerializedName("video_auth")
    public VideoAuth videoAuth;

    public BusinessEC getBusinessEc() throws NullValueException {
        BusinessEC businessEC = this.businessEc;
        if (businessEC != null) {
            return businessEC;
        }
        throw new NullValueException();
    }

    public GoodsReport getGoodsReport() throws NullValueException {
        GoodsReport goodsReport = this.goodsReport;
        if (goodsReport != null) {
            return goodsReport;
        }
        throw new NullValueException();
    }

    public LinkPlan getLinkPlan() throws NullValueException {
        LinkPlan linkPlan = this.linkPlan;
        if (linkPlan != null) {
            return linkPlan;
        }
        throw new NullValueException();
    }

    public ShopLiveConfig getLive() throws NullValueException {
        ShopLiveConfig shopLiveConfig = this.live;
        if (shopLiveConfig != null) {
            return shopLiveConfig;
        }
        throw new NullValueException();
    }

    public MpTab getMpTab() throws NullValueException {
        MpTab mpTab = this.mpTab;
        if (mpTab != null) {
            return mpTab;
        }
        throw new NullValueException();
    }

    public PoiConfig getPoiErrorReport() throws NullValueException {
        PoiConfig poiConfig = this.poiErrorReport;
        if (poiConfig != null) {
            return poiConfig;
        }
        throw new NullValueException();
    }

    public String getSeedLabel() throws NullValueException {
        String str = this.seedLabel;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public Seeding getSeeding() throws NullValueException {
        Seeding seeding = this.seeding;
        if (seeding != null) {
            return seeding;
        }
        throw new NullValueException();
    }

    public StarAtlasOrder getStarAtlasOrder() throws NullValueException {
        StarAtlasOrder starAtlasOrder = this.starAtlasOrder;
        if (starAtlasOrder != null) {
            return starAtlasOrder;
        }
        throw new NullValueException();
    }

    public VideoAuth getVideoAuth() throws NullValueException {
        VideoAuth videoAuth = this.videoAuth;
        if (videoAuth != null) {
            return videoAuth;
        }
        throw new NullValueException();
    }
}
