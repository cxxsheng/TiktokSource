package com.ss.android.ugc.aweme.bizmodule.diamond.api;

import O.O;
import X.C2003607mJ;
import X.C608302Is;
import X.C980850bWS;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.fence.NearbyC2SearchStyleConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.notmaintenance.diamond.NearbyDiamondCell;
import com.ss.android.ugc.aweme.notmaintenance.diamond.NearbyLifeCard;
import com.ss.android.ugc.aweme.notmaintenance.staggered.feed.pendant.PendantStruct;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;

/* loaded from: classes17.dex */
public class NearbySettingResponse {

    @SerializedName("async_expose_card_config")
    public AsyncExposeCardConfig asyncExposeCardConfig;

    @SerializedName("nearby_feed_banner")
    public C2003607mJ bannerResource;

    @SerializedName("can_show_feed_guide")
    public Boolean canShowFeedGuide;

    @SerializedName("diamond")
    public List<NearbyDiamondCell> diamond;

    @SerializedName("diamond_card_dsl")
    public String diamondCardDsl;

    @SerializedName("control_info")
    public C980850bWS diamondControlInfo;

    @SerializedName("diamond_dsl")
    public String diamondDsl;

    @SerializedName("diamond_global_config")
    public String diamondGlobalConfig;

    @SerializedName("diamond_theme")
    public int diamondTheme;

    @SerializedName("extra_info")
    public String extraInfoStr;

    @SerializedName("fold_diamond")
    public boolean foldDiamond;

    @SerializedName("gecko_config")
    public String geckoConfig;

    @SerializedName("global_report_params")
    public NearbyDiamondGlobalReportParams globalReportParams;

    @SerializedName("has_life_service_entrance")
    public Boolean hasLifeServiceEntrance;
    public transient boolean hasUpdate;
    public transient boolean isCache;
    public transient boolean isFoldDiamondInNative;
    public transient boolean isLifeDual;
    public transient boolean isPreload;

    @SerializedName("log_pb")
    public LogPbBean logPb;
    public ExtraInfoStruct mExtraInfo;

    @SerializedName("diamonds_card_list")
    public List<NearbyDiamondLynxCard> mLynxDiamonds;

    @SerializedName("widget")
    public NearbyPendantStruct nearbyActivityPendant;

    @SerializedName("search_bar_config")
    public NearbyC2SearchStyleConfig nearbyC2SearchStyleConfig;

    @SerializedName("nearby_life_card")
    public NearbyLifeCard nearbyLifeCard;

    @SerializedName("nearby_pendant")
    public PendantStruct nearbyPendant;

    @SerializedName("nearby_skylight_card")
    public C608302Is nearbySkylightStruct;

    @SerializedName("preload_timors")
    public List<String> preloadTimors;

    @SerializedName("server_latency")
    public String serverLatency;

    @SerializedName("activity_bg_img_light")
    public UrlStruct skylightActivityBackgroundLightUrl;

    @SerializedName("activity_bg_img")
    public UrlStruct skylightActivityBackgroundUrl;

    @SerializedName("bg_img_light")
    public UrlStruct skylightBackgroundLightUrl;

    @SerializedName("bg_img")
    public UrlStruct skylightBackgroundUrl;

    @SerializedName("skylight_capsule_text")
    public String skylightCapsuleText;

    @SerializedName("bg_text_color")
    public String skylightTextColorTheme;

    @SerializedName("bg_text_color_light")
    public String skylightTextColorThemeLight;

    @SerializedName("status_code")
    public int statusCode;

    @SerializedName("status_msg")
    public String statusMsg;

    @SerializedName("tab_bg_img")
    public TabActivityBgStruct tabActivityBgStruct;

    @SerializedName("timestamp")
    public long timestamp;

    @SerializedName("top_container_data")
    public String topContainerData;

    @SerializedName("top_user_card")
    public NearbyTopUserCard topUserCard;

    @SerializedName("ugc_activity_pendant")
    public PendantStruct ugcActivityPendant;

    public boolean isPartialRefresh() {
        if (this.diamondCardDsl != null && this.diamondDsl == null) {
            return true;
        }
        return false;
    }

    public boolean shouldFoldDiamond() {
        if (!this.foldDiamond && !this.isFoldDiamondInNative) {
            return false;
        }
        return true;
    }

    public NearbySettingResponse() {
        Boolean bool = Boolean.FALSE;
        this.canShowFeedGuide = bool;
        this.hasLifeServiceEntrance = bool;
        this.isCache = false;
        this.isPreload = false;
        this.hasUpdate = false;
        this.isLifeDual = false;
        this.isFoldDiamondInNative = false;
    }

    public ExtraInfoStruct getExtraInfo() {
        if (this.mExtraInfo == null) {
            try {
                this.mExtraInfo = (ExtraInfoStruct) GsonUtil.fromJson(this.extraInfoStr, ExtraInfoStruct.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.dia.api.nea152", "gexi", "java/lang/Exception", ProfileManager.VERSION);
                this.mExtraInfo = new ExtraInfoStruct();
                CrashlyticsWrapper.log("NearbySettingResponse", O.C("getExtraInfo error ", e.toString()));
            }
        }
        return this.mExtraInfo;
    }
}
