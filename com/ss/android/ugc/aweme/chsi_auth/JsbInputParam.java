package com.ss.android.ugc.aweme.chsi_auth;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class JsbInputParam implements Serializable {

    @SerializedName("auth_config")
    public final AuthConfig authConfig;

    @SerializedName("auth_notes_url")
    public final String authNotesUrl;

    @SerializedName("chsi_origin_url")
    public final String chsiOriginUrl;

    @SerializedName("guide_config")
    public final GuideConfig guideConfig;

    @SerializedName("request_info")
    public final RequestInfo requestInfo;

    @SerializedName("security_url")
    public final String securityUrl;

    public final JsbInputParam copy(String str, String str2, String str3, GuideConfig guideConfig, RequestInfo requestInfo, AuthConfig authConfig) {
        return new JsbInputParam(str, str2, str3, guideConfig, requestInfo, authConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JsbInputParam)) {
            return false;
        }
        JsbInputParam jsbInputParam = (JsbInputParam) obj;
        return Intrinsics.areEqual(this.authNotesUrl, jsbInputParam.authNotesUrl) && Intrinsics.areEqual(this.chsiOriginUrl, jsbInputParam.chsiOriginUrl) && Intrinsics.areEqual(this.securityUrl, jsbInputParam.securityUrl) && Intrinsics.areEqual(this.guideConfig, jsbInputParam.guideConfig) && Intrinsics.areEqual(this.requestInfo, jsbInputParam.requestInfo) && Intrinsics.areEqual(this.authConfig, jsbInputParam.authConfig);
    }

    public int hashCode() {
        String str = this.authNotesUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.chsiOriginUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.securityUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        GuideConfig guideConfig = this.guideConfig;
        int iHashCode4 = (iHashCode3 + (guideConfig == null ? 0 : guideConfig.hashCode())) * 31;
        RequestInfo requestInfo = this.requestInfo;
        int iHashCode5 = (iHashCode4 + (requestInfo == null ? 0 : requestInfo.hashCode())) * 31;
        AuthConfig authConfig = this.authConfig;
        return iHashCode5 + (authConfig != null ? authConfig.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JsbInputParam(authNotesUrl=");
        sb.append(this.authNotesUrl);
        sb.append(", chsiOriginUrl=");
        sb.append(this.chsiOriginUrl);
        sb.append(", securityUrl=");
        sb.append(this.securityUrl);
        sb.append(", guideConfig=");
        sb.append(this.guideConfig);
        sb.append(", requestInfo=");
        sb.append(this.requestInfo);
        sb.append(", authConfig=");
        sb.append(this.authConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AuthConfig getAuthConfig() {
        return this.authConfig;
    }

    public final String getAuthNotesUrl() {
        return this.authNotesUrl;
    }

    public final String getChsiOriginUrl() {
        return this.chsiOriginUrl;
    }

    public final GuideConfig getGuideConfig() {
        return this.guideConfig;
    }

    public final RequestInfo getRequestInfo() {
        return this.requestInfo;
    }

    public final String getSecurityUrl() {
        return this.securityUrl;
    }

    public JsbInputParam() {
        this(null, null, null, null, null, null);
    }

    public JsbInputParam(String str, String str2, String str3, GuideConfig guideConfig, RequestInfo requestInfo, AuthConfig authConfig) {
        this.authNotesUrl = str;
        this.chsiOriginUrl = str2;
        this.securityUrl = str3;
        this.guideConfig = guideConfig;
        this.requestInfo = requestInfo;
        this.authConfig = authConfig;
    }
}
