package com.ss.android.ugc.aweme.bullet.bridge.ad.upload_third_app_info;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class UploadThirdAppInfoRequestBody implements Serializable {

    @SerializedName("ad_info")
    public final AdInfo adInfo;

    @SerializedName("app_info")
    public final AppInfo appInfo;

    @SerializedName("validate_info")
    public final ValidateInfo validateInfo;

    public final UploadThirdAppInfoRequestBody copy(ValidateInfo validateInfo, AppInfo appInfo, AdInfo adInfo) {
        return new UploadThirdAppInfoRequestBody(validateInfo, appInfo, adInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UploadThirdAppInfoRequestBody)) {
            return false;
        }
        UploadThirdAppInfoRequestBody uploadThirdAppInfoRequestBody = (UploadThirdAppInfoRequestBody) obj;
        return Intrinsics.areEqual(this.validateInfo, uploadThirdAppInfoRequestBody.validateInfo) && Intrinsics.areEqual(this.appInfo, uploadThirdAppInfoRequestBody.appInfo) && Intrinsics.areEqual(this.adInfo, uploadThirdAppInfoRequestBody.adInfo);
    }

    public int hashCode() {
        ValidateInfo validateInfo = this.validateInfo;
        int iHashCode = (validateInfo == null ? 0 : validateInfo.hashCode()) * 31;
        AppInfo appInfo = this.appInfo;
        int iHashCode2 = (iHashCode + (appInfo == null ? 0 : appInfo.hashCode())) * 31;
        AdInfo adInfo = this.adInfo;
        return iHashCode2 + (adInfo != null ? adInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UploadThirdAppInfoRequestBody(validateInfo=");
        sb.append(this.validateInfo);
        sb.append(", appInfo=");
        sb.append(this.appInfo);
        sb.append(", adInfo=");
        sb.append(this.adInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final AdInfo getAdInfo() {
        return this.adInfo;
    }

    public final AppInfo getAppInfo() {
        return this.appInfo;
    }

    public final ValidateInfo getValidateInfo() {
        return this.validateInfo;
    }

    public UploadThirdAppInfoRequestBody() {
        this(null, null, null);
    }

    public UploadThirdAppInfoRequestBody(ValidateInfo validateInfo, AppInfo appInfo, AdInfo adInfo) {
        this.validateInfo = validateInfo;
        this.appInfo = appInfo;
        this.adInfo = adInfo;
    }
}
