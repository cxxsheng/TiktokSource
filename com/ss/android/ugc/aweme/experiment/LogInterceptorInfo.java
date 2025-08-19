package com.ss.android.ugc.aweme.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class LogInterceptorInfo {

    @SerializedName("forbidden_param")
    public final Set<String> cuttingProperties;
    public final String event;

    @SerializedName("chance")
    public final int sampling;

    @SerializedName("force_alog")
    public final boolean transferStorage;

    public final LogInterceptorInfo copy(int i, boolean z, Set<String> set, String str) {
        return new LogInterceptorInfo(i, z, set, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LogInterceptorInfo)) {
            return false;
        }
        LogInterceptorInfo logInterceptorInfo = (LogInterceptorInfo) obj;
        return this.sampling == logInterceptorInfo.sampling && this.transferStorage == logInterceptorInfo.transferStorage && Intrinsics.areEqual(this.cuttingProperties, logInterceptorInfo.cuttingProperties) && Intrinsics.areEqual(this.event, logInterceptorInfo.event);
    }

    public int hashCode() {
        int i = ((this.sampling * 31) + (this.transferStorage ? 1231 : 1237)) * 31;
        Set<String> set = this.cuttingProperties;
        int iHashCode = (i + (set == null ? 0 : set.hashCode())) * 31;
        String str = this.event;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogInterceptorInfo(sampling=");
        sb.append(this.sampling);
        sb.append(", transferStorage=");
        sb.append(this.transferStorage);
        sb.append(", cuttingProperties=");
        sb.append(this.cuttingProperties);
        sb.append(", event=");
        sb.append(this.event);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Set<String> getCuttingProperties() {
        return this.cuttingProperties;
    }

    public final String getEvent() {
        return this.event;
    }

    public final int getSampling() {
        return this.sampling;
    }

    public final boolean getTransferStorage() {
        return this.transferStorage;
    }

    public LogInterceptorInfo() {
        this(0, false, null, "");
    }

    public LogInterceptorInfo(int i, boolean z, Set<String> set, String str) {
        this.sampling = i;
        this.transferStorage = z;
        this.cuttingProperties = set;
        this.event = str;
    }
}
