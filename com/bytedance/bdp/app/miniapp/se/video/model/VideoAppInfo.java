package com.bytedance.bdp.app.miniapp.se.video.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class VideoAppInfo implements Serializable {

    @SerializedName("appIconUrl")
    public final String appIconUrl;

    @SerializedName("appId")
    public final String appId;

    @SerializedName("appName")
    public final String appName;

    @SerializedName("currentPage")
    public final String currentPage;

    @SerializedName("launchFrom")
    public final String launchFrom;

    @SerializedName("token")
    public final String token;

    public final VideoAppInfo copy(String appId, String appName, String appIconUrl, String launchFrom, String currentPage, String str) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(appIconUrl, "appIconUrl");
        Intrinsics.checkNotNullParameter(launchFrom, "launchFrom");
        Intrinsics.checkNotNullParameter(currentPage, "currentPage");
        return new VideoAppInfo(appId, appName, appIconUrl, launchFrom, currentPage, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoAppInfo)) {
            return false;
        }
        VideoAppInfo videoAppInfo = (VideoAppInfo) obj;
        return Intrinsics.areEqual(this.appId, videoAppInfo.appId) && Intrinsics.areEqual(this.appName, videoAppInfo.appName) && Intrinsics.areEqual(this.appIconUrl, videoAppInfo.appIconUrl) && Intrinsics.areEqual(this.launchFrom, videoAppInfo.launchFrom) && Intrinsics.areEqual(this.currentPage, videoAppInfo.currentPage) && Intrinsics.areEqual(this.token, videoAppInfo.token);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.appId.hashCode() * 31) + this.appName.hashCode()) * 31) + this.appIconUrl.hashCode()) * 31) + this.launchFrom.hashCode()) * 31) + this.currentPage.hashCode()) * 31;
        String str = this.token;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoAppInfo(appId=");
        sb.append(this.appId);
        sb.append(", appName=");
        sb.append(this.appName);
        sb.append(", appIconUrl=");
        sb.append(this.appIconUrl);
        sb.append(", launchFrom=");
        sb.append(this.launchFrom);
        sb.append(", currentPage=");
        sb.append(this.currentPage);
        sb.append(", token=");
        sb.append(this.token);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAppIconUrl() {
        return this.appIconUrl;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getCurrentPage() {
        return this.currentPage;
    }

    public final String getLaunchFrom() {
        return this.launchFrom;
    }

    public final String getToken() {
        return this.token;
    }

    public VideoAppInfo(String appId, String appName, String appIconUrl, String launchFrom, String currentPage, String str) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(appIconUrl, "appIconUrl");
        Intrinsics.checkNotNullParameter(launchFrom, "launchFrom");
        Intrinsics.checkNotNullParameter(currentPage, "currentPage");
        this.appId = appId;
        this.appName = appName;
        this.appIconUrl = appIconUrl;
        this.launchFrom = launchFrom;
        this.currentPage = currentPage;
        this.token = str;
    }
}
