package com.ss.android.ugc.aweme.basic.experiment.setting;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyGrouponTrackParamsCheck {

    @SerializedName("check_event_maps")
    public final Map<String, List<NearbyTrackVerifyData>> checkEventMap;

    @SerializedName("enable_out_groupon_verify_track")
    public final boolean enableOutGrouponCheck;

    public final NearbyGrouponTrackParamsCheck copy(Map<String, ? extends List<NearbyTrackVerifyData>> map, boolean z) {
        return new NearbyGrouponTrackParamsCheck(map, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyGrouponTrackParamsCheck)) {
            return false;
        }
        NearbyGrouponTrackParamsCheck nearbyGrouponTrackParamsCheck = (NearbyGrouponTrackParamsCheck) obj;
        return Intrinsics.areEqual(this.checkEventMap, nearbyGrouponTrackParamsCheck.checkEventMap) && this.enableOutGrouponCheck == nearbyGrouponTrackParamsCheck.enableOutGrouponCheck;
    }

    public int hashCode() {
        Map<String, List<NearbyTrackVerifyData>> map = this.checkEventMap;
        return ((map == null ? 0 : map.hashCode()) * 31) + (this.enableOutGrouponCheck ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyGrouponTrackParamsCheck(checkEventMap=");
        sb.append(this.checkEventMap);
        sb.append(", enableOutGrouponCheck=");
        sb.append(this.enableOutGrouponCheck);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, List<NearbyTrackVerifyData>> getCheckEventMap() {
        return this.checkEventMap;
    }

    public final boolean getEnableOutGrouponCheck() {
        return this.enableOutGrouponCheck;
    }

    public NearbyGrouponTrackParamsCheck() {
        this(null, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NearbyGrouponTrackParamsCheck(Map<String, ? extends List<NearbyTrackVerifyData>> map, boolean z) {
        this.checkEventMap = map;
        this.enableOutGrouponCheck = z;
    }
}
