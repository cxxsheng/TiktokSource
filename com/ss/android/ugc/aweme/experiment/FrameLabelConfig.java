package com.ss.android.ugc.aweme.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FrameLabelConfig {

    @SerializedName("cold_boot_skip")
    public int coldSkipN;

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("enable_session_sample")
    public boolean enableSessionSample;

    @SerializedName("enable_user_sample")
    public boolean enableUserSample;

    @SerializedName("enable_video_inner_sample")
    public boolean enableVideoInnerSample;

    @SerializedName("enable_video_sample")
    public boolean enableVideoSample;

    @SerializedName("feed_interval")
    public long feedInterval;

    @SerializedName("target")
    public int target;

    @SerializedName("time_out_threshold")
    public long timeOutThreshold;

    @SerializedName("trigger_list")
    public List<String> triggerList;

    public final FrameLabelConfig copy(boolean z, int i, long j, long j2, boolean z2, boolean z3, boolean z4, boolean z5, List<String> list, int i2) {
        return new FrameLabelConfig(z, i, j, j2, z2, z3, z4, z5, list, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FrameLabelConfig)) {
            return false;
        }
        FrameLabelConfig frameLabelConfig = (FrameLabelConfig) obj;
        return this.enable == frameLabelConfig.enable && this.target == frameLabelConfig.target && this.feedInterval == frameLabelConfig.feedInterval && this.timeOutThreshold == frameLabelConfig.timeOutThreshold && this.enableVideoSample == frameLabelConfig.enableVideoSample && this.enableVideoInnerSample == frameLabelConfig.enableVideoInnerSample && this.enableSessionSample == frameLabelConfig.enableSessionSample && this.enableUserSample == frameLabelConfig.enableUserSample && Intrinsics.areEqual(this.triggerList, frameLabelConfig.triggerList) && this.coldSkipN == frameLabelConfig.coldSkipN;
    }

    public int hashCode() {
        int i = (((this.enable ? 1231 : 1237) * 31) + this.target) * 31;
        long j = this.feedInterval;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.timeOutThreshold;
        int i3 = (((((((((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.enableVideoSample ? 1231 : 1237)) * 31) + (this.enableVideoInnerSample ? 1231 : 1237)) * 31) + (this.enableSessionSample ? 1231 : 1237)) * 31) + (this.enableUserSample ? 1231 : 1237)) * 31;
        List<String> list = this.triggerList;
        return ((i3 + (list == null ? 0 : list.hashCode())) * 31) + this.coldSkipN;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FrameLabelConfig(enable=");
        sb.append(this.enable);
        sb.append(", target=");
        sb.append(this.target);
        sb.append(", feedInterval=");
        sb.append(this.feedInterval);
        sb.append(", timeOutThreshold=");
        sb.append(this.timeOutThreshold);
        sb.append(", enableVideoSample=");
        sb.append(this.enableVideoSample);
        sb.append(", enableVideoInnerSample=");
        sb.append(this.enableVideoInnerSample);
        sb.append(", enableSessionSample=");
        sb.append(this.enableSessionSample);
        sb.append(", enableUserSample=");
        sb.append(this.enableUserSample);
        sb.append(", triggerList=");
        sb.append(this.triggerList);
        sb.append(", coldSkipN=");
        sb.append(this.coldSkipN);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getColdSkipN() {
        return this.coldSkipN;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableSessionSample() {
        return this.enableSessionSample;
    }

    public final boolean getEnableUserSample() {
        return this.enableUserSample;
    }

    public final boolean getEnableVideoInnerSample() {
        return this.enableVideoInnerSample;
    }

    public final boolean getEnableVideoSample() {
        return this.enableVideoSample;
    }

    public final long getFeedInterval() {
        return this.feedInterval;
    }

    public final int getTarget() {
        return this.target;
    }

    public final long getTimeOutThreshold() {
        return this.timeOutThreshold;
    }

    public final List<String> getTriggerList() {
        return this.triggerList;
    }

    public FrameLabelConfig() {
        this(false, 100, 5000L, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, false, false, false, false, CollectionsKt__CollectionsJVMKt.listOf("homepage_hot"), 3);
    }

    public final void setColdSkipN(int i) {
        this.coldSkipN = i;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setEnableSessionSample(boolean z) {
        this.enableSessionSample = z;
    }

    public final void setEnableUserSample(boolean z) {
        this.enableUserSample = z;
    }

    public final void setEnableVideoInnerSample(boolean z) {
        this.enableVideoInnerSample = z;
    }

    public final void setEnableVideoSample(boolean z) {
        this.enableVideoSample = z;
    }

    public final void setFeedInterval(long j) {
        this.feedInterval = j;
    }

    public final void setTarget(int i) {
        this.target = i;
    }

    public final void setTimeOutThreshold(long j) {
        this.timeOutThreshold = j;
    }

    public final void setTriggerList(List<String> list) {
        this.triggerList = list;
    }

    public FrameLabelConfig(boolean z, int i, long j, long j2, boolean z2, boolean z3, boolean z4, boolean z5, List<String> list, int i2) {
        this.enable = z;
        this.target = i;
        this.feedInterval = j;
        this.timeOutThreshold = j2;
        this.enableVideoSample = z2;
        this.enableVideoInnerSample = z3;
        this.enableSessionSample = z4;
        this.enableUserSample = z5;
        this.triggerList = list;
        this.coldSkipN = i2;
    }
}
