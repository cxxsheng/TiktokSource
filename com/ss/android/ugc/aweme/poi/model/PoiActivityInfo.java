package com.ss.android.ugc.aweme.poi.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponInfo;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes38.dex */
public class PoiActivityInfo implements Serializable {

    @SerializedName("ad_card")
    public AdCard adCard;
    public int adSrc;

    @SerializedName("coupon")
    public CouponInfo couponInfo;

    @SerializedName("coupon_type")
    public int couponType;

    public AdCard getAdCard() {
        return this.adCard;
    }

    public int getAdSrc() {
        return this.adSrc;
    }

    public CouponInfo getCouponInfo() {
        return this.couponInfo;
    }

    public int getCouponType() {
        return this.couponType;
    }

    public void parseRawData() {
        AdCard adCard = this.adCard;
        if (adCard != null) {
            adCard.parseRawData();
        }
    }

    public List<AwemeRawAd> getAwemeRawAds() {
        AdCard adCard = this.adCard;
        if (adCard != null) {
            return adCard.getAwemeAds();
        }
        return null;
    }

    public void setAdCard(AdCard adCard) {
        this.adCard = adCard;
    }

    public void setAdSrc(int i) {
        this.adSrc = i;
    }

    public void setCouponInfo(CouponInfo couponInfo) {
        this.couponInfo = couponInfo;
    }

    public void setCouponType(int i) {
        this.couponType = i;
    }

    public void setAwemeRawAds(List<AwemeRawAd> list) {
        AdCard adCard = this.adCard;
        if (adCard != null) {
            adCard.setAwemeRawAds(list);
        }
    }
}
