package com.ss.android.ugc.aweme.basic.experiment;

import X.C993120bqF;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class RefactorConfig {

    @SerializedName("append_queries")
    public final List<C993120bqF> appendQueries;

    @SerializedName("async_enable")
    public final boolean asyncEnable;

    @SerializedName("config")
    public final int config;

    @SerializedName("pre_decode_config")
    public final PreDecodeConfig preDecodeConfig;

    public final RefactorConfig copy(int i, boolean z, PreDecodeConfig preDecodeConfig, List<C993120bqF> list) {
        return new RefactorConfig(i, z, preDecodeConfig, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RefactorConfig)) {
            return false;
        }
        RefactorConfig refactorConfig = (RefactorConfig) obj;
        return this.config == refactorConfig.config && this.asyncEnable == refactorConfig.asyncEnable && Intrinsics.areEqual(this.preDecodeConfig, refactorConfig.preDecodeConfig) && Intrinsics.areEqual(this.appendQueries, refactorConfig.appendQueries);
    }

    public int hashCode() {
        int i = ((this.config * 31) + (this.asyncEnable ? 1231 : 1237)) * 31;
        PreDecodeConfig preDecodeConfig = this.preDecodeConfig;
        int iHashCode = (i + (preDecodeConfig == null ? 0 : preDecodeConfig.hashCode())) * 31;
        List<C993120bqF> list = this.appendQueries;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefactorConfig(config=");
        sb.append(this.config);
        sb.append(", asyncEnable=");
        sb.append(this.asyncEnable);
        sb.append(", preDecodeConfig=");
        sb.append(this.preDecodeConfig);
        sb.append(", appendQueries=");
        sb.append(this.appendQueries);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C993120bqF> getAppendQueries() {
        return this.appendQueries;
    }

    public final boolean getAsyncEnable() {
        return this.asyncEnable;
    }

    public final int getConfig() {
        return this.config;
    }

    public final PreDecodeConfig getPreDecodeConfig() {
        return this.preDecodeConfig;
    }

    public RefactorConfig() {
        this(-1, false, null, null);
    }

    public RefactorConfig(int i, boolean z, PreDecodeConfig preDecodeConfig, List<C993120bqF> list) {
        this.config = i;
        this.asyncEnable = z;
        this.preDecodeConfig = preDecodeConfig;
        this.appendQueries = list;
    }
}
