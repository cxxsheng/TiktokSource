package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AggregatedCommonResult<T> {

    @SerializedName("data")
    public final T data;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final AggregatedExtra extra;

    @SerializedName("status_code")
    public final int statusCode;

    @SerializedName("status_message")
    public final String statusMsg;

    public final AggregatedCommonResult<T> copy(int i, String statusMsg, T t2, AggregatedExtra extra) {
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        Intrinsics.checkNotNullParameter(extra, "extra");
        return new AggregatedCommonResult<>(i, statusMsg, t2, extra);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AggregatedCommonResult)) {
            return false;
        }
        AggregatedCommonResult aggregatedCommonResult = (AggregatedCommonResult) obj;
        return this.statusCode == aggregatedCommonResult.statusCode && Intrinsics.areEqual(this.statusMsg, aggregatedCommonResult.statusMsg) && Intrinsics.areEqual(this.data, aggregatedCommonResult.data) && Intrinsics.areEqual(this.extra, aggregatedCommonResult.extra);
    }

    public int hashCode() {
        int iHashCode = ((this.statusCode * 31) + this.statusMsg.hashCode()) * 31;
        T t2 = this.data;
        return ((iHashCode + (t2 == null ? 0 : t2.hashCode())) * 31) + this.extra.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AggregatedCommonResult(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final T getData() {
        return this.data;
    }

    public final AggregatedExtra getExtra() {
        return this.extra;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public AggregatedCommonResult(int i, String statusMsg, T t2, AggregatedExtra extra) {
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.statusCode = i;
        this.statusMsg = statusMsg;
        this.data = t2;
        this.extra = extra;
    }
}
