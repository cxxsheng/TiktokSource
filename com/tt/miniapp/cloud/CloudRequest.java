package com.tt.miniapp.cloud;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class CloudRequest {
    public final ApiMetric apiMetric;
    public final String apiRtType;
    public final CloudPrefetchTask task;
    public final boolean usePrefetchCache;

    private Object[] getObjects() {
        return new Object[]{this.apiMetric, Boolean.valueOf(this.usePrefetchCache), this.task, this.apiRtType};
    }

    public final CloudRequest copy(ApiMetric apiMetric, boolean z, CloudPrefetchTask task, String apiRtType) {
        Intrinsics.checkNotNullParameter(apiMetric, "apiMetric");
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(apiRtType, "apiRtType");
        return new CloudRequest(apiMetric, z, task, apiRtType);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CloudRequest) {
            return CheckNpe.checkEqual(((CloudRequest) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CloudRequest:%s,%s,%s,%s", getObjects());
    }

    public final ApiMetric getApiMetric() {
        return this.apiMetric;
    }

    public final String getApiRtType() {
        return this.apiRtType;
    }

    public final CloudPrefetchTask getTask() {
        return this.task;
    }

    public final boolean getUsePrefetchCache() {
        return this.usePrefetchCache;
    }

    public CloudRequest(ApiMetric apiMetric, boolean z, CloudPrefetchTask task, String apiRtType) {
        Intrinsics.checkNotNullParameter(apiMetric, "apiMetric");
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(apiRtType, "apiRtType");
        this.apiMetric = apiMetric;
        this.usePrefetchCache = z;
        this.task = task;
        this.apiRtType = apiRtType;
    }
}
