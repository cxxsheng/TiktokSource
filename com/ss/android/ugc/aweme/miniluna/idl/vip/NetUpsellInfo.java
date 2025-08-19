package com.ss.android.ugc.aweme.miniluna.idl.vip;

import X.C2195961AqF;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.UrlInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class NetUpsellInfo {
    public static final C2195961AqF Companion = new Object() { // from class: X.1AqF
    };

    @SerializedName("banner_v2")
    public final BannerV2 bannerV2;

    @SerializedName("bg_color")
    public final String bgColor;

    @SerializedName("bg_image")
    public final UrlInfo bgImage;

    @SerializedName("bottom_image")
    public final UrlInfo bottomImage;

    @SerializedName("btn_link")
    public final String btnLink;

    @SerializedName("btn_second_line_text")
    public String btnSecondLineText;

    @SerializedName("btn_text")
    public final String btnText;

    @SerializedName("btn_type_name")
    public final String btnTypeName;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("display_type")
    public final Integer displayType;

    @SerializedName("id")
    public String id;

    @SerializedName("image_banner_id")
    public final String imageBannerId;

    @SerializedName("jump_uri")
    public final String jumpUri;

    @SerializedName("more_upsells")
    public Map<String, NetUpsellInfo> moreUpsells;

    @SerializedName("page_name")
    public final String pageName;

    @SerializedName("popup_content")
    public final JsonElement popupContent;

    @SerializedName("popup_type")
    public final Integer popupType;

    @SerializedName("reward_ads_cold_start_style")
    public final String rewardAdsColdStartStyle;

    @SerializedName("reward_btn_text")
    public final String rewardBtnText;

    @SerializedName("sell_vip_type")
    public final String sellVipType;

    @SerializedName("sub_btn_link")
    public final String subBtnLink;

    @SerializedName("sub_btn_text")
    public final String subBtnText;

    @SerializedName("subtitle")
    public final String subtitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("to_purchase_offer")
    public final Offer toPurchaseOffer;

    @SerializedName("type")
    public final Integer type;

    @SerializedName("upsell_type")
    public final Integer upsellType;

    @SerializedName("upsell_url")
    public final String upsellUrl;

    public final NetUpsellInfo copy(String str, String str2, String str3, String str4, UrlInfo urlInfo, String str5, String str6, String str7, UrlInfo urlInfo2, String str8, String str9, Integer num, String str10, String str11, String str12, String str13, Integer num2, Integer num3, String str14, Offer offer, String str15, Integer num4, BannerV2 bannerV2, String str16, JsonElement jsonElement, String str17, Map<String, NetUpsellInfo> map, String str18) {
        return new NetUpsellInfo(str, str2, str3, str4, urlInfo, str5, str6, str7, urlInfo2, str8, str9, num, str10, str11, str12, str13, num2, num3, str14, offer, str15, num4, bannerV2, str16, jsonElement, str17, map, str18);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NetUpsellInfo)) {
            return false;
        }
        NetUpsellInfo netUpsellInfo = (NetUpsellInfo) obj;
        return Intrinsics.areEqual(this.title, netUpsellInfo.title) && Intrinsics.areEqual(this.subtitle, netUpsellInfo.subtitle) && Intrinsics.areEqual(this.content, netUpsellInfo.content) && Intrinsics.areEqual(this.bgColor, netUpsellInfo.bgColor) && Intrinsics.areEqual(this.bgImage, netUpsellInfo.bgImage) && Intrinsics.areEqual(this.btnText, netUpsellInfo.btnText) && Intrinsics.areEqual(this.btnLink, netUpsellInfo.btnLink) && Intrinsics.areEqual(this.jumpUri, netUpsellInfo.jumpUri) && Intrinsics.areEqual(this.bottomImage, netUpsellInfo.bottomImage) && Intrinsics.areEqual(this.btnTypeName, netUpsellInfo.btnTypeName) && Intrinsics.areEqual(this.pageName, netUpsellInfo.pageName) && Intrinsics.areEqual(this.popupType, netUpsellInfo.popupType) && Intrinsics.areEqual(this.imageBannerId, netUpsellInfo.imageBannerId) && Intrinsics.areEqual(this.sellVipType, netUpsellInfo.sellVipType) && Intrinsics.areEqual(this.subBtnText, netUpsellInfo.subBtnText) && Intrinsics.areEqual(this.subBtnLink, netUpsellInfo.subBtnLink) && Intrinsics.areEqual(this.displayType, netUpsellInfo.displayType) && Intrinsics.areEqual(this.upsellType, netUpsellInfo.upsellType) && Intrinsics.areEqual(this.rewardBtnText, netUpsellInfo.rewardBtnText) && Intrinsics.areEqual(this.toPurchaseOffer, netUpsellInfo.toPurchaseOffer) && Intrinsics.areEqual(this.upsellUrl, netUpsellInfo.upsellUrl) && Intrinsics.areEqual(this.type, netUpsellInfo.type) && Intrinsics.areEqual(this.bannerV2, netUpsellInfo.bannerV2) && Intrinsics.areEqual(this.rewardAdsColdStartStyle, netUpsellInfo.rewardAdsColdStartStyle) && Intrinsics.areEqual(this.popupContent, netUpsellInfo.popupContent) && Intrinsics.areEqual(this.id, netUpsellInfo.id) && Intrinsics.areEqual(this.moreUpsells, netUpsellInfo.moreUpsells) && Intrinsics.areEqual(this.btnSecondLineText, netUpsellInfo.btnSecondLineText);
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.subtitle;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.content;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.bgColor;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        UrlInfo urlInfo = this.bgImage;
        int iHashCode5 = (iHashCode4 + (urlInfo == null ? 0 : urlInfo.hashCode())) * 31;
        String str5 = this.btnText;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.btnLink;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.jumpUri;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        UrlInfo urlInfo2 = this.bottomImage;
        int iHashCode9 = (iHashCode8 + (urlInfo2 == null ? 0 : urlInfo2.hashCode())) * 31;
        String str8 = this.btnTypeName;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.pageName;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num = this.popupType;
        int iHashCode12 = (iHashCode11 + (num == null ? 0 : num.hashCode())) * 31;
        String str10 = this.imageBannerId;
        int iHashCode13 = (iHashCode12 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.sellVipType;
        int iHashCode14 = (iHashCode13 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.subBtnText;
        int iHashCode15 = (iHashCode14 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.subBtnLink;
        int iHashCode16 = (iHashCode15 + (str13 == null ? 0 : str13.hashCode())) * 31;
        Integer num2 = this.displayType;
        int iHashCode17 = (iHashCode16 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.upsellType;
        int iHashCode18 = (iHashCode17 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str14 = this.rewardBtnText;
        int iHashCode19 = (iHashCode18 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Offer offer = this.toPurchaseOffer;
        int iHashCode20 = (iHashCode19 + (offer == null ? 0 : offer.hashCode())) * 31;
        String str15 = this.upsellUrl;
        int iHashCode21 = (iHashCode20 + (str15 == null ? 0 : str15.hashCode())) * 31;
        Integer num4 = this.type;
        int iHashCode22 = (iHashCode21 + (num4 == null ? 0 : num4.hashCode())) * 31;
        BannerV2 bannerV2 = this.bannerV2;
        int iHashCode23 = (iHashCode22 + (bannerV2 == null ? 0 : bannerV2.hashCode())) * 31;
        String str16 = this.rewardAdsColdStartStyle;
        int iHashCode24 = (iHashCode23 + (str16 == null ? 0 : str16.hashCode())) * 31;
        JsonElement jsonElement = this.popupContent;
        int iHashCode25 = (iHashCode24 + (jsonElement == null ? 0 : jsonElement.hashCode())) * 31;
        String str17 = this.id;
        int iHashCode26 = (iHashCode25 + (str17 == null ? 0 : str17.hashCode())) * 31;
        Map<String, NetUpsellInfo> map = this.moreUpsells;
        int iHashCode27 = (iHashCode26 + (map == null ? 0 : map.hashCode())) * 31;
        String str18 = this.btnSecondLineText;
        return iHashCode27 + (str18 != null ? str18.hashCode() : 0);
    }

    public String toString() {
        return "NetUpsellInfo(title=" + this.title + ", subtitle=" + this.subtitle + ", content=" + this.content + ", bgColor=" + this.bgColor + ", bgImage=" + this.bgImage + ", btnText=" + this.btnText + ", btnLink=" + this.btnLink + ", jumpUri=" + this.jumpUri + ", bottomImage=" + this.bottomImage + ", btnTypeName=" + this.btnTypeName + ", pageName=" + this.pageName + ", popupType=" + this.popupType + ", imageBannerId=" + this.imageBannerId + ", sellVipType=" + this.sellVipType + ", subBtnText=" + this.subBtnText + ", subBtnLink=" + this.subBtnLink + ", displayType=" + this.displayType + ", upsellType=" + this.upsellType + ", rewardBtnText=" + this.rewardBtnText + ", toPurchaseOffer=" + this.toPurchaseOffer + ", upsellUrl=" + this.upsellUrl + ", type=" + this.type + ", bannerV2=" + this.bannerV2 + ", rewardAdsColdStartStyle=" + this.rewardAdsColdStartStyle + ", popupContent=" + this.popupContent + ", id=" + this.id + ", moreUpsells=" + this.moreUpsells + ", btnSecondLineText=" + this.btnSecondLineText + ')';
    }

    public final BannerV2 getBannerV2() {
        return this.bannerV2;
    }

    public final String getBgColor() {
        return this.bgColor;
    }

    public final UrlInfo getBgImage() {
        return this.bgImage;
    }

    public final UrlInfo getBottomImage() {
        return this.bottomImage;
    }

    public final String getBtnLink() {
        return this.btnLink;
    }

    public final String getBtnSecondLineText() {
        return this.btnSecondLineText;
    }

    public final String getBtnText() {
        return this.btnText;
    }

    public final String getBtnTypeName() {
        return this.btnTypeName;
    }

    public final String getContent() {
        return this.content;
    }

    public final Integer getDisplayType() {
        return this.displayType;
    }

    public final String getId() {
        return this.id;
    }

    public final String getImageBannerId() {
        return this.imageBannerId;
    }

    public final String getJumpUri() {
        return this.jumpUri;
    }

    public final Map<String, NetUpsellInfo> getMoreUpsells() {
        return this.moreUpsells;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final JsonElement getPopupContent() {
        return this.popupContent;
    }

    public final Integer getPopupType() {
        return this.popupType;
    }

    public final String getRewardAdsColdStartStyle() {
        return this.rewardAdsColdStartStyle;
    }

    public final String getRewardBtnText() {
        return this.rewardBtnText;
    }

    public final String getSellVipType() {
        return this.sellVipType;
    }

    public final String getSubBtnLink() {
        return this.subBtnLink;
    }

    public final String getSubBtnText() {
        return this.subBtnText;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Offer getToPurchaseOffer() {
        return this.toPurchaseOffer;
    }

    public final Integer getType() {
        return this.type;
    }

    public final Integer getUpsellType() {
        return this.upsellType;
    }

    public final String getUpsellUrl() {
        return this.upsellUrl;
    }

    public NetUpsellInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "", null, null);
    }

    public final void setBtnSecondLineText(String str) {
        this.btnSecondLineText = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setMoreUpsells(Map<String, NetUpsellInfo> map) {
        this.moreUpsells = map;
    }

    public NetUpsellInfo(String str, String str2, String str3, String str4, UrlInfo urlInfo, String str5, String str6, String str7, UrlInfo urlInfo2, String str8, String str9, Integer num, String str10, String str11, String str12, String str13, Integer num2, Integer num3, String str14, Offer offer, String str15, Integer num4, BannerV2 bannerV2, String str16, JsonElement jsonElement, String str17, Map<String, NetUpsellInfo> map, String str18) {
        this.title = str;
        this.subtitle = str2;
        this.content = str3;
        this.bgColor = str4;
        this.bgImage = urlInfo;
        this.btnText = str5;
        this.btnLink = str6;
        this.jumpUri = str7;
        this.bottomImage = urlInfo2;
        this.btnTypeName = str8;
        this.pageName = str9;
        this.popupType = num;
        this.imageBannerId = str10;
        this.sellVipType = str11;
        this.subBtnText = str12;
        this.subBtnLink = str13;
        this.displayType = num2;
        this.upsellType = num3;
        this.rewardBtnText = str14;
        this.toPurchaseOffer = offer;
        this.upsellUrl = str15;
        this.type = num4;
        this.bannerV2 = bannerV2;
        this.rewardAdsColdStartStyle = str16;
        this.popupContent = jsonElement;
        this.id = str17;
        this.moreUpsells = map;
        this.btnSecondLineText = str18;
    }
}
