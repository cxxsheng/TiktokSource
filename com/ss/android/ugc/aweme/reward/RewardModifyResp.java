package com.ss.android.ugc.aweme.reward;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RewardModifyResp implements Serializable {

    @SerializedName("status_code")
    public final Integer statusCode;

    @SerializedName("status_msg")
    public String statusMsg;

    public final RewardModifyResp copy(Integer num, String str) {
        return new RewardModifyResp(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RewardModifyResp)) {
            return false;
        }
        RewardModifyResp rewardModifyResp = (RewardModifyResp) obj;
        return Intrinsics.areEqual(this.statusCode, rewardModifyResp.statusCode) && Intrinsics.areEqual(this.statusMsg, rewardModifyResp.statusMsg);
    }

    public int hashCode() {
        Integer num = this.statusCode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.statusMsg;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RewardModifyResp(statusCode=");
        sb.append(this.statusCode);
        sb.append(", statusMsg=");
        sb.append(this.statusMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    public RewardModifyResp() {
        this(-1, "");
    }

    public final void setStatusMsg(String str) {
        this.statusMsg = str;
    }

    public RewardModifyResp(Integer num, String str) {
        this.statusCode = num;
        this.statusMsg = str;
    }
}
