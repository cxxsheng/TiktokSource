package com.bytedance.ies.ugc.aweme.hunter.service;

import X.C2200271AxC;
import com.bytedance.ies.hunter.preload.PreActiveBaseConfig;
import com.bytedance.ies.hunter.preload.PreActiveItem;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PreActiveConfig extends PreActiveBaseConfig {
    public static final C2200271AxC Companion = new Object() { // from class: X.1AxC
    };

    @SerializedName("bottom_bar_show")
    public final PreActiveItem[] bottomBarShow;

    @SerializedName("experience_search_request")
    public final PreActiveItem[] experienceSearchRequest;

    @SerializedName("feed_anchor_show")
    public final PreActiveItem[] feedAnchorShow;

    @SerializedName("hangout_tab_show")
    public final PreActiveItem[] hangoutClick;

    @SerializedName("homepage_function_show")
    public final PreActiveItem[] homePageFunctionShow;

    @SerializedName("homepage_lynx_tab_show")
    public final PreActiveItem[] homePageLynxTabShow;

    @SerializedName("hotspot_skylight_show")
    public final PreActiveItem[] hotspotSkylightShow;

    @SerializedName("hunter_page_load")
    public final PreActiveItem[] hunterPageLoad;

    @SerializedName("im_commerce_show")
    public final PreActiveItem[] imCommerceShow;

    @SerializedName("im_group_chains_show")
    public final PreActiveItem[] imGroupChainsShow;

    @SerializedName("lucky_page_show")
    public final PreActiveItem[] luckyPageShow;

    @SerializedName("mediume_video_card_show")
    public final PreActiveItem[] mediumVideoCardShow;

    @SerializedName("music_entrance_show")
    public final PreActiveItem[] musicEntranceShow;

    @SerializedName("poi_merchant_shop_show")
    public final PreActiveItem[] poiMerchantShopShow;

    @SerializedName("poi_shopwindow_show")
    public final PreActiveItem[] poiShopWindowShow;

    public final PreActiveItem[] getBottomBarShow() {
        return this.bottomBarShow;
    }

    public final PreActiveItem[] getExperienceSearchRequest() {
        return this.experienceSearchRequest;
    }

    public final PreActiveItem[] getFeedAnchorShow() {
        return this.feedAnchorShow;
    }

    public final PreActiveItem[] getHangoutClick() {
        return this.hangoutClick;
    }

    public final PreActiveItem[] getHomePageFunctionShow() {
        return this.homePageFunctionShow;
    }

    public final PreActiveItem[] getHomePageLynxTabShow() {
        return this.homePageLynxTabShow;
    }

    public final PreActiveItem[] getHotspotSkylightShow() {
        return this.hotspotSkylightShow;
    }

    public final PreActiveItem[] getHunterPageLoad() {
        return this.hunterPageLoad;
    }

    public final PreActiveItem[] getImCommerceShow() {
        return this.imCommerceShow;
    }

    public final PreActiveItem[] getImGroupChainsShow() {
        return this.imGroupChainsShow;
    }

    public final PreActiveItem[] getLuckyPageShow() {
        return this.luckyPageShow;
    }

    public final PreActiveItem[] getMediumVideoCardShow() {
        return this.mediumVideoCardShow;
    }

    public final PreActiveItem[] getMusicEntranceShow() {
        return this.musicEntranceShow;
    }

    public final PreActiveItem[] getPoiMerchantShopShow() {
        return this.poiMerchantShopShow;
    }

    public final PreActiveItem[] getPoiShopWindowShow() {
        return this.poiShopWindowShow;
    }

    @Override // com.bytedance.ies.hunter.preload.PreActiveBaseConfig
    public PreActiveItem[] getValueByFieldName(String fieldName) {
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        switch (fieldName.hashCode()) {
            case -1768765270:
                if (!fieldName.equals("hangout_tab_show")) {
                    return null;
                }
                return this.hangoutClick;
            case -756972010:
                if (!fieldName.equals("lucky_page_show")) {
                    return null;
                }
                return this.luckyPageShow;
            case -606360979:
                if (!fieldName.equals("experience_search_request")) {
                    return null;
                }
                return this.experienceSearchRequest;
            case -246945489:
                if (!fieldName.equals("im_group_chains_show")) {
                    return null;
                }
                return this.imGroupChainsShow;
            case -236064653:
                if (!fieldName.equals("homepage_function_show")) {
                    return null;
                }
                return this.homePageFunctionShow;
            case 97214974:
                if (!fieldName.equals("homepage_lynx_tab_show")) {
                    return null;
                }
                return this.homePageLynxTabShow;
            case 135231127:
                if (!fieldName.equals("hunter_page_load")) {
                    return null;
                }
                return this.hunterPageLoad;
            case 339968829:
                if (!fieldName.equals("bottom_bar_show")) {
                    return null;
                }
                return this.bottomBarShow;
            case 440336678:
                if (!fieldName.equals("feed_anchor_show")) {
                    return null;
                }
                return this.feedAnchorShow;
            case 995232089:
                if (!fieldName.equals("mediume_video_card_show")) {
                    return null;
                }
                return this.mediumVideoCardShow;
            case 1516299852:
                if (!fieldName.equals("music_entrance_show")) {
                    return null;
                }
                return this.musicEntranceShow;
            case 1525461313:
                if (!fieldName.equals("poi_shopwindow_show")) {
                    return null;
                }
                return this.poiShopWindowShow;
            case 1562148599:
                if (!fieldName.equals("hotspot_skylight_show")) {
                    return null;
                }
                return this.hotspotSkylightShow;
            case 1844549892:
                if (!fieldName.equals("poi_merchant_shop_show")) {
                    return null;
                }
                return this.poiMerchantShopShow;
            case 2080262662:
                if (!fieldName.equals("im_commerce_show")) {
                    return null;
                }
                return this.imCommerceShow;
            default:
                return null;
        }
    }
}
