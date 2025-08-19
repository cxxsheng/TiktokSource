package com.ss.android.ugc.campaign.coin.task;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AssistantGuideResponse {

    @SerializedName("data")
    public final CoinPendantConf data;

    @SerializedName("status_code")
    public final int errorNumber;

    @SerializedName("prompts")
    public final String errorTips;

    public final AssistantGuideResponse copy(int i, String str, CoinPendantConf coinPendantConf) {
        return new AssistantGuideResponse(i, str, coinPendantConf);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AssistantGuideResponse)) {
            return false;
        }
        AssistantGuideResponse assistantGuideResponse = (AssistantGuideResponse) obj;
        return this.errorNumber == assistantGuideResponse.errorNumber && Intrinsics.areEqual(this.errorTips, assistantGuideResponse.errorTips) && Intrinsics.areEqual(this.data, assistantGuideResponse.data);
    }

    public int hashCode() {
        int i = this.errorNumber * 31;
        String str = this.errorTips;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        CoinPendantConf coinPendantConf = this.data;
        return iHashCode + (coinPendantConf != null ? coinPendantConf.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AssistantGuideResponse(errorNumber=");
        sb.append(this.errorNumber);
        sb.append(", errorTips=");
        sb.append(this.errorTips);
        sb.append(", data=");
        sb.append(this.data);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CoinPendantConf getData() {
        return this.data;
    }

    public final int getErrorNumber() {
        return this.errorNumber;
    }

    public final String getErrorTips() {
        return this.errorTips;
    }

    public AssistantGuideResponse() {
        this(-1, null, null);
    }

    public final boolean isApiSuccess() {
        if (this.errorNumber == 0) {
            return true;
        }
        return false;
    }

    public AssistantGuideResponse(int i, String str, CoinPendantConf coinPendantConf) {
        this.errorNumber = i;
        this.errorTips = str;
        this.data = coinPendantConf;
    }
}
