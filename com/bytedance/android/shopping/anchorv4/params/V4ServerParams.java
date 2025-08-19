package com.bytedance.android.shopping.anchorv4.params;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class V4ServerParams implements Serializable {

    @SerializedName("action_type")
    public final String actionType;

    @SerializedName("ad_log_extra")
    public String adLogExtraJStr;

    @SerializedName("auto_add_to_cart")
    public final boolean autoAddToCart;

    @SerializedName("auto_buy_now")
    public final boolean autoBuyNow;

    @SerializedName("base_verified_category")
    public final String baseVerifiedCategory;

    @SerializedName("bff_snapshot_switch")
    public final boolean bffSnapshotSwitch;

    @SerializedName("bolt_param")
    public final String boldParamJStr;

    @SerializedName("carrier_source")
    public final String carrierSource;

    @SerializedName("channel_id")
    public final String channelId;

    @SerializedName("channel_type")
    public final Integer channelType;

    @SerializedName("client_abs")
    public final String clientAbsJStr;

    @SerializedName("client_storage")
    public String clientStorageJStr;

    @SerializedName("cover_img")
    public final String coverImage;

    @SerializedName("ecom_entrance_form")
    public final String eComEntranceForm;

    @SerializedName("enter_method")
    public final String enterMethod;

    @SerializedName("entrance_info")
    public final String entranceInfo;

    @SerializedName("follow_status")
    public final Integer followStatus;

    @SerializedName("font_scale")
    public final float fontScale;

    @SerializedName("from_live")
    public final boolean fromLive;

    @SerializedName("from_video")
    public final boolean fromVideo;

    @SerializedName("full_mode")
    public final boolean fullMode;

    @SerializedName("iesec_new_goods_detail_edition")
    public final int goodsDetailVersion;

    @SerializedName("header_config")
    public final String headerConfig;

    @SerializedName("icon_type")
    public final String iconType;

    @SerializedName("is_auth")
    public String isAuth;

    @SerializedName("is_luban")
    public final boolean isLuban;

    @SerializedName("is_recommend_enable")
    public final boolean isRecommendEnable;

    @SerializedName("is_short_screen")
    public final boolean isShortScreen;

    @SerializedName("window_reposition")
    public final boolean isWindowRepositionEnable;

    @SerializedName("label_name_from_live")
    public final String labelNameFromLive;

    @SerializedName("label_name_live")
    public final String labelNameLive;

    @SerializedName("large_font_scale")
    public final boolean largeFontMode;

    @SerializedName("live_room_id")
    public final String liveRoomId;

    @SerializedName("main_pic_scale")
    public final Float mainPicScale;

    @SerializedName("module_label")
    public String moduleLabel;

    @SerializedName("native_control_flags")
    public final String nativeControlFlags;

    @SerializedName("normal_sku_id")
    public String normalSkuId;

    @SerializedName("page_id")
    public final String pageId;

    @SerializedName("height_percent")
    public final Integer panelHeightPercent;

    @SerializedName("pdp_frequency_control")
    public final String pdpFrequencyControl;

    @SerializedName("pdp_session_id")
    public final String pdpSessionId;

    @SerializedName("product_id")
    public final String productId;

    @SerializedName("product_pre_info")
    public final String productPreInfo;

    @SerializedName("product_source_page")
    public String productSourcePage;

    @SerializedName("promotion_id")
    public final String promotionId;

    @SerializedName("recommend_info")
    public final String recommendInfo;

    @SerializedName("request_additions")
    public final String requestAdditions;

    @SerializedName("request_id")
    public final String requestId;

    @SerializedName("search_id")
    public final String searchId;

    @SerializedName("selected_ids")
    public String selectedIds;

    @SerializedName("share_group_info")
    public final String shareGroupInfo;

    @SerializedName("shop_recommend_tab_index")
    public Integer shopRecommendTabIndex;

    @SerializedName("show_sku_panel")
    public final int showSkuPanel;

    @SerializedName("sku_id")
    public final String skuId;

    @SerializedName("sku_switch")
    public String skuSwitch;

    @SerializedName("source_btm_token")
    public final String sourceBtmToken;

    @SerializedName("source_method")
    public final String sourceMethod;

    @SerializedName("source_page")
    public final String sourcePage;

    @SerializedName("three_d_log_data")
    public final String threeDLogData;

    @SerializedName("transition_tracker_data")
    public final String transitionTrackerData;

    @SerializedName("useful_screen_height")
    public final int usefulScreenHeight;

    @SerializedName("useful_screen_width")
    public final int usefulScreenWidth;

    @SerializedName("v3_events_additions")
    public final String v3EventsAdditions;

    @SerializedName("which_account")
    public final String whichAccount;

    public static int LIZ(boolean z) {
        return z ? 1231 : 1237;
    }

    public final V4ServerParams copy(String str, String str2, String str3, String str4, String skuSwitch, Integer num, String str5, String str6, String str7, boolean z, int i, boolean z2, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, boolean z3, boolean z4, String str27, String str28, String str29, int i2, boolean z5, float f, String str30, String str31, boolean z6, boolean z7, int i3, int i4, boolean z8, boolean z9, String str32, Float f2, String str33, String str34, String str35, Integer num2, Integer num3, String str36, String str37, Integer num4, String str38, String str39, String str40, String str41, boolean z10, boolean z11, String str42) {
        Intrinsics.checkNotNullParameter(skuSwitch, "skuSwitch");
        return new V4ServerParams(str, str2, str3, str4, skuSwitch, num, str5, str6, str7, z, i, z2, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19, str20, str21, str22, str23, str24, str25, str26, z3, z4, str27, str28, str29, i2, z5, f, str30, str31, z6, z7, i3, i4, z8, z9, str32, f2, str33, str34, str35, num2, num3, str36, str37, num4, str38, str39, str40, str41, z10, z11, str42);
    }

    public String toString() {
        return "V4ServerParams(promotionId=" + this.promotionId + ", productId=" + this.productId + ", normalSkuId=" + this.normalSkuId + ", selectedIds=" + this.selectedIds + ", skuSwitch=" + this.skuSwitch + ", followStatus=" + this.followStatus + ", adLogExtraJStr=" + this.adLogExtraJStr + ", boldParamJStr=" + this.boldParamJStr + ", entranceInfo=" + this.entranceInfo + ", fullMode=" + this.fullMode + ", showSkuPanel=" + this.showSkuPanel + ", isLuban=" + this.isLuban + ", pageId=" + this.pageId + ", sourcePage=" + this.sourcePage + ", enterMethod=" + this.enterMethod + ", eComEntranceForm=" + this.eComEntranceForm + ", v3EventsAdditions=" + this.v3EventsAdditions + ", whichAccount=" + this.whichAccount + ", recommendInfo=" + this.recommendInfo + ", requestId=" + this.requestId + ", productSourcePage=" + this.productSourcePage + ", moduleLabel=" + this.moduleLabel + ", labelNameFromLive=" + this.labelNameFromLive + ", labelNameLive=" + this.labelNameLive + ", baseVerifiedCategory=" + this.baseVerifiedCategory + ", transitionTrackerData=" + this.transitionTrackerData + ", threeDLogData=" + this.threeDLogData + ", requestAdditions=" + this.requestAdditions + ", actionType=" + this.actionType + ", iconType=" + this.iconType + ", liveRoomId=" + this.liveRoomId + ", fromVideo=" + this.fromVideo + ", fromLive=" + this.fromLive + ", searchId=" + this.searchId + ", sourceMethod=" + this.sourceMethod + ", carrierSource=" + this.carrierSource + ", goodsDetailVersion=" + this.goodsDetailVersion + ", largeFontMode=" + this.largeFontMode + ", fontScale=" + this.fontScale + ", clientAbsJStr=" + this.clientAbsJStr + ", clientStorageJStr=" + this.clientStorageJStr + ", isShortScreen=" + this.isShortScreen + ", isWindowRepositionEnable=" + this.isWindowRepositionEnable + ", usefulScreenWidth=" + this.usefulScreenWidth + ", usefulScreenHeight=" + this.usefulScreenHeight + ", isRecommendEnable=" + this.isRecommendEnable + ", bffSnapshotSwitch=" + this.bffSnapshotSwitch + ", pdpSessionId=" + this.pdpSessionId + ", mainPicScale=" + this.mainPicScale + ", coverImage=" + this.coverImage + ", productPreInfo=" + this.productPreInfo + ", channelId=" + this.channelId + ", channelType=" + this.channelType + ", panelHeightPercent=" + this.panelHeightPercent + ", isAuth=" + this.isAuth + ", headerConfig=" + this.headerConfig + ", shopRecommendTabIndex=" + this.shopRecommendTabIndex + ", nativeControlFlags=" + this.nativeControlFlags + ", shareGroupInfo=" + this.shareGroupInfo + ", pdpFrequencyControl=" + this.pdpFrequencyControl + ", sourceBtmToken=" + this.sourceBtmToken + ", autoBuyNow=" + this.autoBuyNow + ", autoAddToCart=" + this.autoAddToCart + ", skuId=" + this.skuId + ')';
    }

    public final String getActionType() {
        return this.actionType;
    }

    public final String getAdLogExtraJStr() {
        return this.adLogExtraJStr;
    }

    public final boolean getAutoAddToCart() {
        return this.autoAddToCart;
    }

    public final boolean getAutoBuyNow() {
        return this.autoBuyNow;
    }

    public final String getBaseVerifiedCategory() {
        return this.baseVerifiedCategory;
    }

    public final boolean getBffSnapshotSwitch() {
        return this.bffSnapshotSwitch;
    }

    public final String getBoldParamJStr() {
        return this.boldParamJStr;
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

    public final String getClientAbsJStr() {
        return this.clientAbsJStr;
    }

    public final String getClientStorageJStr() {
        return this.clientStorageJStr;
    }

    public final String getCoverImage() {
        return this.coverImage;
    }

    public final String getEComEntranceForm() {
        return this.eComEntranceForm;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getEntranceInfo() {
        return this.entranceInfo;
    }

    public final Integer getFollowStatus() {
        return this.followStatus;
    }

    public final float getFontScale() {
        return this.fontScale;
    }

    public final boolean getFromLive() {
        return this.fromLive;
    }

    public final boolean getFromVideo() {
        return this.fromVideo;
    }

    public final boolean getFullMode() {
        return this.fullMode;
    }

    public final int getGoodsDetailVersion() {
        return this.goodsDetailVersion;
    }

    public final String getHeaderConfig() {
        return this.headerConfig;
    }

    public final String getIconType() {
        return this.iconType;
    }

    public final String getLabelNameFromLive() {
        return this.labelNameFromLive;
    }

    public final String getLabelNameLive() {
        return this.labelNameLive;
    }

    public final boolean getLargeFontMode() {
        return this.largeFontMode;
    }

    public final String getLiveRoomId() {
        return this.liveRoomId;
    }

    public final Float getMainPicScale() {
        return this.mainPicScale;
    }

    public final String getModuleLabel() {
        return this.moduleLabel;
    }

    public final String getNativeControlFlags() {
        return this.nativeControlFlags;
    }

    public final String getNormalSkuId() {
        return this.normalSkuId;
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final Integer getPanelHeightPercent() {
        return this.panelHeightPercent;
    }

    public final String getPdpFrequencyControl() {
        return this.pdpFrequencyControl;
    }

    public final String getPdpSessionId() {
        return this.pdpSessionId;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getProductPreInfo() {
        return this.productPreInfo;
    }

    public final String getProductSourcePage() {
        return this.productSourcePage;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final String getRecommendInfo() {
        return this.recommendInfo;
    }

    public final String getRequestAdditions() {
        return this.requestAdditions;
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getSearchId() {
        return this.searchId;
    }

    public final String getSelectedIds() {
        return this.selectedIds;
    }

    public final String getShareGroupInfo() {
        return this.shareGroupInfo;
    }

    public final Integer getShopRecommendTabIndex() {
        return this.shopRecommendTabIndex;
    }

    public final int getShowSkuPanel() {
        return this.showSkuPanel;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public final String getSkuSwitch() {
        return this.skuSwitch;
    }

    public final String getSourceBtmToken() {
        return this.sourceBtmToken;
    }

    public final String getSourceMethod() {
        return this.sourceMethod;
    }

    public final String getSourcePage() {
        return this.sourcePage;
    }

    public final String getThreeDLogData() {
        return this.threeDLogData;
    }

    public final String getTransitionTrackerData() {
        return this.transitionTrackerData;
    }

    public final int getUsefulScreenHeight() {
        return this.usefulScreenHeight;
    }

    public final int getUsefulScreenWidth() {
        return this.usefulScreenWidth;
    }

    public final String getV3EventsAdditions() {
        return this.v3EventsAdditions;
    }

    public final String getWhichAccount() {
        return this.whichAccount;
    }

    public final String isAuth() {
        return this.isAuth;
    }

    public final boolean isLuban() {
        return this.isLuban;
    }

    public final boolean isRecommendEnable() {
        return this.isRecommendEnable;
    }

    public final boolean isShortScreen() {
        return this.isShortScreen;
    }

    public final boolean isWindowRepositionEnable() {
        return this.isWindowRepositionEnable;
    }

    public V4ServerParams(String str, String str2, String str3, String str4, String skuSwitch, Integer num, String str5, String str6, String str7, boolean z, int i, boolean z2, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, String str23, String str24, String str25, String str26, boolean z3, boolean z4, String str27, String str28, String str29, int i2, boolean z5, float f, String str30, String str31, boolean z6, boolean z7, int i3, int i4, boolean z8, boolean z9, String str32, Float f2, String str33, String str34, String str35, Integer num2, Integer num3, String str36, String str37, Integer num4, String str38, String str39, String str40, String str41, boolean z10, boolean z11, String str42) {
        Intrinsics.checkNotNullParameter(skuSwitch, "skuSwitch");
        this.promotionId = str;
        this.productId = str2;
        this.normalSkuId = str3;
        this.selectedIds = str4;
        this.skuSwitch = skuSwitch;
        this.followStatus = num;
        this.adLogExtraJStr = str5;
        this.boldParamJStr = str6;
        this.entranceInfo = str7;
        this.fullMode = z;
        this.showSkuPanel = i;
        this.isLuban = z2;
        this.pageId = str8;
        this.sourcePage = str9;
        this.enterMethod = str10;
        this.eComEntranceForm = str11;
        this.v3EventsAdditions = str12;
        this.whichAccount = str13;
        this.recommendInfo = str14;
        this.requestId = str15;
        this.productSourcePage = str16;
        this.moduleLabel = str17;
        this.labelNameFromLive = str18;
        this.labelNameLive = str19;
        this.baseVerifiedCategory = str20;
        this.transitionTrackerData = str21;
        this.threeDLogData = str22;
        this.requestAdditions = str23;
        this.actionType = str24;
        this.iconType = str25;
        this.liveRoomId = str26;
        this.fromVideo = z3;
        this.fromLive = z4;
        this.searchId = str27;
        this.sourceMethod = str28;
        this.carrierSource = str29;
        this.goodsDetailVersion = i2;
        this.largeFontMode = z5;
        this.fontScale = f;
        this.clientAbsJStr = str30;
        this.clientStorageJStr = str31;
        this.isShortScreen = z6;
        this.isWindowRepositionEnable = z7;
        this.usefulScreenWidth = i3;
        this.usefulScreenHeight = i4;
        this.isRecommendEnable = z8;
        this.bffSnapshotSwitch = z9;
        this.pdpSessionId = str32;
        this.mainPicScale = f2;
        this.coverImage = str33;
        this.productPreInfo = str34;
        this.channelId = str35;
        this.channelType = num2;
        this.panelHeightPercent = num3;
        this.isAuth = str36;
        this.headerConfig = str37;
        this.shopRecommendTabIndex = num4;
        this.nativeControlFlags = str38;
        this.shareGroupInfo = str39;
        this.pdpFrequencyControl = str40;
        this.sourceBtmToken = str41;
        this.autoBuyNow = z10;
        this.autoAddToCart = z11;
        this.skuId = str42;
    }

    public V4ServerParams() {
        this(null, null, null, null, "0", null, null, null, null, false, 0, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, 0, false, 1.0f, null, null, false, false, 0, 0, false, false, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, false, false, null);
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iIntValue;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int iHashCode8;
        int iHashCode9;
        int iHashCode10;
        int iHashCode11;
        int iHashCode12;
        int iHashCode13;
        int iHashCode14;
        int iHashCode15;
        int iHashCode16;
        int iHashCode17;
        int iHashCode18;
        int iHashCode19;
        int iHashCode20;
        int iHashCode21;
        int iHashCode22;
        int iHashCode23;
        int iHashCode24;
        int iHashCode25;
        int iHashCode26;
        int iHashCode27;
        int iHashCode28;
        int iHashCode29;
        int iHashCode30;
        int iIntValue2;
        int iHashCode31;
        String str = this.promotionId;
        int iHashCode32 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str2 = this.productId;
        if (str2 != null) {
            iHashCode2 = str2.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        Integer num = this.followStatus;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        int i3 = (i2 + iIntValue) * 31;
        String str3 = this.adLogExtraJStr;
        if (str3 != null) {
            iHashCode3 = str3.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i4 = (i3 + iHashCode3) * 31;
        String str4 = this.boldParamJStr;
        if (str4 != null) {
            iHashCode4 = str4.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i5 = (i4 + iHashCode4) * 31;
        String str5 = this.entranceInfo;
        if (str5 != null) {
            iHashCode5 = str5.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int iLIZ = (((((((i5 + iHashCode5) * 31) + LIZ(this.fullMode)) * 31) + this.showSkuPanel) * 31) + LIZ(this.isLuban)) * 31;
        String str6 = this.pageId;
        if (str6 != null) {
            iHashCode6 = str6.hashCode();
        } else {
            iHashCode6 = 0;
        }
        int i6 = (iLIZ + iHashCode6) * 31;
        String str7 = this.sourcePage;
        if (str7 != null) {
            iHashCode7 = str7.hashCode();
        } else {
            iHashCode7 = 0;
        }
        int i7 = (i6 + iHashCode7) * 31;
        String str8 = this.enterMethod;
        if (str8 != null) {
            iHashCode8 = str8.hashCode();
        } else {
            iHashCode8 = 0;
        }
        int i8 = (i7 + iHashCode8) * 31;
        String str9 = this.eComEntranceForm;
        if (str9 != null) {
            iHashCode9 = str9.hashCode();
        } else {
            iHashCode9 = 0;
        }
        int i9 = (i8 + iHashCode9) * 31;
        String str10 = this.v3EventsAdditions;
        if (str10 != null) {
            iHashCode10 = str10.hashCode();
        } else {
            iHashCode10 = 0;
        }
        int i10 = (i9 + iHashCode10) * 31;
        String str11 = this.whichAccount;
        if (str11 != null) {
            iHashCode11 = str11.hashCode();
        } else {
            iHashCode11 = 0;
        }
        int i11 = (i10 + iHashCode11) * 31;
        String str12 = this.recommendInfo;
        if (str12 != null) {
            iHashCode12 = str12.hashCode();
        } else {
            iHashCode12 = 0;
        }
        int i12 = (i11 + iHashCode12) * 31;
        String str13 = this.requestId;
        if (str13 != null) {
            iHashCode13 = str13.hashCode();
        } else {
            iHashCode13 = 0;
        }
        int i13 = (i12 + iHashCode13) * 31;
        String str14 = this.productSourcePage;
        if (str14 != null) {
            iHashCode14 = str14.hashCode();
        } else {
            iHashCode14 = 0;
        }
        int i14 = (i13 + iHashCode14) * 31;
        String str15 = this.moduleLabel;
        if (str15 != null) {
            iHashCode15 = str15.hashCode();
        } else {
            iHashCode15 = 0;
        }
        int i15 = (i14 + iHashCode15) * 31;
        String str16 = this.labelNameFromLive;
        if (str16 != null) {
            iHashCode16 = str16.hashCode();
        } else {
            iHashCode16 = 0;
        }
        int i16 = (i15 + iHashCode16) * 31;
        String str17 = this.labelNameLive;
        if (str17 != null) {
            iHashCode17 = str17.hashCode();
        } else {
            iHashCode17 = 0;
        }
        int i17 = (i16 + iHashCode17) * 31;
        String str18 = this.baseVerifiedCategory;
        if (str18 != null) {
            iHashCode18 = str18.hashCode();
        } else {
            iHashCode18 = 0;
        }
        int i18 = (i17 + iHashCode18) * 31;
        String str19 = this.transitionTrackerData;
        if (str19 != null) {
            iHashCode19 = str19.hashCode();
        } else {
            iHashCode19 = 0;
        }
        int i19 = (i18 + iHashCode19) * 31;
        String str20 = this.threeDLogData;
        if (str20 != null) {
            iHashCode20 = str20.hashCode();
        } else {
            iHashCode20 = 0;
        }
        int i20 = (i19 + iHashCode20) * 31;
        String str21 = this.requestAdditions;
        if (str21 != null) {
            iHashCode21 = str21.hashCode();
        } else {
            iHashCode21 = 0;
        }
        int i21 = (i20 + iHashCode21) * 31;
        String str22 = this.actionType;
        if (str22 != null) {
            iHashCode22 = str22.hashCode();
        } else {
            iHashCode22 = 0;
        }
        int i22 = (i21 + iHashCode22) * 31;
        String str23 = this.iconType;
        if (str23 != null) {
            iHashCode23 = str23.hashCode();
        } else {
            iHashCode23 = 0;
        }
        int i23 = (i22 + iHashCode23) * 31;
        String str24 = this.liveRoomId;
        if (str24 != null) {
            iHashCode24 = str24.hashCode();
        } else {
            iHashCode24 = 0;
        }
        int iLIZ2 = (((((i23 + iHashCode24) * 31) + LIZ(this.fromVideo)) * 31) + LIZ(this.fromLive)) * 31;
        String str25 = this.searchId;
        if (str25 != null) {
            iHashCode25 = str25.hashCode();
        } else {
            iHashCode25 = 0;
        }
        int i24 = (iLIZ2 + iHashCode25) * 31;
        String str26 = this.sourceMethod;
        if (str26 != null) {
            iHashCode26 = str26.hashCode();
        } else {
            iHashCode26 = 0;
        }
        int i25 = (i24 + iHashCode26) * 31;
        String str27 = this.carrierSource;
        if (str27 != null) {
            iHashCode27 = str27.hashCode();
        } else {
            iHashCode27 = 0;
        }
        int iLIZ3 = (((((((i25 + iHashCode27) * 31) + this.goodsDetailVersion) * 31) + LIZ(this.largeFontMode)) * 31) + Float.floatToIntBits(this.fontScale)) * 31;
        String str28 = this.clientAbsJStr;
        if (str28 != null) {
            iHashCode28 = str28.hashCode();
        } else {
            iHashCode28 = 0;
        }
        int i26 = (iLIZ3 + iHashCode28) * 31;
        String str29 = this.clientStorageJStr;
        if (str29 != null) {
            iHashCode29 = str29.hashCode();
        } else {
            iHashCode29 = 0;
        }
        int iLIZ4 = (((((i26 + iHashCode29) * 31) + this.usefulScreenWidth) * 31) + LIZ(this.isRecommendEnable)) * 31;
        String str30 = this.channelId;
        if (str30 != null) {
            iHashCode30 = str30.hashCode();
        } else {
            iHashCode30 = 0;
        }
        int i27 = (iLIZ4 + iHashCode30) * 31;
        Integer num2 = this.channelType;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = 0;
        }
        int i28 = (i27 + iIntValue2) * 31;
        String str31 = this.sourceBtmToken;
        if (str31 != null) {
            iHashCode31 = str31.hashCode();
        } else {
            iHashCode31 = 0;
        }
        int iLIZ5 = (((((i28 + iHashCode31) * 31) + LIZ(this.autoBuyNow)) * 31) + LIZ(this.autoAddToCart)) * 31;
        String str32 = this.skuId;
        if (str32 != null) {
            iHashCode32 = str32.hashCode();
        }
        return iLIZ5 + iHashCode32;
    }

    public final void setAdLogExtraJStr(String str) {
        this.adLogExtraJStr = str;
    }

    public final void setAuth(String str) {
        this.isAuth = str;
    }

    public final void setClientStorageJStr(String str) {
        this.clientStorageJStr = str;
    }

    public final void setModuleLabel(String str) {
        this.moduleLabel = str;
    }

    public final void setNormalSkuId(String str) {
        this.normalSkuId = str;
    }

    public final void setProductSourcePage(String str) {
        this.productSourcePage = str;
    }

    public final void setSelectedIds(String str) {
        this.selectedIds = str;
    }

    public final void setShopRecommendTabIndex(Integer num) {
        this.shopRecommendTabIndex = num;
    }

    public final void setSkuSwitch(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.skuSwitch = str;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(V4ServerParams.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.shopping.anchorv4.params.V4ServerParams");
        V4ServerParams v4ServerParams = (V4ServerParams) obj;
        if (Intrinsics.areEqual(this.promotionId, v4ServerParams.promotionId) && Intrinsics.areEqual(this.productId, v4ServerParams.productId) && Intrinsics.areEqual(this.followStatus, v4ServerParams.followStatus) && Intrinsics.areEqual(this.adLogExtraJStr, v4ServerParams.adLogExtraJStr) && Intrinsics.areEqual(this.boldParamJStr, v4ServerParams.boldParamJStr) && Intrinsics.areEqual(this.entranceInfo, v4ServerParams.entranceInfo) && this.fullMode == v4ServerParams.fullMode && this.showSkuPanel == v4ServerParams.showSkuPanel && this.isLuban == v4ServerParams.isLuban && Intrinsics.areEqual(this.pageId, v4ServerParams.pageId) && Intrinsics.areEqual(this.sourcePage, v4ServerParams.sourcePage) && Intrinsics.areEqual(this.enterMethod, v4ServerParams.enterMethod) && Intrinsics.areEqual(this.eComEntranceForm, v4ServerParams.eComEntranceForm) && Intrinsics.areEqual(this.v3EventsAdditions, v4ServerParams.v3EventsAdditions) && Intrinsics.areEqual(this.whichAccount, v4ServerParams.whichAccount) && Intrinsics.areEqual(this.recommendInfo, v4ServerParams.recommendInfo) && Intrinsics.areEqual(this.requestId, v4ServerParams.requestId) && Intrinsics.areEqual(this.productSourcePage, v4ServerParams.productSourcePage) && Intrinsics.areEqual(this.moduleLabel, v4ServerParams.moduleLabel) && Intrinsics.areEqual(this.labelNameFromLive, v4ServerParams.labelNameFromLive) && Intrinsics.areEqual(this.labelNameLive, v4ServerParams.labelNameLive) && Intrinsics.areEqual(this.baseVerifiedCategory, v4ServerParams.baseVerifiedCategory) && Intrinsics.areEqual(this.transitionTrackerData, v4ServerParams.transitionTrackerData) && Intrinsics.areEqual(this.threeDLogData, v4ServerParams.threeDLogData) && Intrinsics.areEqual(this.requestAdditions, v4ServerParams.requestAdditions) && Intrinsics.areEqual(this.actionType, v4ServerParams.actionType) && Intrinsics.areEqual(this.iconType, v4ServerParams.iconType) && Intrinsics.areEqual(this.liveRoomId, v4ServerParams.liveRoomId) && this.fromVideo == v4ServerParams.fromVideo && this.fromLive == v4ServerParams.fromLive && Intrinsics.areEqual(this.searchId, v4ServerParams.searchId) && Intrinsics.areEqual(this.sourceMethod, v4ServerParams.sourceMethod) && Intrinsics.areEqual(this.carrierSource, v4ServerParams.carrierSource) && this.goodsDetailVersion == v4ServerParams.goodsDetailVersion && this.largeFontMode == v4ServerParams.largeFontMode && this.fontScale == v4ServerParams.fontScale && Intrinsics.areEqual(this.clientAbsJStr, v4ServerParams.clientAbsJStr) && Intrinsics.areEqual(this.clientStorageJStr, v4ServerParams.clientStorageJStr) && this.isShortScreen == v4ServerParams.isShortScreen && this.usefulScreenWidth == v4ServerParams.usefulScreenWidth && this.isRecommendEnable == v4ServerParams.isRecommendEnable && Intrinsics.areEqual(this.channelId, v4ServerParams.channelId) && Intrinsics.areEqual(this.channelType, v4ServerParams.channelType) && Intrinsics.areEqual(this.sourceBtmToken, v4ServerParams.sourceBtmToken) && this.autoBuyNow == v4ServerParams.autoBuyNow && this.autoAddToCart == v4ServerParams.autoAddToCart && Intrinsics.areEqual(this.skuId, v4ServerParams.skuId)) {
            return true;
        }
        return false;
    }
}
