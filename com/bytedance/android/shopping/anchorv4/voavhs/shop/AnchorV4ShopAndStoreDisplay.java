package com.bytedance.android.shopping.anchorv4.voavhs.shop;

import com.bytedance.android.shopping.anchorv4.dto.base.Background;
import com.bytedance.android.shopping.anchorv4.dto.components.LongContentLabelComponent;
import com.bytedance.android.shopping.anchorv4.dto.components.TagsScrollBoxComponent;
import com.bytedance.android.shopping.anchorv4.dto.elements.IconsWithSpaceElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.MediaBoxElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4ShopAndStoreDisplay implements Serializable {

    @SerializedName("basic_info_bg")
    public final Background basicInfoBg;

    @SerializedName("follow_and_sell")
    public final List<TextElement> followAndSellInfo;

    @SerializedName("icon_list")
    public final LongContentLabelComponent iconList;

    @SerializedName("jump_button")
    public final TextWithOneIconElement jumpButton;

    @SerializedName("peers_exceeded")
    public final TextElement peersExceeded;

    @SerializedName("rank_banner")
    public final LongContentLabelComponent rankBanner;

    @SerializedName("rating_score")
    public final TextElement ratingScore;

    @SerializedName("recommend_info")
    public final TextElement recommendInfo;

    @SerializedName("reputation_icons_and_fans")
    public final TagsScrollBoxComponent reputationIconsAndFans;

    @SerializedName("shop_ambient")
    public final AnchorV4ShopAmbient shopAmbient;

    @SerializedName("shop_avatar")
    public final MediaBoxElement shopAvatar;

    @SerializedName("shop_avatar_border")
    public final MediaBoxElement shopAvatarBorder;

    @SerializedName("shop_avatar_icon")
    public final TextWithOneIconElement shopAvatarIcon;

    @SerializedName("shop_avatar_tag")
    public final TextWithOneIconElement shopAvatarTag;

    @SerializedName("shop_background")
    public final Background shopBackground;

    @SerializedName("shop_detail_main_info")
    public final AnchorV4ShopDetailMainInfo shopDetailMainInfo;

    @SerializedName("shop_distance")
    public final TextElement shopDistanceText;

    @SerializedName("shop_icon")
    public final TextWithOneIconElement shopIcon;

    @SerializedName("shop_info")
    public final TextWithOneIconElement shopInfo;

    @SerializedName("shop_profile")
    public final LongContentLabelComponent shopProfile;

    @SerializedName("shop_promotion_info")
    public final LongContentLabelComponent shopPromotionInfo;

    @SerializedName("shop_recommend_title")
    public final LongContentLabelComponent shopRecommendTitle;

    @SerializedName("shop_sales")
    public final TextElement shopSalesText;

    @SerializedName("shop_score_icons")
    public final TagsScrollBoxComponent shopScoreIcons;

    @SerializedName("shop_score_text")
    public final TextWithOneIconElement shopScoreText;

    @SerializedName("shop_slogan")
    public final TextWithOneIconElement shopSlogan;

    @SerializedName("shop_struct_optimize")
    public final boolean shopStructOptimize;

    @SerializedName("store_reputation")
    public final AnchorV4ShopAndStoreReputation storeReputation;

    @SerializedName("trust_pics")
    public final IconsWithSpaceElement trustPics;

    public final AnchorV4ShopAndStoreDisplay copy(MediaBoxElement mediaBoxElement, TextWithOneIconElement textWithOneIconElement, TextWithOneIconElement textWithOneIconElement2, IconsWithSpaceElement iconsWithSpaceElement, TextElement textElement, TextElement textElement2, TextElement textElement3, LongContentLabelComponent longContentLabelComponent, LongContentLabelComponent longContentLabelComponent2, LongContentLabelComponent longContentLabelComponent3, Background background, AnchorV4ShopAndStoreReputation anchorV4ShopAndStoreReputation, TextElement textElement4, TextWithOneIconElement textWithOneIconElement3, List<TextElement> list, TextWithOneIconElement textWithOneIconElement4, TextWithOneIconElement textWithOneIconElement5, LongContentLabelComponent longContentLabelComponent4, TagsScrollBoxComponent tagsScrollBoxComponent, LongContentLabelComponent longContentLabelComponent5, TextElement textElement5, AnchorV4ShopAmbient anchorV4ShopAmbient, AnchorV4ShopDetailMainInfo anchorV4ShopDetailMainInfo, boolean z, Background background2, MediaBoxElement mediaBoxElement2, TextWithOneIconElement textWithOneIconElement6, TagsScrollBoxComponent tagsScrollBoxComponent2, TextWithOneIconElement textWithOneIconElement7) {
        return new AnchorV4ShopAndStoreDisplay(mediaBoxElement, textWithOneIconElement, textWithOneIconElement2, iconsWithSpaceElement, textElement, textElement2, textElement3, longContentLabelComponent, longContentLabelComponent2, longContentLabelComponent3, background, anchorV4ShopAndStoreReputation, textElement4, textWithOneIconElement3, list, textWithOneIconElement4, textWithOneIconElement5, longContentLabelComponent4, tagsScrollBoxComponent, longContentLabelComponent5, textElement5, anchorV4ShopAmbient, anchorV4ShopDetailMainInfo, z, background2, mediaBoxElement2, textWithOneIconElement6, tagsScrollBoxComponent2, textWithOneIconElement7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4ShopAndStoreDisplay)) {
            return false;
        }
        AnchorV4ShopAndStoreDisplay anchorV4ShopAndStoreDisplay = (AnchorV4ShopAndStoreDisplay) obj;
        return Intrinsics.areEqual(this.shopAvatar, anchorV4ShopAndStoreDisplay.shopAvatar) && Intrinsics.areEqual(this.shopInfo, anchorV4ShopAndStoreDisplay.shopInfo) && Intrinsics.areEqual(this.jumpButton, anchorV4ShopAndStoreDisplay.jumpButton) && Intrinsics.areEqual(this.trustPics, anchorV4ShopAndStoreDisplay.trustPics) && Intrinsics.areEqual(this.ratingScore, anchorV4ShopAndStoreDisplay.ratingScore) && Intrinsics.areEqual(this.peersExceeded, anchorV4ShopAndStoreDisplay.peersExceeded) && Intrinsics.areEqual(this.recommendInfo, anchorV4ShopAndStoreDisplay.recommendInfo) && Intrinsics.areEqual(this.shopPromotionInfo, anchorV4ShopAndStoreDisplay.shopPromotionInfo) && Intrinsics.areEqual(this.shopProfile, anchorV4ShopAndStoreDisplay.shopProfile) && Intrinsics.areEqual(this.shopRecommendTitle, anchorV4ShopAndStoreDisplay.shopRecommendTitle) && Intrinsics.areEqual(this.shopBackground, anchorV4ShopAndStoreDisplay.shopBackground) && Intrinsics.areEqual(this.storeReputation, anchorV4ShopAndStoreDisplay.storeReputation) && Intrinsics.areEqual(this.shopSalesText, anchorV4ShopAndStoreDisplay.shopSalesText) && Intrinsics.areEqual(this.shopSlogan, anchorV4ShopAndStoreDisplay.shopSlogan) && Intrinsics.areEqual(this.followAndSellInfo, anchorV4ShopAndStoreDisplay.followAndSellInfo) && Intrinsics.areEqual(this.shopIcon, anchorV4ShopAndStoreDisplay.shopIcon) && Intrinsics.areEqual(this.shopAvatarIcon, anchorV4ShopAndStoreDisplay.shopAvatarIcon) && Intrinsics.areEqual(this.rankBanner, anchorV4ShopAndStoreDisplay.rankBanner) && Intrinsics.areEqual(this.reputationIconsAndFans, anchorV4ShopAndStoreDisplay.reputationIconsAndFans) && Intrinsics.areEqual(this.iconList, anchorV4ShopAndStoreDisplay.iconList) && Intrinsics.areEqual(this.shopDistanceText, anchorV4ShopAndStoreDisplay.shopDistanceText) && Intrinsics.areEqual(this.shopAmbient, anchorV4ShopAndStoreDisplay.shopAmbient) && Intrinsics.areEqual(this.shopDetailMainInfo, anchorV4ShopAndStoreDisplay.shopDetailMainInfo) && this.shopStructOptimize == anchorV4ShopAndStoreDisplay.shopStructOptimize && Intrinsics.areEqual(this.basicInfoBg, anchorV4ShopAndStoreDisplay.basicInfoBg) && Intrinsics.areEqual(this.shopAvatarBorder, anchorV4ShopAndStoreDisplay.shopAvatarBorder) && Intrinsics.areEqual(this.shopAvatarTag, anchorV4ShopAndStoreDisplay.shopAvatarTag) && Intrinsics.areEqual(this.shopScoreIcons, anchorV4ShopAndStoreDisplay.shopScoreIcons) && Intrinsics.areEqual(this.shopScoreText, anchorV4ShopAndStoreDisplay.shopScoreText);
    }

    public int hashCode() {
        MediaBoxElement mediaBoxElement = this.shopAvatar;
        int iHashCode = (mediaBoxElement == null ? 0 : mediaBoxElement.hashCode()) * 31;
        TextWithOneIconElement textWithOneIconElement = this.shopInfo;
        int iHashCode2 = (iHashCode + (textWithOneIconElement == null ? 0 : textWithOneIconElement.hashCode())) * 31;
        TextWithOneIconElement textWithOneIconElement2 = this.jumpButton;
        int iHashCode3 = (iHashCode2 + (textWithOneIconElement2 == null ? 0 : textWithOneIconElement2.hashCode())) * 31;
        IconsWithSpaceElement iconsWithSpaceElement = this.trustPics;
        int iHashCode4 = (iHashCode3 + (iconsWithSpaceElement == null ? 0 : iconsWithSpaceElement.hashCode())) * 31;
        TextElement textElement = this.ratingScore;
        int iHashCode5 = (iHashCode4 + (textElement == null ? 0 : textElement.hashCode())) * 31;
        TextElement textElement2 = this.peersExceeded;
        int iHashCode6 = (iHashCode5 + (textElement2 == null ? 0 : textElement2.hashCode())) * 31;
        TextElement textElement3 = this.recommendInfo;
        int iHashCode7 = (iHashCode6 + (textElement3 == null ? 0 : textElement3.hashCode())) * 31;
        LongContentLabelComponent longContentLabelComponent = this.shopPromotionInfo;
        int iHashCode8 = (iHashCode7 + (longContentLabelComponent == null ? 0 : longContentLabelComponent.hashCode())) * 31;
        LongContentLabelComponent longContentLabelComponent2 = this.shopProfile;
        int iHashCode9 = (iHashCode8 + (longContentLabelComponent2 == null ? 0 : longContentLabelComponent2.hashCode())) * 31;
        LongContentLabelComponent longContentLabelComponent3 = this.shopRecommendTitle;
        int iHashCode10 = (iHashCode9 + (longContentLabelComponent3 == null ? 0 : longContentLabelComponent3.hashCode())) * 31;
        Background background = this.shopBackground;
        int iHashCode11 = (iHashCode10 + (background == null ? 0 : background.hashCode())) * 31;
        AnchorV4ShopAndStoreReputation anchorV4ShopAndStoreReputation = this.storeReputation;
        int iHashCode12 = (iHashCode11 + (anchorV4ShopAndStoreReputation == null ? 0 : anchorV4ShopAndStoreReputation.hashCode())) * 31;
        TextElement textElement4 = this.shopSalesText;
        int iHashCode13 = (iHashCode12 + (textElement4 == null ? 0 : textElement4.hashCode())) * 31;
        TextWithOneIconElement textWithOneIconElement3 = this.shopSlogan;
        int iHashCode14 = (iHashCode13 + (textWithOneIconElement3 == null ? 0 : textWithOneIconElement3.hashCode())) * 31;
        List<TextElement> list = this.followAndSellInfo;
        int iHashCode15 = (iHashCode14 + (list == null ? 0 : list.hashCode())) * 31;
        TextWithOneIconElement textWithOneIconElement4 = this.shopIcon;
        int iHashCode16 = (iHashCode15 + (textWithOneIconElement4 == null ? 0 : textWithOneIconElement4.hashCode())) * 31;
        TextWithOneIconElement textWithOneIconElement5 = this.shopAvatarIcon;
        int iHashCode17 = (iHashCode16 + (textWithOneIconElement5 == null ? 0 : textWithOneIconElement5.hashCode())) * 31;
        LongContentLabelComponent longContentLabelComponent4 = this.rankBanner;
        int iHashCode18 = (iHashCode17 + (longContentLabelComponent4 == null ? 0 : longContentLabelComponent4.hashCode())) * 31;
        TagsScrollBoxComponent tagsScrollBoxComponent = this.reputationIconsAndFans;
        int iHashCode19 = (iHashCode18 + (tagsScrollBoxComponent == null ? 0 : tagsScrollBoxComponent.hashCode())) * 31;
        LongContentLabelComponent longContentLabelComponent5 = this.iconList;
        int iHashCode20 = (iHashCode19 + (longContentLabelComponent5 == null ? 0 : longContentLabelComponent5.hashCode())) * 31;
        TextElement textElement5 = this.shopDistanceText;
        int iHashCode21 = (iHashCode20 + (textElement5 == null ? 0 : textElement5.hashCode())) * 31;
        AnchorV4ShopAmbient anchorV4ShopAmbient = this.shopAmbient;
        int iHashCode22 = (iHashCode21 + (anchorV4ShopAmbient == null ? 0 : anchorV4ShopAmbient.hashCode())) * 31;
        AnchorV4ShopDetailMainInfo anchorV4ShopDetailMainInfo = this.shopDetailMainInfo;
        int iHashCode23 = (((iHashCode22 + (anchorV4ShopDetailMainInfo == null ? 0 : anchorV4ShopDetailMainInfo.hashCode())) * 31) + (this.shopStructOptimize ? 1231 : 1237)) * 31;
        Background background2 = this.basicInfoBg;
        int iHashCode24 = (iHashCode23 + (background2 == null ? 0 : background2.hashCode())) * 31;
        MediaBoxElement mediaBoxElement2 = this.shopAvatarBorder;
        int iHashCode25 = (iHashCode24 + (mediaBoxElement2 == null ? 0 : mediaBoxElement2.hashCode())) * 31;
        TextWithOneIconElement textWithOneIconElement6 = this.shopAvatarTag;
        int iHashCode26 = (iHashCode25 + (textWithOneIconElement6 == null ? 0 : textWithOneIconElement6.hashCode())) * 31;
        TagsScrollBoxComponent tagsScrollBoxComponent2 = this.shopScoreIcons;
        int iHashCode27 = (iHashCode26 + (tagsScrollBoxComponent2 == null ? 0 : tagsScrollBoxComponent2.hashCode())) * 31;
        TextWithOneIconElement textWithOneIconElement7 = this.shopScoreText;
        return iHashCode27 + (textWithOneIconElement7 != null ? textWithOneIconElement7.hashCode() : 0);
    }

    public String toString() {
        return "AnchorV4ShopAndStoreDisplay(shopAvatar=" + this.shopAvatar + ", shopInfo=" + this.shopInfo + ", jumpButton=" + this.jumpButton + ", trustPics=" + this.trustPics + ", ratingScore=" + this.ratingScore + ", peersExceeded=" + this.peersExceeded + ", recommendInfo=" + this.recommendInfo + ", shopPromotionInfo=" + this.shopPromotionInfo + ", shopProfile=" + this.shopProfile + ", shopRecommendTitle=" + this.shopRecommendTitle + ", shopBackground=" + this.shopBackground + ", storeReputation=" + this.storeReputation + ", shopSalesText=" + this.shopSalesText + ", shopSlogan=" + this.shopSlogan + ", followAndSellInfo=" + this.followAndSellInfo + ", shopIcon=" + this.shopIcon + ", shopAvatarIcon=" + this.shopAvatarIcon + ", rankBanner=" + this.rankBanner + ", reputationIconsAndFans=" + this.reputationIconsAndFans + ", iconList=" + this.iconList + ", shopDistanceText=" + this.shopDistanceText + ", shopAmbient=" + this.shopAmbient + ", shopDetailMainInfo=" + this.shopDetailMainInfo + ", shopStructOptimize=" + this.shopStructOptimize + ", basicInfoBg=" + this.basicInfoBg + ", shopAvatarBorder=" + this.shopAvatarBorder + ", shopAvatarTag=" + this.shopAvatarTag + ", shopScoreIcons=" + this.shopScoreIcons + ", shopScoreText=" + this.shopScoreText + ')';
    }

    public final Background getBasicInfoBg() {
        return this.basicInfoBg;
    }

    public final List<TextElement> getFollowAndSellInfo() {
        return this.followAndSellInfo;
    }

    public final LongContentLabelComponent getIconList() {
        return this.iconList;
    }

    public final TextWithOneIconElement getJumpButton() {
        return this.jumpButton;
    }

    public final TextElement getPeersExceeded() {
        return this.peersExceeded;
    }

    public final LongContentLabelComponent getRankBanner() {
        return this.rankBanner;
    }

    public final TextElement getRatingScore() {
        return this.ratingScore;
    }

    public final TextElement getRecommendInfo() {
        return this.recommendInfo;
    }

    public final TagsScrollBoxComponent getReputationIconsAndFans() {
        return this.reputationIconsAndFans;
    }

    public final AnchorV4ShopAmbient getShopAmbient() {
        return this.shopAmbient;
    }

    public final MediaBoxElement getShopAvatar() {
        return this.shopAvatar;
    }

    public final MediaBoxElement getShopAvatarBorder() {
        return this.shopAvatarBorder;
    }

    public final TextWithOneIconElement getShopAvatarIcon() {
        return this.shopAvatarIcon;
    }

    public final TextWithOneIconElement getShopAvatarTag() {
        return this.shopAvatarTag;
    }

    public final Background getShopBackground() {
        return this.shopBackground;
    }

    public final AnchorV4ShopDetailMainInfo getShopDetailMainInfo() {
        return this.shopDetailMainInfo;
    }

    public final TextElement getShopDistanceText() {
        return this.shopDistanceText;
    }

    public final TextWithOneIconElement getShopIcon() {
        return this.shopIcon;
    }

    public final TextWithOneIconElement getShopInfo() {
        return this.shopInfo;
    }

    public final LongContentLabelComponent getShopProfile() {
        return this.shopProfile;
    }

    public final LongContentLabelComponent getShopPromotionInfo() {
        return this.shopPromotionInfo;
    }

    public final LongContentLabelComponent getShopRecommendTitle() {
        return this.shopRecommendTitle;
    }

    public final TextElement getShopSalesText() {
        return this.shopSalesText;
    }

    public final TagsScrollBoxComponent getShopScoreIcons() {
        return this.shopScoreIcons;
    }

    public final TextWithOneIconElement getShopScoreText() {
        return this.shopScoreText;
    }

    public final TextWithOneIconElement getShopSlogan() {
        return this.shopSlogan;
    }

    public final boolean getShopStructOptimize() {
        return this.shopStructOptimize;
    }

    public final AnchorV4ShopAndStoreReputation getStoreReputation() {
        return this.storeReputation;
    }

    public final IconsWithSpaceElement getTrustPics() {
        return this.trustPics;
    }

    public AnchorV4ShopAndStoreDisplay() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null);
    }

    public AnchorV4ShopAndStoreDisplay(MediaBoxElement mediaBoxElement, TextWithOneIconElement textWithOneIconElement, TextWithOneIconElement textWithOneIconElement2, IconsWithSpaceElement iconsWithSpaceElement, TextElement textElement, TextElement textElement2, TextElement textElement3, LongContentLabelComponent longContentLabelComponent, LongContentLabelComponent longContentLabelComponent2, LongContentLabelComponent longContentLabelComponent3, Background background, AnchorV4ShopAndStoreReputation anchorV4ShopAndStoreReputation, TextElement textElement4, TextWithOneIconElement textWithOneIconElement3, List<TextElement> list, TextWithOneIconElement textWithOneIconElement4, TextWithOneIconElement textWithOneIconElement5, LongContentLabelComponent longContentLabelComponent4, TagsScrollBoxComponent tagsScrollBoxComponent, LongContentLabelComponent longContentLabelComponent5, TextElement textElement5, AnchorV4ShopAmbient anchorV4ShopAmbient, AnchorV4ShopDetailMainInfo anchorV4ShopDetailMainInfo, boolean z, Background background2, MediaBoxElement mediaBoxElement2, TextWithOneIconElement textWithOneIconElement6, TagsScrollBoxComponent tagsScrollBoxComponent2, TextWithOneIconElement textWithOneIconElement7) {
        this.shopAvatar = mediaBoxElement;
        this.shopInfo = textWithOneIconElement;
        this.jumpButton = textWithOneIconElement2;
        this.trustPics = iconsWithSpaceElement;
        this.ratingScore = textElement;
        this.peersExceeded = textElement2;
        this.recommendInfo = textElement3;
        this.shopPromotionInfo = longContentLabelComponent;
        this.shopProfile = longContentLabelComponent2;
        this.shopRecommendTitle = longContentLabelComponent3;
        this.shopBackground = background;
        this.storeReputation = anchorV4ShopAndStoreReputation;
        this.shopSalesText = textElement4;
        this.shopSlogan = textWithOneIconElement3;
        this.followAndSellInfo = list;
        this.shopIcon = textWithOneIconElement4;
        this.shopAvatarIcon = textWithOneIconElement5;
        this.rankBanner = longContentLabelComponent4;
        this.reputationIconsAndFans = tagsScrollBoxComponent;
        this.iconList = longContentLabelComponent5;
        this.shopDistanceText = textElement5;
        this.shopAmbient = anchorV4ShopAmbient;
        this.shopDetailMainInfo = anchorV4ShopDetailMainInfo;
        this.shopStructOptimize = z;
        this.basicInfoBg = background2;
        this.shopAvatarBorder = mediaBoxElement2;
        this.shopAvatarTag = textWithOneIconElement6;
        this.shopScoreIcons = tagsScrollBoxComponent2;
        this.shopScoreText = textWithOneIconElement7;
    }
}
