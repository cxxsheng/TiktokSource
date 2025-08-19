package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class RTMClockMsg {

    @SerializedName("type")
    public final Integer messageType;

    @SerializedName("replier_time")
    public final Double replierLocalTime;

    @SerializedName("requester_time")
    public final Double requesterLocalTime;

    public final RTMClockMsg copy(Integer num, Double d, Double d2) {
        return new RTMClockMsg(num, d, d2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RTMClockMsg)) {
            return false;
        }
        RTMClockMsg rTMClockMsg = (RTMClockMsg) obj;
        return Intrinsics.areEqual(this.messageType, rTMClockMsg.messageType) && Intrinsics.areEqual((Object) this.requesterLocalTime, (Object) rTMClockMsg.requesterLocalTime) && Intrinsics.areEqual((Object) this.replierLocalTime, (Object) rTMClockMsg.replierLocalTime);
    }

    public int hashCode() {
        Integer num = this.messageType;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Double d = this.requesterLocalTime;
        int iHashCode2 = (iHashCode + (d == null ? 0 : d.hashCode())) * 31;
        Double d2 = this.replierLocalTime;
        return iHashCode2 + (d2 != null ? d2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RTMClockMsg(messageType=");
        sb.append(this.messageType);
        sb.append(", requesterLocalTime=");
        sb.append(this.requesterLocalTime);
        sb.append(", replierLocalTime=");
        sb.append(this.replierLocalTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getMessageType() {
        return this.messageType;
    }

    public final Double getReplierLocalTime() {
        return this.replierLocalTime;
    }

    public final Double getRequesterLocalTime() {
        return this.requesterLocalTime;
    }

    public RTMClockMsg() {
        this(Integer.valueOf(RTMClockMsgType.REQUEST.getValue()), Double.valueOf(0.0d), Double.valueOf(0.0d));
    }

    public RTMClockMsg(Integer num, Double d, Double d2) {
        this.messageType = num;
        this.requesterLocalTime = d;
        this.replierLocalTime = d2;
    }
}
