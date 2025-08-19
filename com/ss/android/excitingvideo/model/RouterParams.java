package com.ss.android.excitingvideo.model;

import X.C02I3;
import X.C21472218tp;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.excitingvideo.utils.BaseAdTypeAdapter;
import com.ss.android.excitingvideo.utils.GsonUtil;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* loaded from: classes40.dex */
public final class RouterParams {
    public static final C21472218tp Companion = new C21472218tp();

    @SerializedName("app_data")
    public String appData;

    @SerializedName("base_ad")
    @JsonAdapter(BaseAdTypeAdapter.class)
    public BaseAd baseAd;

    @SerializedName("is_ad_routing")
    public Boolean isAdRouting;

    @SerializedName("micro_app_url")
    public String microAppUrl;

    @SerializedName("native_site_ad_info")
    public String nativeSiteAdInfo;

    @SerializedName("native_site_config")
    public NativeSiteConfig nativeSiteConfig;

    @SerializedName("open_url")
    public String openUrl;

    @SerializedName("open_urls")
    public List<C02I3> openUrls;

    @SerializedName("site_id")
    public String siteId;

    @SerializedName("track")
    public String trackParams;

    @SerializedName("wc_miniapp_info")
    public WeChatMiniAppInfo weChatMiniAppInfo;

    @SerializedName("web_title")
    public String webTitle;

    @SerializedName("web_url")
    public String webUrl;

    @JvmStatic
    public static final RouterParams fromBaseAd(BaseAd baseAd) {
        Companion.getClass();
        return C21472218tp.LIZ(baseAd);
    }

    public final String getAppData() {
        return this.appData;
    }

    public final BaseAd getBaseAd() {
        return this.baseAd;
    }

    public final String getMicroAppUrl() {
        return this.microAppUrl;
    }

    public final String getNativeSiteAdInfo() {
        return this.nativeSiteAdInfo;
    }

    public final NativeSiteConfig getNativeSiteConfig() {
        return this.nativeSiteConfig;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final List<C02I3> getOpenUrls() {
        return this.openUrls;
    }

    public final String getSiteId() {
        return this.siteId;
    }

    public final String getTrackParams() {
        return this.trackParams;
    }

    public final WeChatMiniAppInfo getWeChatMiniAppInfo() {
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

    public RouterParams(BaseAd baseAd, String str, String str2, String str3, String str4, NativeSiteConfig nativeSiteConfig, String str5, String str6, String str7, WeChatMiniAppInfo weChatMiniAppInfo, String str8, Boolean bool, List<C02I3> list) {
        this.baseAd = baseAd;
        this.openUrl = str;
        this.webUrl = str2;
        this.webTitle = str3;
        this.microAppUrl = str4;
        this.nativeSiteConfig = nativeSiteConfig;
        this.nativeSiteAdInfo = str5;
        this.appData = str6;
        this.siteId = str7;
        this.weChatMiniAppInfo = weChatMiniAppInfo;
        this.trackParams = str8;
        this.isAdRouting = bool;
        this.openUrls = list;
    }

    public RouterParams() {
        this(null, null, null, null, null, null, null, null, null, null, null, Boolean.TRUE, null);
    }

    public RouterParams(BaseAd baseAd) {
        this(baseAd, null, null, null, null, null, null, null, null, null, null, Boolean.TRUE, null);
    }

    public RouterParams(BaseAd baseAd, String str) {
        this(baseAd, str, null, null, null, null, null, null, null, null, null, Boolean.TRUE, null);
    }

    public RouterParams(BaseAd baseAd, String str, String str2) {
        this(baseAd, str, str2, null, null, null, null, null, null, null, null, Boolean.TRUE, null);
    }

    public RouterParams(BaseAd baseAd, String str, String str2, String str3) {
        this(baseAd, str, str2, str3, null, null, null, null, null, null, null, Boolean.TRUE, null);
    }

    public RouterParams(BaseAd baseAd, String str, String str2, String str3, String str4) {
        this(baseAd, str, str2, str3, str4, null, null, null, null, null, null, Boolean.TRUE, null);
    }

    public final String toJson() {
        return GsonProtectorUtils.toJson(GsonUtil.INSTANCE.getGson(), this);
    }

    public final void setAdRouting(Boolean bool) {
        this.isAdRouting = bool;
    }

    public final void setAppData(String str) {
        this.appData = str;
    }

    public final void setBaseAd(BaseAd baseAd) {
        this.baseAd = baseAd;
    }

    public final void setMicroAppUrl(String str) {
        this.microAppUrl = str;
    }

    public final void setNativeSiteAdInfo(String str) {
        this.nativeSiteAdInfo = str;
    }

    public final void setNativeSiteConfig(NativeSiteConfig nativeSiteConfig) {
        this.nativeSiteConfig = nativeSiteConfig;
    }

    public final void setOpenUrl(String str) {
        this.openUrl = str;
    }

    public final void setOpenUrls(List<C02I3> list) {
        this.openUrls = list;
    }

    public final void setSiteId(String str) {
        this.siteId = str;
    }

    public final void setTrackParams(String str) {
        this.trackParams = str;
    }

    public final void setWeChatMiniAppInfo(WeChatMiniAppInfo weChatMiniAppInfo) {
        this.weChatMiniAppInfo = weChatMiniAppInfo;
    }

    public final void setWebTitle(String str) {
        this.webTitle = str;
    }

    public final void setWebUrl(String str) {
        this.webUrl = str;
    }

    @JvmStatic
    public static final RouterParams fromJson(String str) {
        Companion.getClass();
        if (str == null) {
            return null;
        }
        return (RouterParams) GsonProtectorUtils.fromJson(GsonUtil.INSTANCE.getGson(), str, RouterParams.class);
    }

    public RouterParams(BaseAd baseAd, String str, String str2, String str3, String str4, NativeSiteConfig nativeSiteConfig) {
        this(baseAd, str, str2, str3, str4, nativeSiteConfig, null, null, null, null, null, Boolean.TRUE, null);
    }

    public RouterParams(BaseAd baseAd, String str, String str2, String str3, String str4, NativeSiteConfig nativeSiteConfig, String str5) {
        this(baseAd, str, str2, str3, str4, nativeSiteConfig, str5, null, null, null, null, Boolean.TRUE, null);
    }

    public RouterParams(BaseAd baseAd, String str, String str2, String str3, String str4, NativeSiteConfig nativeSiteConfig, String str5, String str6) {
        this(baseAd, str, str2, str3, str4, nativeSiteConfig, str5, str6, null, null, null, Boolean.TRUE, null);
    }

    public RouterParams(BaseAd baseAd, String str, String str2, String str3, String str4, NativeSiteConfig nativeSiteConfig, String str5, String str6, String str7) {
        this(baseAd, str, str2, str3, str4, nativeSiteConfig, str5, str6, str7, null, null, Boolean.TRUE, null);
    }

    public RouterParams(BaseAd baseAd, String str, String str2, String str3, String str4, NativeSiteConfig nativeSiteConfig, String str5, String str6, String str7, WeChatMiniAppInfo weChatMiniAppInfo) {
        this(baseAd, str, str2, str3, str4, nativeSiteConfig, str5, str6, str7, weChatMiniAppInfo, null, Boolean.TRUE, null);
    }

    public RouterParams(BaseAd baseAd, String str, String str2, String str3, String str4, NativeSiteConfig nativeSiteConfig, String str5, String str6, String str7, WeChatMiniAppInfo weChatMiniAppInfo, String str8) {
        this(baseAd, str, str2, str3, str4, nativeSiteConfig, str5, str6, str7, weChatMiniAppInfo, str8, Boolean.TRUE, null);
    }

    public RouterParams(BaseAd baseAd, String str, String str2, String str3, String str4, NativeSiteConfig nativeSiteConfig, String str5, String str6, String str7, WeChatMiniAppInfo weChatMiniAppInfo, String str8, Boolean bool) {
        this(baseAd, str, str2, str3, str4, nativeSiteConfig, str5, str6, str7, weChatMiniAppInfo, str8, bool, null);
    }
}
