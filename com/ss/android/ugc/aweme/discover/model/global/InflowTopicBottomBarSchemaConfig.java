package com.ss.android.ugc.aweme.discover.model.global;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class InflowTopicBottomBarSchemaConfig {

    @SerializedName("bottom_bar_config")
    public final BottomBarConfig bottomBarConfig;

    @SerializedName("feed_track_params")
    public final String feedTrackParams;

    @SerializedName("shoot_track_params")
    public final String shootTrackParams;

    @SerializedName("shoot_way")
    public final String shootWay;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InflowTopicBottomBarSchemaConfig)) {
            return false;
        }
        InflowTopicBottomBarSchemaConfig inflowTopicBottomBarSchemaConfig = (InflowTopicBottomBarSchemaConfig) obj;
        return Intrinsics.areEqual(this.bottomBarConfig, inflowTopicBottomBarSchemaConfig.bottomBarConfig) && Intrinsics.areEqual(this.shootWay, inflowTopicBottomBarSchemaConfig.shootWay) && Intrinsics.areEqual(this.shootTrackParams, inflowTopicBottomBarSchemaConfig.shootTrackParams) && Intrinsics.areEqual(this.feedTrackParams, inflowTopicBottomBarSchemaConfig.feedTrackParams);
    }

    public final int hashCode() {
        BottomBarConfig bottomBarConfig = this.bottomBarConfig;
        int iHashCode = (bottomBarConfig == null ? 0 : bottomBarConfig.hashCode()) * 31;
        String str = this.shootWay;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.shootTrackParams;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.feedTrackParams;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InflowTopicBottomBarSchemaConfig(bottomBarConfig=");
        sb.append(this.bottomBarConfig);
        sb.append(", shootWay=");
        sb.append(this.shootWay);
        sb.append(", shootTrackParams=");
        sb.append(this.shootTrackParams);
        sb.append(", feedTrackParams=");
        sb.append(this.feedTrackParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BottomBarConfig LIZ() {
        return this.bottomBarConfig;
    }

    public final String LIZIZ() {
        return this.feedTrackParams;
    }

    public final String LIZJ() {
        return this.shootTrackParams;
    }

    public final String LIZLLL() {
        return this.shootWay;
    }

    public InflowTopicBottomBarSchemaConfig() {
        this(null, null, null, null);
    }

    public InflowTopicBottomBarSchemaConfig(BottomBarConfig bottomBarConfig, String str, String str2, String str3) {
        this.bottomBarConfig = bottomBarConfig;
        this.shootWay = str;
        this.shootTrackParams = str2;
        this.feedTrackParams = str3;
    }
}
