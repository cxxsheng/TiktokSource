package com.ss.android.ugc.aweme.global.config.settings.pojo;

import com.bytedance.ies.NullValueException;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes26.dex */
public class AdLandingPageConfig {

    @SerializedName("ad_landing_page_auto_jump_dialog_white_list")
    public List<String> adLandPageAutoJumpDialogWhiteList;

    @SerializedName("ad_landpage_enable_cache_policy")
    public Boolean adLandPageEnableCachePolicy;

    @SerializedName("ad_landing_block_default_url")
    public String adLandingBlockDefaultUrl;

    @SerializedName("ad_landing_page_block_list")
    public List<String> adLandingBlockList;

    @SerializedName("ad_landing_page_auto_jump_control_enabled")
    public Boolean adLandingPageAutoJumpControlEnabled;

    @SerializedName("ad_landing_page_click_jump_control_enabled")
    public Boolean adLandingPageClickJumpControlEnabled;

    @SerializedName("ad_landing_page_click_jump_interval")
    public Integer adLandingPageClickJumpInterval;

    @SerializedName("ad_landing_page_click_jump_interval_tips")
    public String adLandingPageClickJumpIntervalTips;

    @SerializedName("ad_landing_page_local_promotion_prefix")
    public String adLandingPageLocalPromotionPrefix;

    @SerializedName("ad_landing_page_preconnect_host_enable")
    public Boolean adLandingPagePreConnectHostEnable;

    @SerializedName("ad_landing_page_preload_cache_count")
    public Integer adLandingPagePreloadCacheCount;

    @SerializedName("ad_landing_page_preload_enabled")
    public Boolean adLandingPagePreloadEnabled;

    @SerializedName("ad_landing_page_report_limit_times")
    public Integer adLandingPageReportLimitTimes;

    @SerializedName("ad_landing_page_report_page_count")
    public Integer adLandingPageReportPageCount;

    @SerializedName("ad_landing_page_report_url")
    public String adLandingPageReportUrl;

    @SerializedName("ad_landing_page_report_wifi_only_enable")
    public Boolean adLandingPageReportWifiOnlyEnable;

    @SerializedName("ad_lynx_page_preload_cache_count")
    public Integer adLynxPagePreloadCacheCount;

    @SerializedName("analytics")
    public String analytics;

    @SerializedName("ad_landing_page_click_auto_jump_allow_list")
    public List<String> clickAutoJumpAllowList;

    @SerializedName("enable_dynamic_navbar")
    public Boolean enableDynamicNavbar;

    @SerializedName("ad_landing_page_auto_jump_allow_list")
    public List<String> adLandingPageAutoJumpAllowList = new ArrayList();

    @SerializedName("ad_landing_page_auto_jump_intercept_list")
    public List<String> adLandingPageAutoJumpInterceptList = new ArrayList();

    @SerializedName("ad_landing_page_pause_list")
    public List<String> adLandingPagePauseList = new ArrayList();

    @SerializedName("ad_landing_page_preload_common_channel")
    public List<String> adLandingPagePreloadCommonChannel = new ArrayList();

    @SerializedName("ad_landing_page_preload_common_prefix")
    public List<String> adLandingPagePreloadCommonPrefix = new ArrayList();

    @SerializedName("ad_card_preload_common_channel")
    public List<String> adCardPreloadCommonChannel = new ArrayList();

    @SerializedName("ad_card_preload_common_prefix")
    public List<String> adCardPreloadCommonPrefix = new ArrayList();

    @SerializedName("ad_landing_page_clear_history_enabled")
    public Boolean adLandingPageClearHistoryEnabled = Boolean.TRUE;

    @SerializedName("allow_jump_list")
    public List<String> allowJumpList = new ArrayList();

    @SerializedName("allow_jump_control_enable")
    public Boolean allowJumpControlEnable = Boolean.FALSE;

    public List<String> getAdCardPreloadCommonChannel() {
        return this.adCardPreloadCommonChannel;
    }

    public List<String> getAdCardPreloadCommonPrefix() {
        return this.adCardPreloadCommonPrefix;
    }

    public List<String> getAdLandPageAutoJumpDialogWhiteList() {
        return this.adLandPageAutoJumpDialogWhiteList;
    }

    public String getAdLandingBlockDefaultUrl() {
        return this.adLandingBlockDefaultUrl;
    }

    public List<String> getAdLandingBlockList() {
        return this.adLandingBlockList;
    }

    public List<String> getAdLandingPageAutoJumpAllowList() {
        return this.adLandingPageAutoJumpAllowList;
    }

    public List<String> getAdLandingPageAutoJumpInterceptList() {
        return this.adLandingPageAutoJumpInterceptList;
    }

    public String getAdLandingPageLocalPromotionPrefix() {
        return this.adLandingPageLocalPromotionPrefix;
    }

    public List<String> getAdLandingPagePauseList() {
        return this.adLandingPagePauseList;
    }

    public List<String> getAdLandingPagePreloadCommonChannel() {
        return this.adLandingPagePreloadCommonChannel;
    }

    public List<String> getAdLandingPagePreloadCommonPrefix() {
        return this.adLandingPagePreloadCommonPrefix;
    }

    public Boolean getAllowJumpControlEnable() {
        return this.allowJumpControlEnable;
    }

    public List<String> getAllowJumpList() {
        return this.allowJumpList;
    }

    public List<String> getClickAutoJumpAllowList() {
        return this.clickAutoJumpAllowList;
    }

    public Boolean getAdLandPageEnableCachePolicy() throws NullValueException {
        Boolean bool = this.adLandPageEnableCachePolicy;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public Boolean getAdLandingPageAutoJumpControlEnabled() throws NullValueException {
        Boolean bool = this.adLandingPageAutoJumpControlEnabled;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public Boolean getAdLandingPageClearHistoryEnabled() throws NullValueException {
        Boolean bool = this.adLandingPageClearHistoryEnabled;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public Boolean getAdLandingPageClickJumpControlEnabled() throws NullValueException {
        Boolean bool = this.adLandingPageClickJumpControlEnabled;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public Integer getAdLandingPageClickJumpInterval() throws NullValueException {
        Integer num = this.adLandingPageClickJumpInterval;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public String getAdLandingPageClickJumpIntervalTips() throws NullValueException {
        String str = this.adLandingPageClickJumpIntervalTips;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public Boolean getAdLandingPagePreConnectHostEnable() throws NullValueException {
        Boolean bool = this.adLandingPagePreConnectHostEnable;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public Integer getAdLandingPagePreloadCacheCount() throws NullValueException {
        Integer num = this.adLandingPagePreloadCacheCount;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public Boolean getAdLandingPagePreloadEnabled() throws NullValueException {
        Boolean bool = this.adLandingPagePreloadEnabled;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public Integer getAdLandingPageReportLimitTimes() throws NullValueException {
        Integer num = this.adLandingPageReportLimitTimes;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public Integer getAdLandingPageReportPageCount() throws NullValueException {
        Integer num = this.adLandingPageReportPageCount;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public String getAdLandingPageReportUrl() throws NullValueException {
        String str = this.adLandingPageReportUrl;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public Boolean getAdLandingPageReportWifiOnlyEnable() throws NullValueException {
        Boolean bool = this.adLandingPageReportWifiOnlyEnable;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public Integer getAdLynxPagePreloadCacheCount() throws NullValueException {
        Integer num = this.adLynxPagePreloadCacheCount;
        if (num != null) {
            return num;
        }
        throw new NullValueException();
    }

    public String getAnalytics() throws NullValueException {
        String str = this.analytics;
        if (str != null) {
            return str;
        }
        throw new NullValueException();
    }

    public Boolean getEnableDynamicNavbar() throws NullValueException {
        Boolean bool = this.enableDynamicNavbar;
        if (bool != null) {
            return bool;
        }
        throw new NullValueException();
    }

    public void setAdLandPageAutoJumpDialogWhiteList(List<String> list) {
        this.adLandPageAutoJumpDialogWhiteList = list;
    }

    public void setAdLandingBlockDefaultUrl(String str) {
        this.adLandingBlockDefaultUrl = str;
    }

    public void setAdLandingBlockList(List<String> list) {
        this.adLandingBlockList = list;
    }

    public void setClickAutoJumpAllowList(List<String> list) {
        this.clickAutoJumpAllowList = list;
    }
}
