package com.ss.android.ugc.aweme.fund.redpacket.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class IMRedPacketDetailRewardConfig implements Serializable {

    @SerializedName("detail_reward_desc")
    public final String detailRewardDesc;

    @SerializedName("receive_user_reward_desc")
    public final String receiveUserRewardDesc;

    public final IMRedPacketDetailRewardConfig copy(String str, String str2) {
        return new IMRedPacketDetailRewardConfig(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IMRedPacketDetailRewardConfig)) {
            return false;
        }
        IMRedPacketDetailRewardConfig iMRedPacketDetailRewardConfig = (IMRedPacketDetailRewardConfig) obj;
        return Intrinsics.areEqual(this.receiveUserRewardDesc, iMRedPacketDetailRewardConfig.receiveUserRewardDesc) && Intrinsics.areEqual(this.detailRewardDesc, iMRedPacketDetailRewardConfig.detailRewardDesc);
    }

    public int hashCode() {
        String str = this.receiveUserRewardDesc;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.detailRewardDesc;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMRedPacketDetailRewardConfig(receiveUserRewardDesc=");
        sb.append(this.receiveUserRewardDesc);
        sb.append(", detailRewardDesc=");
        sb.append(this.detailRewardDesc);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getDetailRewardDesc() {
        return this.detailRewardDesc;
    }

    public final String getReceiveUserRewardDesc() {
        return this.receiveUserRewardDesc;
    }

    public IMRedPacketDetailRewardConfig() {
        this(null, null);
    }

    public IMRedPacketDetailRewardConfig(String str, String str2) {
        this.receiveUserRewardDesc = str;
        this.detailRewardDesc = str2;
    }
}
