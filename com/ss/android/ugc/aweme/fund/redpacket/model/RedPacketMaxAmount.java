package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class RedPacketMaxAmount implements Serializable {

    @SerializedName("available_duration")
    public final String availableDuration;

    @SerializedName("amount_max_limit")
    public final String limitMaxAmount;

    public final RedPacketMaxAmount copy(String str, String str2) {
        return new RedPacketMaxAmount(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RedPacketMaxAmount)) {
            return false;
        }
        RedPacketMaxAmount redPacketMaxAmount = (RedPacketMaxAmount) obj;
        return Intrinsics.areEqual(this.availableDuration, redPacketMaxAmount.availableDuration) && Intrinsics.areEqual(this.limitMaxAmount, redPacketMaxAmount.limitMaxAmount);
    }

    public int hashCode() {
        String str = this.availableDuration;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.limitMaxAmount;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketMaxAmount(availableDuration=");
        sb.append(this.availableDuration);
        sb.append(", limitMaxAmount=");
        sb.append(this.limitMaxAmount);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAvailableDuration() {
        return this.availableDuration;
    }

    public final String getLimitMaxAmount() {
        return this.limitMaxAmount;
    }

    public RedPacketMaxAmount() {
        this(null, null);
    }

    public RedPacketMaxAmount(String str, String str2) {
        this.availableDuration = str;
        this.limitMaxAmount = str2;
    }
}
