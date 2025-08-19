package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class PreloadGeckoConfig {

    @SerializedName("access_key_debug")
    public final String accessKeyDebug;

    @SerializedName("access_key_online")
    public final String accessKeyOnline;

    @SerializedName("channel_name")
    public final String channelName;

    @SerializedName("clear_time_interval")
    public final Integer clearTimeInterval;

    @SerializedName("component_id")
    public final String componentId;

    public final PreloadGeckoConfig copy(String str, String str2, String str3, Integer num, String str4) {
        return new PreloadGeckoConfig(str, str2, str3, num, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreloadGeckoConfig)) {
            return false;
        }
        PreloadGeckoConfig preloadGeckoConfig = (PreloadGeckoConfig) obj;
        return Intrinsics.areEqual(this.channelName, preloadGeckoConfig.channelName) && Intrinsics.areEqual(this.accessKeyDebug, preloadGeckoConfig.accessKeyDebug) && Intrinsics.areEqual(this.accessKeyOnline, preloadGeckoConfig.accessKeyOnline) && Intrinsics.areEqual(this.clearTimeInterval, preloadGeckoConfig.clearTimeInterval) && Intrinsics.areEqual(this.componentId, preloadGeckoConfig.componentId);
    }

    public int hashCode() {
        String str = this.channelName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.accessKeyDebug;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.accessKeyOnline;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.clearTimeInterval;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.componentId;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadGeckoConfig(channelName=");
        sb.append(this.channelName);
        sb.append(", accessKeyDebug=");
        sb.append(this.accessKeyDebug);
        sb.append(", accessKeyOnline=");
        sb.append(this.accessKeyOnline);
        sb.append(", clearTimeInterval=");
        sb.append(this.clearTimeInterval);
        sb.append(", componentId=");
        sb.append(this.componentId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAccessKeyDebug() {
        return this.accessKeyDebug;
    }

    public final String getAccessKeyOnline() {
        return this.accessKeyOnline;
    }

    public final String getChannelName() {
        return this.channelName;
    }

    public final Integer getClearTimeInterval() {
        return this.clearTimeInterval;
    }

    public final String getComponentId() {
        return this.componentId;
    }

    public PreloadGeckoConfig() {
        this(null, null, null, null, null);
    }

    public PreloadGeckoConfig(String str, String str2, String str3, Integer num, String str4) {
        this.channelName = str;
        this.accessKeyDebug = str2;
        this.accessKeyOnline = str3;
        this.clearTimeInterval = num;
        this.componentId = str4;
    }
}
