package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class RTMMsg {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("type")
    public final Integer type;

    public final RTMMsg copy(Integer num, String str) {
        return new RTMMsg(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RTMMsg)) {
            return false;
        }
        RTMMsg rTMMsg = (RTMMsg) obj;
        return Intrinsics.areEqual(this.type, rTMMsg.type) && Intrinsics.areEqual(this.content, rTMMsg.content);
    }

    public int hashCode() {
        Integer num = this.type;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.content;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RTMMsg(type=");
        sb.append(this.type);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContent() {
        return this.content;
    }

    public final Integer getType() {
        return this.type;
    }

    public RTMMsg() {
        this(Integer.valueOf(RTMType.NONE.getValue()), "");
    }

    public RTMMsg(Integer num, String str) {
        this.type = num;
        this.content = str;
    }
}
