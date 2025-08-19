package com.ss.android.ugc.aweme.rewarded_ad.model;

import java.util.List;

/* loaded from: classes40.dex */
public final class AdInfo {
    public long adId;
    public String appData;
    public String appName;
    public List<String> clickTrackUrlList;
    public long creativeId;
    public int downloadMode;
    public String downloadUrl;
    public Boolean isAdRouting = Boolean.TRUE;
    public int linkMode;
    public String logExtra;
    public String mpUrl;
    public String nativeSiteAdInfo;
    public String nativeSiteConfig;
    public String openUrl;
    public String packageName;
    public String quickAppUrl;
    public String siteId;
    public String trackParams;
    public String type;
    public String weChatMiniAppInfo;
    public String webTitle;
    public String webUrl;

    public final long getAdId() {
        return this.adId;
    }

    public final String getAppData() {
        return this.appData;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final List<String> getClickTrackUrlList() {
        return this.clickTrackUrlList;
    }

    public final long getCreativeId() {
        return this.creativeId;
    }

    public final int getDownloadMode() {
        return this.downloadMode;
    }

    public final String getDownloadUrl() {
        return this.downloadUrl;
    }

    public final int getLinkMode() {
        return this.linkMode;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final String getMpUrl() {
        return this.mpUrl;
    }

    public final String getNativeSiteAdInfo() {
        return this.nativeSiteAdInfo;
    }

    public final String getNativeSiteConfig() {
        return this.nativeSiteConfig;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getQuickAppUrl() {
        return this.quickAppUrl;
    }

    public final String getSiteId() {
        return this.siteId;
    }

    public final String getTrackParams() {
        return this.trackParams;
    }

    public final String getType() {
        return this.type;
    }

    public final String getWeChatMiniAppInfo() {
        return this.weChatMiniAppInfo;
    }

    public final String getWebTitle() {
        return this.webTitle;
    }

    public final String getWebUrl() {
        return this.webUrl;
    }

    public final Boolean isAdRouting() {
        return this.isAdRouting;
    }

    public static final class Builder extends LightBuilder<AdInfo> {
        public Builder() {
            super(new AdInfo());
        }
    }

    public final void setAdId(long j) {
        this.adId = j;
    }

    public final void setAdRouting(Boolean bool) {
        this.isAdRouting = bool;
    }

    public final void setAppData(String str) {
        this.appData = str;
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    public final void setClickTrackUrlList(List<String> list) {
        this.clickTrackUrlList = list;
    }

    public final void setCreativeId(long j) {
        this.creativeId = j;
    }

    public final void setDownloadMode(int i) {
        this.downloadMode = i;
    }

    public final void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    public final void setLinkMode(int i) {
        this.linkMode = i;
    }

    public final void setLogExtra(String str) {
        this.logExtra = str;
    }

    public final void setMpUrl(String str) {
        this.mpUrl = str;
    }

    public final void setNativeSiteAdInfo(String str) {
        this.nativeSiteAdInfo = str;
    }

    public final void setNativeSiteConfig(String str) {
        this.nativeSiteConfig = str;
    }

    public final void setOpenUrl(String str) {
        this.openUrl = str;
    }

    public final void setPackageName(String str) {
        this.packageName = str;
    }

    public final void setQuickAppUrl(String str) {
        this.quickAppUrl = str;
    }

    public final void setSiteId(String str) {
        this.siteId = str;
    }

    public final void setTrackParams(String str) {
        this.trackParams = str;
    }

    public final void setType(String str) {
        this.type = str;
    }

    public final void setWeChatMiniAppInfo(String str) {
        this.weChatMiniAppInfo = str;
    }

    public final void setWebTitle(String str) {
        this.webTitle = str;
    }

    public final void setWebUrl(String str) {
        this.webUrl = str;
    }
}
