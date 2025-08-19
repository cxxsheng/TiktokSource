package com.ss.android.ugc.playerkit.exp.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class FrameDownSampleConfig {

    /* renamed from: default, reason: not valid java name */
    @SerializedName("default_down_sample")
    public final int f75default;

    @SerializedName("origin_resolution_down_sample")
    public final Map<Integer, Integer> resolutionConfig;

    @SerializedName("sr_resolution_down_sample")
    public final Map<Integer, Integer> srResolutionConfig;

    public final FrameDownSampleConfig copy(int i, Map<Integer, Integer> map, Map<Integer, Integer> map2) {
        return new FrameDownSampleConfig(i, map, map2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FrameDownSampleConfig)) {
            return false;
        }
        FrameDownSampleConfig frameDownSampleConfig = (FrameDownSampleConfig) obj;
        return this.f75default == frameDownSampleConfig.f75default && Intrinsics.areEqual(this.resolutionConfig, frameDownSampleConfig.resolutionConfig) && Intrinsics.areEqual(this.srResolutionConfig, frameDownSampleConfig.srResolutionConfig);
    }

    public int hashCode() {
        int i = this.f75default * 31;
        Map<Integer, Integer> map = this.resolutionConfig;
        int iHashCode = (i + (map == null ? 0 : map.hashCode())) * 31;
        Map<Integer, Integer> map2 = this.srResolutionConfig;
        return iHashCode + (map2 != null ? map2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FrameDownSampleConfig(default=");
        sb.append(this.f75default);
        sb.append(", resolutionConfig=");
        sb.append(this.resolutionConfig);
        sb.append(", srResolutionConfig=");
        sb.append(this.srResolutionConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getDefault() {
        return this.f75default;
    }

    public final Map<Integer, Integer> getResolutionConfig() {
        return this.resolutionConfig;
    }

    public final Map<Integer, Integer> getSrResolutionConfig() {
        return this.srResolutionConfig;
    }

    public FrameDownSampleConfig() {
        this(1, MapsKt__MapsKt.emptyMap(), MapsKt__MapsKt.emptyMap());
    }

    public FrameDownSampleConfig(int i, Map<Integer, Integer> map, Map<Integer, Integer> map2) {
        this.f75default = i;
        this.resolutionConfig = map;
        this.srResolutionConfig = map2;
    }
}
