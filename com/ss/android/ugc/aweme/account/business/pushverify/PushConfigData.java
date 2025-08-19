package com.ss.android.ugc.aweme.account.business.pushverify;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class PushConfigData {

    @SerializedName("click_retry_period")
    public final long clickRetryPeriod;

    @SerializedName("hint_content")
    public final String hitContent;

    @SerializedName("request_retry_period")
    public final long requestRetryPeriod;

    public final PushConfigData copy(String str, long j, long j2) {
        return new PushConfigData(str, j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PushConfigData)) {
            return false;
        }
        PushConfigData pushConfigData = (PushConfigData) obj;
        return Intrinsics.areEqual(this.hitContent, pushConfigData.hitContent) && this.requestRetryPeriod == pushConfigData.requestRetryPeriod && this.clickRetryPeriod == pushConfigData.clickRetryPeriod;
    }

    public int hashCode() {
        String str = this.hitContent;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.requestRetryPeriod;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.clickRetryPeriod;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PushConfigData(hitContent=");
        sb.append(this.hitContent);
        sb.append(", requestRetryPeriod=");
        sb.append(this.requestRetryPeriod);
        sb.append(", clickRetryPeriod=");
        sb.append(this.clickRetryPeriod);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getClickRetryPeriod() {
        return this.clickRetryPeriod;
    }

    public final String getHitContent() {
        return this.hitContent;
    }

    public final long getRequestRetryPeriod() {
        return this.requestRetryPeriod;
    }

    public PushConfigData() {
        this("1. 抖音Pad已经给你的手机发送了推送通知\n2. 你可以直接打开抖音App或者点击推送通知进入到登录确认页面\n3. 该推送的有效期是5分钟，如超时未确认，请选择其他方式或重新确认", 5000L, 300L);
    }

    public PushConfigData(String str, long j, long j2) {
        this.hitContent = str;
        this.requestRetryPeriod = j;
        this.clickRetryPeriod = j2;
    }
}
