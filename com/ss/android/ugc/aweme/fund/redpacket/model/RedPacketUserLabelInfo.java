package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class RedPacketUserLabelInfo implements Serializable {

    @SerializedName("label_text")
    public final String labelText;

    @SerializedName("label_type")
    public final Integer labelType;

    public final RedPacketUserLabelInfo copy(Integer num, String str) {
        return new RedPacketUserLabelInfo(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RedPacketUserLabelInfo)) {
            return false;
        }
        RedPacketUserLabelInfo redPacketUserLabelInfo = (RedPacketUserLabelInfo) obj;
        return Intrinsics.areEqual(this.labelType, redPacketUserLabelInfo.labelType) && Intrinsics.areEqual(this.labelText, redPacketUserLabelInfo.labelText);
    }

    public int hashCode() {
        Integer num = this.labelType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.labelText;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketUserLabelInfo(labelType=");
        sb.append(this.labelType);
        sb.append(", labelText=");
        sb.append(this.labelText);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getLabelText() {
        return this.labelText;
    }

    public final Integer getLabelType() {
        return this.labelType;
    }

    public RedPacketUserLabelInfo() {
        this(null, null);
    }

    public RedPacketUserLabelInfo(Integer num, String str) {
        this.labelType = num;
        this.labelText = str;
    }
}
