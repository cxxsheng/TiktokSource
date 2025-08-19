package com.ss.android.ugc.aweme.notmaintenance.publish;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class NearbyLandingWelcomeConfig implements Serializable {

    @SerializedName("city_poi_lottie_url")
    public final String cityAnimUrl;

    @SerializedName("city_poi_show_times")
    public final int cityShowTimes;

    @SerializedName("life_poi_lottie_url")
    public final String lifeAnimUrl;

    @SerializedName("life_poi_show_times")
    public final int lifeShowTimes;

    public final NearbyLandingWelcomeConfig copy(String str, String str2, int i, int i2) {
        return new NearbyLandingWelcomeConfig(str, str2, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NearbyLandingWelcomeConfig)) {
            return false;
        }
        NearbyLandingWelcomeConfig nearbyLandingWelcomeConfig = (NearbyLandingWelcomeConfig) obj;
        return Intrinsics.areEqual(this.cityAnimUrl, nearbyLandingWelcomeConfig.cityAnimUrl) && Intrinsics.areEqual(this.lifeAnimUrl, nearbyLandingWelcomeConfig.lifeAnimUrl) && this.cityShowTimes == nearbyLandingWelcomeConfig.cityShowTimes && this.lifeShowTimes == nearbyLandingWelcomeConfig.lifeShowTimes;
    }

    public int hashCode() {
        String str = this.cityAnimUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.lifeAnimUrl;
        return ((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.cityShowTimes) * 31) + this.lifeShowTimes;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyLandingWelcomeConfig(cityAnimUrl=");
        sb.append(this.cityAnimUrl);
        sb.append(", lifeAnimUrl=");
        sb.append(this.lifeAnimUrl);
        sb.append(", cityShowTimes=");
        sb.append(this.cityShowTimes);
        sb.append(", lifeShowTimes=");
        sb.append(this.lifeShowTimes);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCityAnimUrl() {
        return this.cityAnimUrl;
    }

    public final int getCityShowTimes() {
        return this.cityShowTimes;
    }

    public final String getLifeAnimUrl() {
        return this.lifeAnimUrl;
    }

    public final int getLifeShowTimes() {
        return this.lifeShowTimes;
    }

    public NearbyLandingWelcomeConfig() {
        this("https://lf3-static.bytednsdoc.com/obj/eden-cn/ky_fiyhlu_zlp/ljhwZthlaukjlkulzlp/nearby_landing_opt/cityAnim.zip", "https://lf3-static.bytednsdoc.com/obj/eden-cn/ky_fiyhlu_zlp/ljhwZthlaukjlkulzlp/nearby_landing_opt/lifeAnim.zip", 1, 1);
    }

    public NearbyLandingWelcomeConfig(String str, String str2, int i, int i2) {
        this.cityAnimUrl = str;
        this.lifeAnimUrl = str2;
        this.cityShowTimes = i;
        this.lifeShowTimes = i2;
    }
}
