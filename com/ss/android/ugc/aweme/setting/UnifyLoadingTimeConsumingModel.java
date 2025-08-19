package com.ss.android.ugc.aweme.setting;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class UnifyLoadingTimeConsumingModel {

    @SerializedName("async_support_connect")
    public final boolean connectAsyncConfig;

    @SerializedName("high_consuming")
    public final long highConsuming;

    @SerializedName("low_consuming")
    public final long lowConsuming;

    @SerializedName("polling_config_async")
    public final PollingConfig pollingConfigAsync;

    @SerializedName("polling_config_sync")
    public final PollingConfig pollingConfigSync;

    @SerializedName("show_notice_consuming")
    public final long showNoticeConsuming;

    public final UnifyLoadingTimeConsumingModel copy(long j, long j2, long j3, PollingConfig pollingConfig, PollingConfig pollingConfig2, boolean z) {
        return new UnifyLoadingTimeConsumingModel(j, j2, j3, pollingConfig, pollingConfig2, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UnifyLoadingTimeConsumingModel)) {
            return false;
        }
        UnifyLoadingTimeConsumingModel unifyLoadingTimeConsumingModel = (UnifyLoadingTimeConsumingModel) obj;
        return this.showNoticeConsuming == unifyLoadingTimeConsumingModel.showNoticeConsuming && this.lowConsuming == unifyLoadingTimeConsumingModel.lowConsuming && this.highConsuming == unifyLoadingTimeConsumingModel.highConsuming && Intrinsics.areEqual(this.pollingConfigSync, unifyLoadingTimeConsumingModel.pollingConfigSync) && Intrinsics.areEqual(this.pollingConfigAsync, unifyLoadingTimeConsumingModel.pollingConfigAsync) && this.connectAsyncConfig == unifyLoadingTimeConsumingModel.connectAsyncConfig;
    }

    public int hashCode() {
        long j = this.showNoticeConsuming;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.lowConsuming;
        long j3 = this.highConsuming;
        int i2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) ((j3 >>> 32) ^ j3))) * 31;
        PollingConfig pollingConfig = this.pollingConfigSync;
        int iHashCode = (i2 + (pollingConfig == null ? 0 : pollingConfig.hashCode())) * 31;
        PollingConfig pollingConfig2 = this.pollingConfigAsync;
        return ((iHashCode + (pollingConfig2 != null ? pollingConfig2.hashCode() : 0)) * 31) + (this.connectAsyncConfig ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnifyLoadingTimeConsumingModel(showNoticeConsuming=");
        sb.append(this.showNoticeConsuming);
        sb.append(", lowConsuming=");
        sb.append(this.lowConsuming);
        sb.append(", highConsuming=");
        sb.append(this.highConsuming);
        sb.append(", pollingConfigSync=");
        sb.append(this.pollingConfigSync);
        sb.append(", pollingConfigAsync=");
        sb.append(this.pollingConfigAsync);
        sb.append(", connectAsyncConfig=");
        sb.append(this.connectAsyncConfig);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getConnectAsyncConfig() {
        return this.connectAsyncConfig;
    }

    public final long getHighConsuming() {
        return this.highConsuming;
    }

    public final long getLowConsuming() {
        return this.lowConsuming;
    }

    public final PollingConfig getPollingConfigAsync() {
        return this.pollingConfigAsync;
    }

    public final PollingConfig getPollingConfigSync() {
        return this.pollingConfigSync;
    }

    public final long getShowNoticeConsuming() {
        return this.showNoticeConsuming;
    }

    public UnifyLoadingTimeConsumingModel() {
        this(30000L, 30000L, 60000L, null, null, false);
    }

    public UnifyLoadingTimeConsumingModel(long j, long j2, long j3, PollingConfig pollingConfig, PollingConfig pollingConfig2, boolean z) {
        this.showNoticeConsuming = j;
        this.lowConsuming = j2;
        this.highConsuming = j3;
        this.pollingConfigSync = pollingConfig;
        this.pollingConfigAsync = pollingConfig2;
        this.connectAsyncConfig = z;
    }
}
