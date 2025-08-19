package com.bytedance.android.shopping.anchorv4.bottom;

import com.bytedance.android.ec.common.api.AddCartListener;
import com.bytedance.android.shopping.anchorv4.dto.elements.ToastElement;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.google.gson.annotations.SerializedName;
import com.google.gson.internal.LinkedTreeMap;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AddCartMeta implements Serializable {

    @SerializedName("add_cart_animation_style")
    public final int addCartAnimationStyle;

    @SerializedName("add_cart_animation_v2")
    public final boolean addCartAnimationV2;

    @SerializedName("add_cart_cover")
    public final String addCartCover;
    public AddCartListener addCartListener;

    @SerializedName("add_cart_success_schema")
    public final String addCartPopupSchema;

    @SerializedName("add_cart_success_toast")
    public final ToastElement addCartToast;

    @SerializedName("add_cart_without_commonskus")
    public Integer addCartWithoutCommonskus;
    public String authorId;

    @SerializedName("biz_campaign_type")
    public String bizCampaignType;

    @SerializedName("cart_business_line_id")
    public int cartBusinessLineId;

    @SerializedName("channel_id")
    public String channelId;

    @SerializedName("channel_type")
    public Integer channelType;
    public Integer comboNum;

    @SerializedName("is_group_buy")
    public final boolean isGroupingBuy;
    public String itemId;
    public String liveRoomId;
    public String marketChannel;
    public String originId;
    public String originType;
    public String productId;
    public String promotionId;
    public long promotionSource;

    @SerializedName("receive_address_id")
    public final String receiveAddressId;
    public String secAuthorId;

    @SerializedName("set_cart_gray")
    public final boolean setCartGrey;
    public String shopId;

    @SerializedName("sku_id")
    public String skuId;
    public String trackExtra;

    @SerializedName("add_cart_track_meta")
    public LinkedTreeMap<String, Object> trackMeta;
    public Map<String, ? extends Object> trackServerMeta;
    public boolean withAddCartGuide;

    public final AddCartMeta copy(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, AddCartListener addCartListener, boolean z, Integer num, Map<String, ? extends Object> map, int i, boolean z2, String str12, boolean z3, boolean z4, String str13, ToastElement toastElement, String str14, String str15, Integer num2, String str16, Integer num3, String str17, int i2, LinkedTreeMap<String, Object> linkedTreeMap) {
        return new AddCartMeta(j, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, addCartListener, z, num, map, i, z2, str12, z3, z4, str13, toastElement, str14, str15, num2, str16, num3, str17, i2, linkedTreeMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AddCartMeta)) {
            return false;
        }
        AddCartMeta addCartMeta = (AddCartMeta) obj;
        return this.promotionSource == addCartMeta.promotionSource && Intrinsics.areEqual(this.productId, addCartMeta.productId) && Intrinsics.areEqual(this.promotionId, addCartMeta.promotionId) && Intrinsics.areEqual(this.originType, addCartMeta.originType) && Intrinsics.areEqual(this.originId, addCartMeta.originId) && Intrinsics.areEqual(this.authorId, addCartMeta.authorId) && Intrinsics.areEqual(this.secAuthorId, addCartMeta.secAuthorId) && Intrinsics.areEqual(this.liveRoomId, addCartMeta.liveRoomId) && Intrinsics.areEqual(this.shopId, addCartMeta.shopId) && Intrinsics.areEqual(this.trackExtra, addCartMeta.trackExtra) && Intrinsics.areEqual(this.marketChannel, addCartMeta.marketChannel) && Intrinsics.areEqual(this.itemId, addCartMeta.itemId) && Intrinsics.areEqual(this.addCartListener, addCartMeta.addCartListener) && this.withAddCartGuide == addCartMeta.withAddCartGuide && Intrinsics.areEqual(this.comboNum, addCartMeta.comboNum) && Intrinsics.areEqual(this.trackServerMeta, addCartMeta.trackServerMeta) && this.addCartAnimationStyle == addCartMeta.addCartAnimationStyle && this.addCartAnimationV2 == addCartMeta.addCartAnimationV2 && Intrinsics.areEqual(this.addCartCover, addCartMeta.addCartCover) && this.setCartGrey == addCartMeta.setCartGrey && this.isGroupingBuy == addCartMeta.isGroupingBuy && Intrinsics.areEqual(this.receiveAddressId, addCartMeta.receiveAddressId) && Intrinsics.areEqual(this.addCartToast, addCartMeta.addCartToast) && Intrinsics.areEqual(this.addCartPopupSchema, addCartMeta.addCartPopupSchema) && Intrinsics.areEqual(this.channelId, addCartMeta.channelId) && Intrinsics.areEqual(this.channelType, addCartMeta.channelType) && Intrinsics.areEqual(this.bizCampaignType, addCartMeta.bizCampaignType) && Intrinsics.areEqual(this.addCartWithoutCommonskus, addCartMeta.addCartWithoutCommonskus) && Intrinsics.areEqual(this.skuId, addCartMeta.skuId) && this.cartBusinessLineId == addCartMeta.cartBusinessLineId && Intrinsics.areEqual(this.trackMeta, addCartMeta.trackMeta);
    }

    public int hashCode() {
        long j = this.promotionSource;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.productId;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.promotionId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.originType;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.originId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.authorId;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.secAuthorId;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.liveRoomId;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.shopId;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.trackExtra;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.marketChannel;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.itemId;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        AddCartListener addCartListener = this.addCartListener;
        int iHashCode12 = (((iHashCode11 + (addCartListener == null ? 0 : addCartListener.hashCode())) * 31) + (this.withAddCartGuide ? 1231 : 1237)) * 31;
        Integer num = this.comboNum;
        int iHashCode13 = (iHashCode12 + (num == null ? 0 : num.hashCode())) * 31;
        Map<String, ? extends Object> map = this.trackServerMeta;
        int iHashCode14 = (((((iHashCode13 + (map == null ? 0 : map.hashCode())) * 31) + this.addCartAnimationStyle) * 31) + (this.addCartAnimationV2 ? 1231 : 1237)) * 31;
        String str12 = this.addCartCover;
        int iHashCode15 = (((((iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31) + (this.setCartGrey ? 1231 : 1237)) * 31) + (this.isGroupingBuy ? 1231 : 1237)) * 31;
        String str13 = this.receiveAddressId;
        int iHashCode16 = (iHashCode15 + (str13 == null ? 0 : str13.hashCode())) * 31;
        ToastElement toastElement = this.addCartToast;
        int iHashCode17 = (iHashCode16 + (toastElement == null ? 0 : toastElement.hashCode())) * 31;
        String str14 = this.addCartPopupSchema;
        int iHashCode18 = (iHashCode17 + (str14 == null ? 0 : str14.hashCode())) * 31;
        String str15 = this.channelId;
        int iHashCode19 = (iHashCode18 + (str15 == null ? 0 : str15.hashCode())) * 31;
        Integer num2 = this.channelType;
        int iHashCode20 = (iHashCode19 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str16 = this.bizCampaignType;
        int iHashCode21 = (iHashCode20 + (str16 == null ? 0 : str16.hashCode())) * 31;
        Integer num3 = this.addCartWithoutCommonskus;
        int iHashCode22 = (iHashCode21 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str17 = this.skuId;
        int iHashCode23 = (((iHashCode22 + (str17 == null ? 0 : str17.hashCode())) * 31) + this.cartBusinessLineId) * 31;
        LinkedTreeMap<String, Object> linkedTreeMap = this.trackMeta;
        return iHashCode23 + (linkedTreeMap != null ? linkedTreeMap.hashCode() : 0);
    }

    public String toString() {
        return "AddCartMeta(promotionSource=" + this.promotionSource + ", productId=" + this.productId + ", promotionId=" + this.promotionId + ", originType=" + this.originType + ", originId=" + this.originId + ", authorId=" + this.authorId + ", secAuthorId=" + this.secAuthorId + ", liveRoomId=" + this.liveRoomId + ", shopId=" + this.shopId + ", trackExtra=" + this.trackExtra + ", marketChannel=" + this.marketChannel + ", itemId=" + this.itemId + ", addCartListener=" + this.addCartListener + ", withAddCartGuide=" + this.withAddCartGuide + ", comboNum=" + this.comboNum + ", trackServerMeta=" + this.trackServerMeta + ", addCartAnimationStyle=" + this.addCartAnimationStyle + ", addCartAnimationV2=" + this.addCartAnimationV2 + ", addCartCover=" + this.addCartCover + ", setCartGrey=" + this.setCartGrey + ", isGroupingBuy=" + this.isGroupingBuy + ", receiveAddressId=" + this.receiveAddressId + ", addCartToast=" + this.addCartToast + ", addCartPopupSchema=" + this.addCartPopupSchema + ", channelId=" + this.channelId + ", channelType=" + this.channelType + ", bizCampaignType=" + this.bizCampaignType + ", addCartWithoutCommonskus=" + this.addCartWithoutCommonskus + ", skuId=" + this.skuId + ", cartBusinessLineId=" + this.cartBusinessLineId + ", trackMeta=" + this.trackMeta + ')';
    }

    public final int getAddCartAnimationStyle() {
        return this.addCartAnimationStyle;
    }

    public final boolean getAddCartAnimationV2() {
        return this.addCartAnimationV2;
    }

    public final String getAddCartCover() {
        return this.addCartCover;
    }

    public final AddCartListener getAddCartListener() {
        return this.addCartListener;
    }

    public final String getAddCartPopupSchema() {
        return this.addCartPopupSchema;
    }

    public final ToastElement getAddCartToast() {
        return this.addCartToast;
    }

    public final Integer getAddCartWithoutCommonskus() {
        return this.addCartWithoutCommonskus;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getBizCampaignType() {
        return this.bizCampaignType;
    }

    public final int getCartBusinessLineId() {
        return this.cartBusinessLineId;
    }

    public final String getChannelId() {
        return this.channelId;
    }

    public final Integer getChannelType() {
        return this.channelType;
    }

    public final Integer getComboNum() {
        return this.comboNum;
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

    public final String getOriginId() {
        return this.originId;
    }

    public final String getOriginType() {
        return this.originType;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final long getPromotionSource() {
        return this.promotionSource;
    }

    public final String getReceiveAddressId() {
        return this.receiveAddressId;
    }

    public final String getSecAuthorId() {
        return this.secAuthorId;
    }

    public final boolean getSetCartGrey() {
        return this.setCartGrey;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public final String getTrackExtra() {
        return this.trackExtra;
    }

    public final LinkedTreeMap<String, Object> getTrackMeta() {
        return this.trackMeta;
    }

    public final Map<String, Object> getTrackServerMeta() {
        return this.trackServerMeta;
    }

    public final boolean getWithAddCartGuide() {
        return this.withAddCartGuide;
    }

    public final boolean isGroupingBuy() {
        return this.isGroupingBuy;
    }

    public AddCartMeta() {
        this(0L, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, 0, false, null, false, false, null, null, null, null, 0, null, 0, null, 0, null);
    }

    public final void setAddCartListener(AddCartListener addCartListener) {
        this.addCartListener = addCartListener;
    }

    public final void setAddCartWithoutCommonskus(Integer num) {
        this.addCartWithoutCommonskus = num;
    }

    public final void setAuthorId(String str) {
        this.authorId = str;
    }

    public final void setBizCampaignType(String str) {
        this.bizCampaignType = str;
    }

    public final void setCartBusinessLineId(int i) {
        this.cartBusinessLineId = i;
    }

    public final void setChannelId(String str) {
        this.channelId = str;
    }

    public final void setChannelType(Integer num) {
        this.channelType = num;
    }

    public final void setComboNum(Integer num) {
        this.comboNum = num;
    }

    public final void setItemId(String str) {
        this.itemId = str;
    }

    public final void setLiveRoomId(String str) {
        this.liveRoomId = str;
    }

    public final void setMarketChannel(String str) {
        this.marketChannel = str;
    }

    public final void setOriginId(String str) {
        this.originId = str;
    }

    public final void setOriginType(String str) {
        this.originType = str;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setPromotionId(String str) {
        this.promotionId = str;
    }

    public final void setPromotionSource(long j) {
        this.promotionSource = j;
    }

    public final void setSecAuthorId(String str) {
        this.secAuthorId = str;
    }

    public final void setShopId(String str) {
        this.shopId = str;
    }

    public final void setSkuId(String str) {
        this.skuId = str;
    }

    public final void setTrackExtra(String str) {
        this.trackExtra = str;
    }

    public final void setTrackMeta(LinkedTreeMap<String, Object> linkedTreeMap) {
        this.trackMeta = linkedTreeMap;
    }

    public final void setTrackServerMeta(Map<String, ? extends Object> map) {
        this.trackServerMeta = map;
    }

    public final void setWithAddCartGuide(boolean z) {
        this.withAddCartGuide = z;
    }

    public final AddCartMeta fillCommonMeta(CommonMeta commonMeta) {
        Long lValueOf;
        String productId;
        String promotionId;
        String originType;
        String originId;
        String authorId;
        String secAuthorId;
        String liveRoomId;
        String shopId;
        String trackExtra;
        String marketingChannel;
        String itemId;
        String channelId;
        Integer channelType = null;
        if (commonMeta != null && (lValueOf = Long.valueOf(commonMeta.getPromotionSource())) != null) {
            this.promotionSource = lValueOf.longValue();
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
                originType = commonMeta.getOriginType();
            } else {
                originType = null;
            }
            this.originType = originType;
            if (commonMeta != null) {
                originId = commonMeta.getOriginId();
            } else {
                originId = null;
            }
            this.originId = originId;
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
                liveRoomId = commonMeta.getLiveRoomId();
            } else {
                liveRoomId = null;
            }
            this.liveRoomId = liveRoomId;
            if (commonMeta != null) {
                shopId = commonMeta.getShopId();
            } else {
                shopId = null;
            }
            this.shopId = shopId;
            if (commonMeta != null) {
                trackExtra = commonMeta.getTrackExtra();
            } else {
                trackExtra = null;
            }
            this.trackExtra = trackExtra;
            if (commonMeta != null) {
                marketingChannel = commonMeta.getMarketingChannel();
            } else {
                marketingChannel = null;
            }
            this.marketChannel = marketingChannel;
            if (commonMeta != null) {
                itemId = commonMeta.getItemId();
            } else {
                itemId = null;
            }
            this.itemId = itemId;
            if (commonMeta != null) {
                channelId = commonMeta.getChannelId();
            } else {
                channelId = null;
            }
            this.channelId = channelId;
            if (commonMeta != null) {
                channelType = commonMeta.getChannelType();
            }
            this.channelType = channelType;
            return this;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    public AddCartMeta(long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, AddCartListener addCartListener, boolean z, Integer num, Map<String, ? extends Object> map, int i, boolean z2, String str12, boolean z3, boolean z4, String str13, ToastElement toastElement, String str14, String str15, Integer num2, String str16, Integer num3, String str17, int i2, LinkedTreeMap<String, Object> linkedTreeMap) {
        this.promotionSource = j;
        this.productId = str;
        this.promotionId = str2;
        this.originType = str3;
        this.originId = str4;
        this.authorId = str5;
        this.secAuthorId = str6;
        this.liveRoomId = str7;
        this.shopId = str8;
        this.trackExtra = str9;
        this.marketChannel = str10;
        this.itemId = str11;
        this.addCartListener = addCartListener;
        this.withAddCartGuide = z;
        this.comboNum = num;
        this.trackServerMeta = map;
        this.addCartAnimationStyle = i;
        this.addCartAnimationV2 = z2;
        this.addCartCover = str12;
        this.setCartGrey = z3;
        this.isGroupingBuy = z4;
        this.receiveAddressId = str13;
        this.addCartToast = toastElement;
        this.addCartPopupSchema = str14;
        this.channelId = str15;
        this.channelType = num2;
        this.bizCampaignType = str16;
        this.addCartWithoutCommonskus = num3;
        this.skuId = str17;
        this.cartBusinessLineId = i2;
        this.trackMeta = linkedTreeMap;
    }
}
