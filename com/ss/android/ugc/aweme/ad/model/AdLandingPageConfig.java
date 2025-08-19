package com.ss.android.ugc.aweme.ad.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes26.dex */
public class AdLandingPageConfig implements Serializable {

    @SerializedName("ad_landing_page_auto_jump_dialog_white_list")
    public List<String> adLandPageAutoJumpDialogWhiteList;

    @SerializedName("ad_landing_block_default_url")
    public String adLandingBlockDefaultUrl;

    @SerializedName("ad_landing_page_block_list")
    public List<String> adLandingBlockList;

    @SerializedName("ad_landing_page_auto_jump_allow_list")
    public List<String> autoJumpAllowList;

    @SerializedName("ad_landing_page_auto_jump_intercept_list")
    public List<String> autoJumpInterceptList;

    @SerializedName("ad_landing_page_click_jump_interval")
    public int autoJumpInterval;

    @SerializedName("ad_landing_page_click_jump_interval_tips")
    public String autoJumpIntervalTips;

    @SerializedName("ad_landing_page_click_auto_jump_allow_list")
    public List<String> clickAutoJumpAllowList;

    @SerializedName("ad_landing_page_click_jump_allow_list")
    public List<String> clickJumpAllowList;

    @SerializedName("ad_landing_page_pause_list")
    public List<String> pauseList;

    @SerializedName("ad_splash_landing_page_auto_jump_allow_list")
    public List<String> splashAdAutoJumpAllowList;

    @SerializedName("ad_landing_page_auto_jump_control_enabled")
    public boolean jumpControlEnabled = true;

    @SerializedName("ad_landing_page_click_jump_control_enabled")
    public boolean clickControlEnabled = true;

    public List<String> getAdLandPageAutoJumpDialogWhiteList() {
        return this.adLandPageAutoJumpDialogWhiteList;
    }

    public String getAdLandingBlockDefaultUrl() {
        return this.adLandingBlockDefaultUrl;
    }

    public List<String> getAdLandingBlockList() {
        return this.adLandingBlockList;
    }

    public List<String> getAutoJumpAllowList() {
        return this.autoJumpAllowList;
    }

    public List<String> getAutoJumpInterceptList() {
        return this.autoJumpInterceptList;
    }

    public int getAutoJumpInterval() {
        return this.autoJumpInterval;
    }

    public String getAutoJumpIntervalTips() {
        return this.autoJumpIntervalTips;
    }

    public List<String> getClickAutoJumpAllowList() {
        return this.clickAutoJumpAllowList;
    }

    public List<String> getClickJumpAllowList() {
        return this.clickJumpAllowList;
    }

    public List<String> getPauseList() {
        return this.pauseList;
    }

    public List<String> getSplashAdAutoJumpAllowList() {
        return this.splashAdAutoJumpAllowList;
    }

    public boolean isClickControlEnabled() {
        return this.clickControlEnabled;
    }

    public boolean isJumpControlEnabled() {
        return this.jumpControlEnabled;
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

    public void setAutoJumpAllowList(List<String> list) {
        this.autoJumpAllowList = list;
    }

    public void setAutoJumpInterceptList(List<String> list) {
        this.autoJumpInterceptList = list;
    }

    public void setAutoJumpInterval(int i) {
        this.autoJumpInterval = i;
    }

    public void setAutoJumpIntervalTips(String str) {
        this.autoJumpIntervalTips = str;
    }

    public void setClickAutoJumpAllowList(List<String> list) {
        this.clickAutoJumpAllowList = list;
    }

    public void setClickControlEnabled(boolean z) {
        this.clickControlEnabled = z;
    }

    public void setClickJumpAllowList(List<String> list) {
        this.clickJumpAllowList = list;
    }

    public void setJumpControlEnabled(boolean z) {
        this.jumpControlEnabled = z;
    }

    public void setPauseList(List<String> list) {
        this.pauseList = list;
    }

    public void setSplashAdAutoJumpAllowList(List<String> list) {
        this.splashAdAutoJumpAllowList = list;
    }
}
