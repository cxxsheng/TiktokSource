package com.bytedance.android.shopping.anchorv4.nav;

import X.C337620D5h;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ShareMeta implements Serializable {
    public ECAdLogExtra adLogExtra;
    public String authorId;
    public String carrierSource;
    public String channelId;
    public Integer channelType;
    public final String clickFrom;

    @SerializedName("detail_url_without_scene_id")
    public final String detailUrlWithoutSceneId;

    @SerializedName("display_share_touch_point")
    public final Boolean displayShareTouchPoint;
    public String ecomSceneId;
    public String enterMethod;

    @SerializedName("first_image")
    public final ECUrlModel firstImage;
    public int followStatus;
    public boolean isLuban;
    public String itemId;
    public String liveRoomId;
    public String marketChannel;

    @SerializedName("meta_param_without_scene_id")
    public final String metaParamWithoutSceneId;

    @SerializedName("million_discount")
    public final boolean millionDiscount;

    @SerializedName("ngroup_buy_token")
    public final String ngroupBuyToken;
    public String productId;
    public long productMinPrice;
    public String promotionId;
    public long promotionSource;
    public String requestAdditions;
    public String secAuthorId;

    @SerializedName("share_button_animation")
    public final Integer shareButtonAnimation;
    public final String shareMonitorName;

    @SerializedName("share_panel_schema")
    public final String sharePanelSchema;

    @SerializedName("share_template")
    public final String shareTemplate;
    public String shopId;
    public String sourceMethod;
    public String sourcePage;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("visitor_count")
    public final int visitorCount;

    public final ShareMeta copy(String str, String str2, String str3, String str4, String str5, long j, String str6, String str7, int i, String str8, String str9, String str10, String str11, ECAdLogExtra eCAdLogExtra, boolean z, String str12, String str13, long j2, String str14, Integer num, String str15, String str16, ECUrlModel eCUrlModel, int i2, String str17, boolean z2, String str18, Integer num2, String str19, Boolean bool, String str20, String str21, String str22, String str23) {
        return new ShareMeta(str, str2, str3, str4, str5, j, str6, str7, i, str8, str9, str10, str11, eCAdLogExtra, z, str12, str13, j2, str14, num, str15, str16, eCUrlModel, i2, str17, z2, str18, num2, str19, bool, str20, str21, str22, str23);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareMeta)) {
            return false;
        }
        ShareMeta shareMeta = (ShareMeta) obj;
        return Intrinsics.areEqual(this.productId, shareMeta.productId) && Intrinsics.areEqual(this.promotionId, shareMeta.promotionId) && Intrinsics.areEqual(this.itemId, shareMeta.itemId) && Intrinsics.areEqual(this.authorId, shareMeta.authorId) && Intrinsics.areEqual(this.secAuthorId, shareMeta.secAuthorId) && this.promotionSource == shareMeta.promotionSource && Intrinsics.areEqual(this.shopId, shareMeta.shopId) && Intrinsics.areEqual(this.liveRoomId, shareMeta.liveRoomId) && this.followStatus == shareMeta.followStatus && Intrinsics.areEqual(this.sourcePage, shareMeta.sourcePage) && Intrinsics.areEqual(this.enterMethod, shareMeta.enterMethod) && Intrinsics.areEqual(this.sourceMethod, shareMeta.sourceMethod) && Intrinsics.areEqual(this.carrierSource, shareMeta.carrierSource) && Intrinsics.areEqual(this.adLogExtra, shareMeta.adLogExtra) && this.isLuban == shareMeta.isLuban && Intrinsics.areEqual(this.marketChannel, shareMeta.marketChannel) && Intrinsics.areEqual(this.requestAdditions, shareMeta.requestAdditions) && this.productMinPrice == shareMeta.productMinPrice && Intrinsics.areEqual(this.channelId, shareMeta.channelId) && Intrinsics.areEqual(this.channelType, shareMeta.channelType) && Intrinsics.areEqual(this.title, shareMeta.title) && Intrinsics.areEqual(this.shareTemplate, shareMeta.shareTemplate) && Intrinsics.areEqual(this.firstImage, shareMeta.firstImage) && this.visitorCount == shareMeta.visitorCount && Intrinsics.areEqual(this.metaParamWithoutSceneId, shareMeta.metaParamWithoutSceneId) && this.millionDiscount == shareMeta.millionDiscount && Intrinsics.areEqual(this.detailUrlWithoutSceneId, shareMeta.detailUrlWithoutSceneId) && Intrinsics.areEqual(this.shareButtonAnimation, shareMeta.shareButtonAnimation) && Intrinsics.areEqual(this.ngroupBuyToken, shareMeta.ngroupBuyToken) && Intrinsics.areEqual(this.displayShareTouchPoint, shareMeta.displayShareTouchPoint) && Intrinsics.areEqual(this.sharePanelSchema, shareMeta.sharePanelSchema) && Intrinsics.areEqual(this.shareMonitorName, shareMeta.shareMonitorName) && Intrinsics.areEqual(this.clickFrom, shareMeta.clickFrom) && Intrinsics.areEqual(this.ecomSceneId, shareMeta.ecomSceneId);
    }

    public int hashCode() {
        String str = this.productId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.promotionId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.itemId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.authorId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.secAuthorId;
        int iHashCode5 = str5 == null ? 0 : str5.hashCode();
        long j = this.promotionSource;
        int i = (((iHashCode4 + iHashCode5) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str6 = this.shopId;
        int iHashCode6 = (i + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.liveRoomId;
        int iHashCode7 = (((iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31) + this.followStatus) * 31;
        String str8 = this.sourcePage;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.enterMethod;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.sourceMethod;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.carrierSource;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        ECAdLogExtra eCAdLogExtra = this.adLogExtra;
        int iHashCode12 = (((iHashCode11 + (eCAdLogExtra == null ? 0 : eCAdLogExtra.hashCode())) * 31) + (this.isLuban ? 1231 : 1237)) * 31;
        String str12 = this.marketChannel;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.requestAdditions;
        int iHashCode14 = str13 == null ? 0 : str13.hashCode();
        long j2 = this.productMinPrice;
        int i2 = (((iHashCode13 + iHashCode14) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str14 = this.channelId;
        int iHashCode15 = (i2 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Integer num = this.channelType;
        int iHashCode16 = (iHashCode15 + (num == null ? 0 : num.hashCode())) * 31;
        String str15 = this.title;
        int iHashCode17 = (iHashCode16 + (str15 == null ? 0 : str15.hashCode())) * 31;
        String str16 = this.shareTemplate;
        int iHashCode18 = (iHashCode17 + (str16 == null ? 0 : str16.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.firstImage;
        int iHashCode19 = (((iHashCode18 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31) + this.visitorCount) * 31;
        String str17 = this.metaParamWithoutSceneId;
        int iHashCode20 = (((iHashCode19 + (str17 == null ? 0 : str17.hashCode())) * 31) + (this.millionDiscount ? 1231 : 1237)) * 31;
        String str18 = this.detailUrlWithoutSceneId;
        int iHashCode21 = (iHashCode20 + (str18 == null ? 0 : str18.hashCode())) * 31;
        Integer num2 = this.shareButtonAnimation;
        int iHashCode22 = (iHashCode21 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str19 = this.ngroupBuyToken;
        int iHashCode23 = (iHashCode22 + (str19 == null ? 0 : str19.hashCode())) * 31;
        Boolean bool = this.displayShareTouchPoint;
        int iHashCode24 = (iHashCode23 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str20 = this.sharePanelSchema;
        int iHashCode25 = (iHashCode24 + (str20 == null ? 0 : str20.hashCode())) * 31;
        String str21 = this.shareMonitorName;
        int iHashCode26 = (iHashCode25 + (str21 == null ? 0 : str21.hashCode())) * 31;
        String str22 = this.clickFrom;
        int iHashCode27 = (iHashCode26 + (str22 == null ? 0 : str22.hashCode())) * 31;
        String str23 = this.ecomSceneId;
        return iHashCode27 + (str23 != null ? str23.hashCode() : 0);
    }

    public String toString() {
        return "ShareMeta(productId=" + this.productId + ", promotionId=" + this.promotionId + ", itemId=" + this.itemId + ", authorId=" + this.authorId + ", secAuthorId=" + this.secAuthorId + ", promotionSource=" + this.promotionSource + ", shopId=" + this.shopId + ", liveRoomId=" + this.liveRoomId + ", followStatus=" + this.followStatus + ", sourcePage=" + this.sourcePage + ", enterMethod=" + this.enterMethod + ", sourceMethod=" + this.sourceMethod + ", carrierSource=" + this.carrierSource + ", adLogExtra=" + this.adLogExtra + ", isLuban=" + this.isLuban + ", marketChannel=" + this.marketChannel + ", requestAdditions=" + this.requestAdditions + ", productMinPrice=" + this.productMinPrice + ", channelId=" + this.channelId + ", channelType=" + this.channelType + ", title=" + this.title + ", shareTemplate=" + this.shareTemplate + ", firstImage=" + this.firstImage + ", visitorCount=" + this.visitorCount + ", metaParamWithoutSceneId=" + this.metaParamWithoutSceneId + ", millionDiscount=" + this.millionDiscount + ", detailUrlWithoutSceneId=" + this.detailUrlWithoutSceneId + ", shareButtonAnimation=" + this.shareButtonAnimation + ", ngroupBuyToken=" + this.ngroupBuyToken + ", displayShareTouchPoint=" + this.displayShareTouchPoint + ", sharePanelSchema=" + this.sharePanelSchema + ", shareMonitorName=" + this.shareMonitorName + ", clickFrom=" + this.clickFrom + ", ecomSceneId=" + this.ecomSceneId + ')';
    }

    public final ECAdLogExtra getAdLogExtra() {
        return this.adLogExtra;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getCarrierSource() {
        return this.carrierSource;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final Integer getChannelType() {
        return this.channelType;
    }

    public final String getClickFrom() {
        return this.clickFrom;
    }

    public final String getDetailUrlWithoutSceneId() {
        return this.detailUrlWithoutSceneId;
    }

    public final Boolean getDisplayShareTouchPoint() {
        return this.displayShareTouchPoint;
    }

    public final String getEcomSceneId() {
        return this.ecomSceneId;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final ECUrlModel getFirstImage() {
        return this.firstImage;
    }

    public final int getFollowStatus() {
        return this.followStatus;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getLiveRoomId() {
        return this.liveRoomId;
    }

    public final String getMarketChannel() {
        return this.marketChannel;
    }

    public final String getMetaParamWithoutSceneId() {
        return this.metaParamWithoutSceneId;
    }

    public final boolean getMillionDiscount() {
        return this.millionDiscount;
    }

    public final String getNgroupBuyToken() {
        return this.ngroupBuyToken;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final long getProductMinPrice() {
        return this.productMinPrice;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final long getPromotionSource() {
        return this.promotionSource;
    }

    public final String getRequestAdditions() {
        return this.requestAdditions;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final Integer getShareButtonAnimation() {
        return this.shareButtonAnimation;
    }

    public final String getShareMonitorName() {
        return this.shareMonitorName;
    }

    public final String getSharePanelSchema() {
        return this.sharePanelSchema;
    }

    public final String getShareTemplate() {
        return this.shareTemplate;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final String getSourceMethod() {
        return this.sourceMethod;
    }

    public final String getSourcePage() {
        return this.sourcePage;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getVisitorCount() {
        return this.visitorCount;
    }

    public final boolean isLuban() {
        return this.isLuban;
    }

    public ShareMeta() {
        this(null, null, null, null, null, 0L, null, null, 0, null, null, null, null, null, false, null, null, 0L, null, 0, null, null, null, 0, null, false, null, null, null, null, null, null, "product_detail", "");
    }

    public final void setAdLogExtra(ECAdLogExtra eCAdLogExtra) {
        this.adLogExtra = eCAdLogExtra;
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setCarrierSource(String str) {
        this.carrierSource = str;
    }

    public final void setChannelId(String str) {
        this.channelId = str;
    }

    public final void setChannelType(Integer num) {
        this.channelType = num;
    }

    public final void setEcomSceneId(String str) {
        this.ecomSceneId = str;
    }

    public final void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public final void setFollowStatus(int i) {
        this.followStatus = i;
    }

    public final void setItemId(String str) {
        this.itemId = str;
    }

    public final void setLiveRoomId(String str) {
        this.liveRoomId = str;
    }

    public final void setLuban(boolean z) {
        this.isLuban = z;
    }

    public final void setMarketChannel(String str) {
        this.marketChannel = str;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setProductMinPrice(long j) {
        this.productMinPrice = j;
    }

    public final void setPromotionId(String str) {
        this.promotionId = str;
    }

    public final void setPromotionSource(long j) {
        this.promotionSource = j;
    }

    public final void setRequestAdditions(String str) {
        this.requestAdditions = str;
    }

    public final void setSecAuthorId(String str) {
        this.secAuthorId = str;
    }

    public final void setShopId(String str) {
        this.shopId = str;
    }

    public final void setSourceMethod(String str) {
        this.sourceMethod = str;
    }

    public final void setSourcePage(String str) {
        this.sourcePage = str;
    }

    public final ShareMeta fillCommonMeta(CommonMeta commonMeta) {
        String productId;
        String promotionId;
        String itemId;
        String authorId;
        String secAuthorId;
        Long lValueOf;
        String shopId;
        String liveRoomId;
        Integer numValueOf;
        String sourcePage;
        String enterMethod;
        String sourceMethod;
        String carrierSource;
        ECAdLogExtra adLogExtra;
        Boolean boolValueOf;
        String marketingChannel;
        String requestAdditions;
        Long productMinPrice;
        String channelId;
        String ecomSceneId;
        Integer channelType = null;
        if (commonMeta != null) {
            productId = commonMeta.getProductId();
        } else {
            productId = null;
        }
        this.productId = productId;
        if (commonMeta != null) {
            promotionId = commonMeta.getPromotionId();
        } else {
            promotionId = null;
        }
        this.promotionId = promotionId;
        if (commonMeta != null) {
            itemId = commonMeta.getItemId();
        } else {
            itemId = null;
        }
        this.itemId = itemId;
        if (commonMeta != null) {
            authorId = commonMeta.getAuthorId();
        } else {
            authorId = null;
        }
        this.authorId = authorId;
        if (commonMeta != null) {
            secAuthorId = commonMeta.getSecAuthorId();
        } else {
            secAuthorId = null;
        }
        this.secAuthorId = secAuthorId;
        if (commonMeta != null) {
            lValueOf = Long.valueOf(commonMeta.getPromotionSource());
        } else {
            lValueOf = null;
        }
        this.promotionSource = C337620D5h.LJII(lValueOf);
        if (commonMeta != null) {
            shopId = commonMeta.getShopId();
        } else {
            shopId = null;
        }
        this.shopId = shopId;
        if (commonMeta != null) {
            liveRoomId = commonMeta.getLiveRoomId();
        } else {
            liveRoomId = null;
        }
        this.liveRoomId = liveRoomId;
        if (commonMeta != null) {
            numValueOf = Integer.valueOf(commonMeta.getFollowStatus());
        } else {
            numValueOf = null;
        }
        this.followStatus = C337620D5h.LJI(numValueOf);
        if (commonMeta != null) {
            sourcePage = commonMeta.getSourcePage();
        } else {
            sourcePage = null;
        }
        this.sourcePage = sourcePage;
        if (commonMeta != null) {
            enterMethod = commonMeta.getEnterMethod();
        } else {
            enterMethod = null;
        }
        this.enterMethod = enterMethod;
        if (commonMeta != null) {
            sourceMethod = commonMeta.getSourceMethod();
        } else {
            sourceMethod = null;
        }
        this.sourceMethod = sourceMethod;
        if (commonMeta != null) {
            carrierSource = commonMeta.getCarrierSource();
        } else {
            carrierSource = null;
        }
        this.carrierSource = carrierSource;
        if (commonMeta != null) {
            adLogExtra = commonMeta.getAdLogExtra();
        } else {
            adLogExtra = null;
        }
        this.adLogExtra = adLogExtra;
        if (commonMeta != null) {
            boolValueOf = Boolean.valueOf(commonMeta.isLuban());
        } else {
            boolValueOf = null;
        }
        this.isLuban = C337620D5h.LJIIIIZZ(boolValueOf);
        if (commonMeta != null) {
            marketingChannel = commonMeta.getMarketingChannel();
        } else {
            marketingChannel = null;
        }
        this.marketChannel = marketingChannel;
        if (commonMeta != null) {
            requestAdditions = commonMeta.getRequestAdditions();
        } else {
            requestAdditions = null;
        }
        this.requestAdditions = requestAdditions;
        if (commonMeta != null) {
            productMinPrice = commonMeta.getProductMinPrice();
        } else {
            productMinPrice = null;
        }
        this.productMinPrice = C337620D5h.LJII(productMinPrice);
        if (commonMeta != null) {
            channelId = commonMeta.getChannelId();
        } else {
            channelId = null;
        }
        String str = "";
        if (channelId == null) {
            channelId = "";
        }
        this.channelId = channelId;
        if (commonMeta != null) {
            channelType = commonMeta.getChannelType();
        }
        this.channelType = channelType;
        if (commonMeta != null && (ecomSceneId = commonMeta.getEcomSceneId()) != null) {
            str = ecomSceneId;
        }
        this.ecomSceneId = str;
        return this;
    }

    public ShareMeta(String str, String str2, String str3, String str4, String str5, long j, String str6, String str7, int i, String str8, String str9, String str10, String str11, ECAdLogExtra eCAdLogExtra, boolean z, String str12, String str13, long j2, String str14, Integer num, String str15, String str16, ECUrlModel eCUrlModel, int i2, String str17, boolean z2, String str18, Integer num2, String str19, Boolean bool, String str20, String str21, String str22, String str23) {
        this.productId = str;
        this.promotionId = str2;
        this.itemId = str3;
        this.authorId = str4;
        this.secAuthorId = str5;
        this.promotionSource = j;
        this.shopId = str6;
        this.liveRoomId = str7;
        this.followStatus = i;
        this.sourcePage = str8;
        this.enterMethod = str9;
        this.sourceMethod = str10;
        this.carrierSource = str11;
        this.adLogExtra = eCAdLogExtra;
        this.isLuban = z;
        this.marketChannel = str12;
        this.requestAdditions = str13;
        this.productMinPrice = j2;
        this.channelId = str14;
        this.channelType = num;
        this.title = str15;
        this.shareTemplate = str16;
        this.firstImage = eCUrlModel;
        this.visitorCount = i2;
        this.metaParamWithoutSceneId = str17;
        this.millionDiscount = z2;
        this.detailUrlWithoutSceneId = str18;
        this.shareButtonAnimation = num2;
        this.ngroupBuyToken = str19;
        this.displayShareTouchPoint = bool;
        this.sharePanelSchema = str20;
        this.shareMonitorName = str21;
        this.clickFrom = str22;
        this.ecomSceneId = str23;
    }
}
