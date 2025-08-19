package com.ss.android.ugc.aweme.ad.hybrid.impl.bridges.nagivate;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class NavigateModel implements Serializable {
    public final Config config;
    public final CallData data;

    @SerializedName("log_data")
    public final LogData logData;

    @SerializedName("mp_url")
    public final String mpUrl;

    @SerializedName("open_url")
    public final String openUrl;

    @SerializedName("web_url")
    public final String webUrl;

    public final NavigateModel copy(String str, String str2, String str3, CallData callData, LogData logData, Config config) {
        return new NavigateModel(str, str2, str3, callData, logData, config);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NavigateModel)) {
            return false;
        }
        NavigateModel navigateModel = (NavigateModel) obj;
        return Intrinsics.areEqual(this.openUrl, navigateModel.openUrl) && Intrinsics.areEqual(this.webUrl, navigateModel.webUrl) && Intrinsics.areEqual(this.mpUrl, navigateModel.mpUrl) && Intrinsics.areEqual(this.data, navigateModel.data) && Intrinsics.areEqual(this.logData, navigateModel.logData) && Intrinsics.areEqual(this.config, navigateModel.config);
    }

    public int hashCode() {
        String str = this.openUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.webUrl;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mpUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        CallData callData = this.data;
        int iHashCode4 = (iHashCode3 + (callData == null ? 0 : callData.hashCode())) * 31;
        LogData logData = this.logData;
        int iHashCode5 = (iHashCode4 + (logData == null ? 0 : logData.hashCode())) * 31;
        Config config = this.config;
        return iHashCode5 + (config != null ? config.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NavigateModel(openUrl=");
        sb.append(this.openUrl);
        sb.append(", webUrl=");
        sb.append(this.webUrl);
        sb.append(", mpUrl=");
        sb.append(this.mpUrl);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", logData=");
        sb.append(this.logData);
        sb.append(", config=");
        sb.append(this.config);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Config getConfig() {
        return this.config;
    }

    public final CallData getData() {
        return this.data;
    }

    public final LogData getLogData() {
        return this.logData;
    }

    public final String getMpUrl() {
        return this.mpUrl;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final String getWebUrl() {
        return this.webUrl;
    }

    public NavigateModel() {
        this("", "", "", null, null, null);
    }

    public NavigateModel(String str, String str2, String str3, CallData callData, LogData logData, Config config) {
        this.openUrl = str;
        this.webUrl = str2;
        this.mpUrl = str3;
        this.data = callData;
        this.logData = logData;
        this.config = config;
    }
}
