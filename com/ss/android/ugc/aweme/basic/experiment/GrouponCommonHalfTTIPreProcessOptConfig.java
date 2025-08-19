package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponCommonHalfTTIPreProcessOptConfig {

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("pre_load")
    public final boolean preLoad;

    @SerializedName("pre_request")
    public final boolean preRequest;

    @SerializedName("pre_request_configs")
    public final List<GrouponCommonHalfPreRequestConfig> preRequestConfigs;

    public final GrouponCommonHalfTTIPreProcessOptConfig copy(boolean z, boolean z2, boolean z3, List<GrouponCommonHalfPreRequestConfig> list) {
        return new GrouponCommonHalfTTIPreProcessOptConfig(z, z2, z3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GrouponCommonHalfTTIPreProcessOptConfig)) {
            return false;
        }
        GrouponCommonHalfTTIPreProcessOptConfig grouponCommonHalfTTIPreProcessOptConfig = (GrouponCommonHalfTTIPreProcessOptConfig) obj;
        return this.enable == grouponCommonHalfTTIPreProcessOptConfig.enable && this.preRequest == grouponCommonHalfTTIPreProcessOptConfig.preRequest && this.preLoad == grouponCommonHalfTTIPreProcessOptConfig.preLoad && Intrinsics.areEqual(this.preRequestConfigs, grouponCommonHalfTTIPreProcessOptConfig.preRequestConfigs);
    }

    public int hashCode() {
        int i = (((((this.enable ? 1231 : 1237) * 31) + (this.preRequest ? 1231 : 1237)) * 31) + (this.preLoad ? 1231 : 1237)) * 31;
        List<GrouponCommonHalfPreRequestConfig> list = this.preRequestConfigs;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponCommonHalfTTIPreProcessOptConfig(enable=");
        sb.append(this.enable);
        sb.append(", preRequest=");
        sb.append(this.preRequest);
        sb.append(", preLoad=");
        sb.append(this.preLoad);
        sb.append(", preRequestConfigs=");
        sb.append(this.preRequestConfigs);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getPreLoad() {
        return this.preLoad;
    }

    public final boolean getPreRequest() {
        return this.preRequest;
    }

    public final List<GrouponCommonHalfPreRequestConfig> getPreRequestConfigs() {
        return this.preRequestConfigs;
    }

    public GrouponCommonHalfTTIPreProcessOptConfig() {
        this(false, false, false, null);
    }

    public GrouponCommonHalfTTIPreProcessOptConfig(boolean z, boolean z2, boolean z3, List<GrouponCommonHalfPreRequestConfig> list) {
        this.enable = z;
        this.preRequest = z2;
        this.preLoad = z3;
        this.preRequestConfigs = list;
    }
}
