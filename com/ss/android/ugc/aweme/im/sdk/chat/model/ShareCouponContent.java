package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1740710vI2;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;

/* loaded from: classes6.dex */
public class ShareCouponContent extends BaseContent {

    @SerializedName("activity_id")
    public String activityId;

    @SerializedName("coupon_desc")
    public String couponDesc;

    @SerializedName("coupon_id")
    public String couponId;

    @SerializedName("merchant_icon_url")
    public UrlModel merchantIconUrl;

    @SerializedName("poi_id")
    public String poiId;

    @SerializedName("poi_name")
    public String poiName;

    public String getActivityId() {
        return this.activityId;
    }

    public String getCouponDesc() {
        return this.couponDesc;
    }

    public String getCouponId() {
        return this.couponId;
    }

    public UrlModel getMerchantIconUrl() {
        return this.merchantIconUrl;
    }

    public String getPoiId() {
        return this.poiId;
    }

    public String getPoiName() {
        return this.poiName;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType("coupon");
        builder.LIZ(this.couponDesc);
        SharePackage sharePackage = new SharePackage(builder);
        Bundle extras = sharePackage.getExtras();
        extras.putSerializable("video_cover", this.merchantIconUrl);
        extras.putString("share_text", String.format(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f111f98), this.poiName, this.couponDesc));
        return sharePackage;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114655));
            sb.append(" ");
            sb.append(this.poiName);
            return StringBuilderCache.release(sb);
        }
        if (IMShareMsgHintV2OptExp.LIZJ()) {
            return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114655);
        }
        return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114654, this.poiName);
    }

    public void setActivityId(String str) {
        this.activityId = str;
    }

    public void setCouponDesc(String str) {
        this.couponDesc = str;
    }

    public void setCouponId(String str) {
        this.couponId = str;
    }

    public void setMerchantIconUrl(UrlModel urlModel) {
        this.merchantIconUrl = urlModel;
    }

    public void setPoiId(String str) {
        this.poiId = str;
    }

    public void setPoiName(String str) {
        this.poiName = str;
    }

    public static ShareCouponContent fromSharePackage(SharePackage sharePackage) {
        ShareCouponContent shareCouponContent = new ShareCouponContent();
        Serializable serializable = sharePackage.getExtras().getSerializable("video_cover");
        String string = sharePackage.getExtras().getString("poi_id");
        String string2 = sharePackage.getExtras().getString("poi_name");
        String string3 = sharePackage.getExtras().getString("activity_id");
        String string4 = sharePackage.getExtras().getString("coupon_desc");
        String string5 = sharePackage.getExtras().getString("coupon_id");
        if (serializable instanceof UrlModel) {
            shareCouponContent.merchantIconUrl = (UrlModel) serializable;
        }
        shareCouponContent.poiId = string;
        shareCouponContent.poiName = string2;
        shareCouponContent.activityId = string3;
        shareCouponContent.couponDesc = string4;
        shareCouponContent.couponId = string5;
        return shareCouponContent;
    }
}
