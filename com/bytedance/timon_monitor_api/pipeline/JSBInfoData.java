package com.bytedance.timon_monitor_api.pipeline;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.activity.AbsOpenSchemaRelayActivity;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes21.dex */
public final class JSBInfoData implements Serializable {

    @SerializedName("api_name")
    public String apiName;

    @SerializedName(Constants.APP_ID)
    public String appId;

    @SerializedName("app_name")
    public String appName;

    @SerializedName(AbsOpenSchemaRelayActivity.PARAMS_CLASS_NAME)
    public String className;

    @SerializedName("jsb_domain")
    public String jsbDomain;

    @SerializedName("jsb_path")
    public String jsbPath;

    @SerializedName("page_id")
    public String pageId;

    @SerializedName("page_type")
    public String pageType;

    public final Object[] LIZ() {
        return new Object[]{this.apiName, this.pageId, this.pageType, this.className, this.appId, this.appName, this.jsbPath, this.jsbDomain};
    }

    public final JSBInfoData copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        return new JSBInfoData(str, str2, str3, str4, str5, str6, str7, str8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof JSBInfoData) {
            return CheckNpe.checkEqual(((JSBInfoData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("JSBInfoData:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public final String getApiName() {
        return this.apiName;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getClassName() {
        return this.className;
    }

    public final String getJsbDomain() {
        return this.jsbDomain;
    }

    public final String getJsbPath() {
        return this.jsbPath;
    }

    public final String getPageId() {
        return this.pageId;
    }

    public final String getPageType() {
        return this.pageType;
    }

    public final void setApiName(String str) {
        this.apiName = str;
    }

    public final void setAppId(String str) {
        this.appId = str;
    }

    public final void setAppName(String str) {
        this.appName = str;
    }

    public final void setClassName(String str) {
        this.className = str;
    }

    public final void setJsbDomain(String str) {
        this.jsbDomain = str;
    }

    public final void setJsbPath(String str) {
        this.jsbPath = str;
    }

    public final void setPageId(String str) {
        this.pageId = str;
    }

    public final void setPageType(String str) {
        this.pageType = str;
    }

    public JSBInfoData(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.apiName = str;
        this.pageId = str2;
        this.pageType = str3;
        this.className = str4;
        this.appId = str5;
        this.appName = str6;
        this.jsbPath = str7;
        this.jsbDomain = str8;
    }
}
