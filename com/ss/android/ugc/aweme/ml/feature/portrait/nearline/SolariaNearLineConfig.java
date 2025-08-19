package com.ss.android.ugc.aweme.ml.feature.portrait.nearline;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* loaded from: classes4.dex */
public final class SolariaNearLineConfig {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("extra_feature_list")
    public Map<String, Integer> extraFeatureList;

    @SerializedName("extra_support")
    public List<String> extraSupport;

    @SerializedName("off_peak")
    public int offPeak;

    @SerializedName("off_peak_support")
    public List<String> offPeakSupport;

    @SerializedName("worm_delay")
    public int wormDelay;

    @SerializedName("cold_delay")
    public int coldDelay = 3000;

    @SerializedName("interval")
    public int interval = 300000;

    public final int getColdDelay() {
        return this.coldDelay;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final Map<String, Integer> getExtraFeatureList() {
        return this.extraFeatureList;
    }

    public final List<String> getExtraSupport() {
        return this.extraSupport;
    }

    public final int getInterval() {
        return this.interval;
    }

    public final int getOffPeak() {
        return this.offPeak;
    }

    public final List<String> getOffPeakSupport() {
        return this.offPeakSupport;
    }

    public final int getWormDelay() {
        return this.wormDelay;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SolariaNearLineConfig(enable=");
        sb.append(this.enable);
        sb.append(", coldDelay=");
        sb.append(this.coldDelay);
        sb.append(", interval=");
        sb.append(this.interval);
        sb.append(", offPeak:");
        sb.append(this.offPeak);
        sb.append(", offPeakSupport=");
        sb.append(this.offPeakSupport);
        sb.append(", extraSupport=");
        sb.append(this.extraSupport);
        sb.append(", extraFeatureList=");
        sb.append(this.extraFeatureList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setColdDelay(int i) {
        this.coldDelay = i;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setExtraFeatureList(Map<String, Integer> map) {
        this.extraFeatureList = map;
    }

    public final void setExtraSupport(List<String> list) {
        this.extraSupport = list;
    }

    public final void setInterval(int i) {
        this.interval = i;
    }

    public final void setOffPeak(int i) {
        this.offPeak = i;
    }

    public final void setOffPeakSupport(List<String> list) {
        this.offPeakSupport = list;
    }

    public final void setWormDelay(int i) {
        this.wormDelay = i;
    }
}
