package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MessageTypeData implements Serializable {

    @SerializedName("awe_type")
    public final List<Integer> aweType;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public final Integer messageType;

    public final MessageTypeData copy(Integer num, List<Integer> list) {
        return new MessageTypeData(num, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MessageTypeData)) {
            return false;
        }
        MessageTypeData messageTypeData = (MessageTypeData) obj;
        return Intrinsics.areEqual(this.messageType, messageTypeData.messageType) && Intrinsics.areEqual(this.aweType, messageTypeData.aweType);
    }

    public int hashCode() {
        Integer num = this.messageType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<Integer> list = this.aweType;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageTypeData(messageType=");
        sb.append(this.messageType);
        sb.append(", aweType=");
        sb.append(this.aweType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Integer> getAweType() {
        return this.aweType;
    }

    public final Integer getMessageType() {
        return this.messageType;
    }

    public MessageTypeData() {
        this(0, null);
    }

    public MessageTypeData(Integer num, List<Integer> list) {
        this.messageType = num;
        this.aweType = list;
    }
}
