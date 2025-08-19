package com.ss.android.ugc.aweme.task.tribute.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class PayTributeTaskConfData {

    @SerializedName("expire_state")
    public boolean expire;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String extra;

    @SerializedName("pendant_config")
    public final PayTributePendantConfig pendantConfig;

    @SerializedName("timer_config")
    public final PayTributeTimerConfig timerConfig;

    @SerializedName("timer_task_key")
    public final String timerTaskKey;

    public final PayTributeTaskConfData copy(String str, boolean z, PayTributeTimerConfig payTributeTimerConfig, PayTributePendantConfig payTributePendantConfig, String str2) {
        return new PayTributeTaskConfData(str, z, payTributeTimerConfig, payTributePendantConfig, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PayTributeTaskConfData)) {
            return false;
        }
        PayTributeTaskConfData payTributeTaskConfData = (PayTributeTaskConfData) obj;
        return Intrinsics.areEqual(this.timerTaskKey, payTributeTaskConfData.timerTaskKey) && this.expire == payTributeTaskConfData.expire && Intrinsics.areEqual(this.timerConfig, payTributeTaskConfData.timerConfig) && Intrinsics.areEqual(this.pendantConfig, payTributeTaskConfData.pendantConfig) && Intrinsics.areEqual(this.extra, payTributeTaskConfData.extra);
    }

    public int hashCode() {
        String str = this.timerTaskKey;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.expire ? 1231 : 1237)) * 31;
        PayTributeTimerConfig payTributeTimerConfig = this.timerConfig;
        int iHashCode2 = (iHashCode + (payTributeTimerConfig == null ? 0 : payTributeTimerConfig.hashCode())) * 31;
        PayTributePendantConfig payTributePendantConfig = this.pendantConfig;
        int iHashCode3 = (iHashCode2 + (payTributePendantConfig == null ? 0 : payTributePendantConfig.hashCode())) * 31;
        String str2 = this.extra;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PayTributeTaskConfData(timerTaskKey=");
        sb.append(this.timerTaskKey);
        sb.append(", expire=");
        sb.append(this.expire);
        sb.append(", timerConfig=");
        sb.append(this.timerConfig);
        sb.append(", pendantConfig=");
        sb.append(this.pendantConfig);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getExpire() {
        return this.expire;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final PayTributePendantConfig getPendantConfig() {
        return this.pendantConfig;
    }

    public final PayTributeTimerConfig getTimerConfig() {
        return this.timerConfig;
    }

    public final String getTimerTaskKey() {
        return this.timerTaskKey;
    }

    public PayTributeTaskConfData() {
        this(null, false, null, null, null);
    }

    public final void setExpire(boolean z) {
        this.expire = z;
    }

    public PayTributeTaskConfData(String str, boolean z, PayTributeTimerConfig payTributeTimerConfig, PayTributePendantConfig payTributePendantConfig, String str2) {
        this.timerTaskKey = str;
        this.expire = z;
        this.timerConfig = payTributeTimerConfig;
        this.pendantConfig = payTributePendantConfig;
        this.extra = str2;
    }
}
