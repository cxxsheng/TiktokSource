package com.bytedance.android.xr.xrsdk_api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XrMsgMonitorInfo {

    @SerializedName("need_report")
    public Integer need_report;

    @SerializedName("room_id")
    public String room_id;

    @SerializedName("send_time")
    public Long send_time;

    @SerializedName("sender_uid")
    public String sender_uid;

    public final XrMsgMonitorInfo copy(String str, Long l, Integer num, String str2) {
        return new XrMsgMonitorInfo(str, l, num, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XrMsgMonitorInfo)) {
            return false;
        }
        XrMsgMonitorInfo xrMsgMonitorInfo = (XrMsgMonitorInfo) obj;
        return Intrinsics.areEqual(this.sender_uid, xrMsgMonitorInfo.sender_uid) && Intrinsics.areEqual(this.send_time, xrMsgMonitorInfo.send_time) && Intrinsics.areEqual(this.need_report, xrMsgMonitorInfo.need_report) && Intrinsics.areEqual(this.room_id, xrMsgMonitorInfo.room_id);
    }

    public int hashCode() {
        String str = this.sender_uid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.send_time;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.need_report;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.room_id;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrMsgMonitorInfo(sender_uid=");
        sb.append(this.sender_uid);
        sb.append(", send_time=");
        sb.append(this.send_time);
        sb.append(", need_report=");
        sb.append(this.need_report);
        sb.append(", room_id=");
        sb.append(this.room_id);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getNeed_report() {
        return this.need_report;
    }

    public final String getRoom_id() {
        return this.room_id;
    }

    public final Long getSend_time() {
        return this.send_time;
    }

    public final String getSender_uid() {
        return this.sender_uid;
    }

    public XrMsgMonitorInfo() {
        this("", -1L, 0, null);
    }

    public final void setNeed_report(Integer num) {
        this.need_report = num;
    }

    public final void setRoom_id(String str) {
        this.room_id = str;
    }

    public final void setSend_time(Long l) {
        this.send_time = l;
    }

    public final void setSender_uid(String str) {
        this.sender_uid = str;
    }

    public XrMsgMonitorInfo(String str, Long l, Integer num, String str2) {
        this.sender_uid = str;
        this.send_time = l;
        this.need_report = num;
        this.room_id = str2;
    }
}
