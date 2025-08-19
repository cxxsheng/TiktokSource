package com.ss.android.ugc.aweme.bizmodule.diamond.api;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyDiamondGlobalReportParams {

    @SerializedName("current_location_city")
    public final String current_location_city;

    public final NearbyDiamondGlobalReportParams copy(String str) {
        return new NearbyDiamondGlobalReportParams(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof NearbyDiamondGlobalReportParams) && Intrinsics.areEqual(this.current_location_city, ((NearbyDiamondGlobalReportParams) obj).current_location_city);
    }

    public int hashCode() {
        String str = this.current_location_city;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyDiamondGlobalReportParams(current_location_city=");
        sb.append(this.current_location_city);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCurrent_location_city() {
        return this.current_location_city;
    }

    public NearbyDiamondGlobalReportParams() {
        this(null);
    }

    public NearbyDiamondGlobalReportParams(String str) {
        this.current_location_city = str;
    }
}
