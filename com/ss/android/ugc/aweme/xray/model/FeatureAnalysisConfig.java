package com.ss.android.ugc.aweme.xray.model;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class FeatureAnalysisConfig {
    public final String creationId;
    public final List<String> frameList;
    public final long timeout;

    public final FeatureAnalysisConfig copy(List<String> frameList, long j, String str) {
        Intrinsics.checkNotNullParameter(frameList, "frameList");
        return new FeatureAnalysisConfig(frameList, j, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeatureAnalysisConfig)) {
            return false;
        }
        FeatureAnalysisConfig featureAnalysisConfig = (FeatureAnalysisConfig) obj;
        return Intrinsics.areEqual(this.frameList, featureAnalysisConfig.frameList) && this.timeout == featureAnalysisConfig.timeout && Intrinsics.areEqual(this.creationId, featureAnalysisConfig.creationId);
    }

    public int hashCode() {
        int iHashCode = this.frameList.hashCode() * 31;
        long j = this.timeout;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.creationId;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeatureAnalysisConfig(frameList=");
        sb.append(this.frameList);
        sb.append(", timeout=");
        sb.append(this.timeout);
        sb.append(", creationId=");
        sb.append(this.creationId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final List<String> getFrameList() {
        return this.frameList;
    }

    public final long getTimeout() {
        return this.timeout;
    }

    public FeatureAnalysisConfig(List<String> frameList, long j, String str) {
        Intrinsics.checkNotNullParameter(frameList, "frameList");
        this.frameList = frameList;
        this.timeout = j;
        this.creationId = str;
    }

    public FeatureAnalysisConfig(List list, long j, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new ArrayList() : list, (i & 2) != 0 ? ABManager.getInstance().getLongValue(true, "local_feature_analysis_timeout", 31744, 5000L) : j, str);
    }
}
