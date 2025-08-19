package com.ss.android.ugc.aweme.commerce.sdk.intercepter;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class TransferInterceptorConfig implements Serializable {

    @SerializedName("android_time_out")
    public Long androidTimeOut;

    @SerializedName("appear_loading_time")
    public Long appearLoadingTime;

    @SerializedName("schema_url")
    public String dolphinUrl;

    @SerializedName("enable_deep_link")
    public Boolean enableDeepLink;

    @SerializedName("enable_loading_anim")
    public Boolean enableLoadAnim;

    @SerializedName("js_url")
    public String jsUrl;

    @SerializedName("allow_net_opt_config")
    public Map<String, ? extends List<String>> netOptConfig;

    /* renamed from: switch, reason: not valid java name */
    @SerializedName("switch")
    public Boolean f28switch;

    public final TransferInterceptorConfig copy(Boolean bool, String str, Boolean bool2, Boolean bool3, String str2, Long l, Long l2, Map<String, ? extends List<String>> map) {
        return new TransferInterceptorConfig(bool, str, bool2, bool3, str2, l, l2, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransferInterceptorConfig)) {
            return false;
        }
        TransferInterceptorConfig transferInterceptorConfig = (TransferInterceptorConfig) obj;
        return Intrinsics.areEqual(this.f28switch, transferInterceptorConfig.f28switch) && Intrinsics.areEqual(this.jsUrl, transferInterceptorConfig.jsUrl) && Intrinsics.areEqual(this.enableLoadAnim, transferInterceptorConfig.enableLoadAnim) && Intrinsics.areEqual(this.enableDeepLink, transferInterceptorConfig.enableDeepLink) && Intrinsics.areEqual(this.dolphinUrl, transferInterceptorConfig.dolphinUrl) && Intrinsics.areEqual(this.androidTimeOut, transferInterceptorConfig.androidTimeOut) && Intrinsics.areEqual(this.appearLoadingTime, transferInterceptorConfig.appearLoadingTime) && Intrinsics.areEqual(this.netOptConfig, transferInterceptorConfig.netOptConfig);
    }

    public int hashCode() {
        Boolean bool = this.f28switch;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.jsUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool2 = this.enableLoadAnim;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.enableDeepLink;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str2 = this.dolphinUrl;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.androidTimeOut;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.appearLoadingTime;
        int iHashCode7 = (iHashCode6 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Map<String, ? extends List<String>> map = this.netOptConfig;
        return iHashCode7 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransferInterceptorConfig(switch=");
        sb.append(this.f28switch);
        sb.append(", jsUrl=");
        sb.append(this.jsUrl);
        sb.append(", enableLoadAnim=");
        sb.append(this.enableLoadAnim);
        sb.append(", enableDeepLink=");
        sb.append(this.enableDeepLink);
        sb.append(", dolphinUrl=");
        sb.append(this.dolphinUrl);
        sb.append(", androidTimeOut=");
        sb.append(this.androidTimeOut);
        sb.append(", appearLoadingTime=");
        sb.append(this.appearLoadingTime);
        sb.append(", netOptConfig=");
        sb.append(this.netOptConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long getAndroidTimeOut() {
        return this.androidTimeOut;
    }

    public final Long getAppearLoadingTime() {
        return this.appearLoadingTime;
    }

    public final String getDolphinUrl() {
        return this.dolphinUrl;
    }

    public final Boolean getEnableDeepLink() {
        return this.enableDeepLink;
    }

    public final Boolean getEnableLoadAnim() {
        return this.enableLoadAnim;
    }

    public final String getJsUrl() {
        return this.jsUrl;
    }

    public final Map<String, List<String>> getNetOptConfig() {
        return this.netOptConfig;
    }

    public final Boolean getSwitch() {
        return this.f28switch;
    }

    public TransferInterceptorConfig() {
        this(null, null, null, null, null, null, null, null);
    }

    public final void setAndroidTimeOut(Long l) {
        this.androidTimeOut = l;
    }

    public final void setAppearLoadingTime(Long l) {
        this.appearLoadingTime = l;
    }

    public final void setDolphinUrl(String str) {
        this.dolphinUrl = str;
    }

    public final void setEnableDeepLink(Boolean bool) {
        this.enableDeepLink = bool;
    }

    public final void setEnableLoadAnim(Boolean bool) {
        this.enableLoadAnim = bool;
    }

    public final void setJsUrl(String str) {
        this.jsUrl = str;
    }

    public final void setNetOptConfig(Map<String, ? extends List<String>> map) {
        this.netOptConfig = map;
    }

    public final void setSwitch(Boolean bool) {
        this.f28switch = bool;
    }

    public TransferInterceptorConfig(Boolean bool, String str, Boolean bool2, Boolean bool3, String str2, Long l, Long l2, Map<String, ? extends List<String>> map) {
        this.f28switch = bool;
        this.jsUrl = str;
        this.enableLoadAnim = bool2;
        this.enableDeepLink = bool3;
        this.dolphinUrl = str2;
        this.androidTimeOut = l;
        this.appearLoadingTime = l2;
        this.netOptConfig = map;
    }
}
