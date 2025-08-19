package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class RedPacketReceiveConditionCheckInfo implements Serializable {

    @SerializedName("recv_button_desc")
    public final String btnText;

    @SerializedName("can_recv")
    public Boolean canReceive;

    public final RedPacketReceiveConditionCheckInfo copy(Boolean bool, String str) {
        return new RedPacketReceiveConditionCheckInfo(bool, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RedPacketReceiveConditionCheckInfo)) {
            return false;
        }
        RedPacketReceiveConditionCheckInfo redPacketReceiveConditionCheckInfo = (RedPacketReceiveConditionCheckInfo) obj;
        return Intrinsics.areEqual(this.canReceive, redPacketReceiveConditionCheckInfo.canReceive) && Intrinsics.areEqual(this.btnText, redPacketReceiveConditionCheckInfo.btnText);
    }

    public int hashCode() {
        Boolean bool = this.canReceive;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.btnText;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketReceiveConditionCheckInfo(canReceive=");
        sb.append(this.canReceive);
        sb.append(", btnText=");
        sb.append(this.btnText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBtnText() {
        return this.btnText;
    }

    public final Boolean getCanReceive() {
        return this.canReceive;
    }

    public RedPacketReceiveConditionCheckInfo() {
        this(Boolean.TRUE, "");
    }

    public final void setCanReceive(Boolean bool) {
        this.canReceive = bool;
    }

    public RedPacketReceiveConditionCheckInfo(Boolean bool, String str) {
        this.canReceive = bool;
        this.btnText = str;
    }
}
