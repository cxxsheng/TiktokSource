package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SecurityToastConfigResponse {

    @SerializedName("biz_scene")
    public String bizScene;

    @SerializedName("toast_code")
    public String interventionCode;

    @SerializedName("toast_config")
    public XrSecurityInterventionConfig interventionConfig;

    public final SecurityToastConfigResponse copy(String str, String str2, XrSecurityInterventionConfig xrSecurityInterventionConfig) {
        return new SecurityToastConfigResponse(str, str2, xrSecurityInterventionConfig);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SecurityToastConfigResponse)) {
            return false;
        }
        SecurityToastConfigResponse securityToastConfigResponse = (SecurityToastConfigResponse) obj;
        return Intrinsics.areEqual(this.bizScene, securityToastConfigResponse.bizScene) && Intrinsics.areEqual(this.interventionCode, securityToastConfigResponse.interventionCode) && Intrinsics.areEqual(this.interventionConfig, securityToastConfigResponse.interventionConfig);
    }

    public int hashCode() {
        String str = this.bizScene;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.interventionCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        XrSecurityInterventionConfig xrSecurityInterventionConfig = this.interventionConfig;
        return iHashCode2 + (xrSecurityInterventionConfig != null ? xrSecurityInterventionConfig.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SecurityToastConfigResponse(bizScene=");
        sb.append(this.bizScene);
        sb.append(", interventionCode=");
        sb.append(this.interventionCode);
        sb.append(", interventionConfig=");
        sb.append(this.interventionConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBizScene() {
        return this.bizScene;
    }

    public final String getInterventionCode() {
        return this.interventionCode;
    }

    public final XrSecurityInterventionConfig getInterventionConfig() {
        return this.interventionConfig;
    }

    public SecurityToastConfigResponse() {
        this(null, null, null);
    }

    public final void setBizScene(String str) {
        this.bizScene = str;
    }

    public final void setInterventionCode(String str) {
        this.interventionCode = str;
    }

    public final void setInterventionConfig(XrSecurityInterventionConfig xrSecurityInterventionConfig) {
        this.interventionConfig = xrSecurityInterventionConfig;
    }

    public SecurityToastConfigResponse(String str, String str2, XrSecurityInterventionConfig xrSecurityInterventionConfig) {
        this.bizScene = str;
        this.interventionCode = str2;
        this.interventionConfig = xrSecurityInterventionConfig;
    }
}
