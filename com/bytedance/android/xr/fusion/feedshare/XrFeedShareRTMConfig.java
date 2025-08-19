package com.bytedance.android.xr.fusion.feedshare;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class XrFeedShareRTMConfig {

    @SerializedName("msg_report_sample")
    public final float msgReportSample;

    @SerializedName("rtm_add_ack")
    public final int rtmAddAck;

    @SerializedName("rtm_room_2_user")
    public final int rtmRoom2User;

    @SerializedName("use_rtm")
    public final int useRtm;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.rtmRoom2User), Integer.valueOf(this.useRtm), Float.valueOf(this.msgReportSample), Integer.valueOf(this.rtmAddAck)};
    }

    public final XrFeedShareRTMConfig copy(int i, int i2, float f, int i3) {
        return new XrFeedShareRTMConfig(i, i2, f, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof XrFeedShareRTMConfig) {
            return CheckNpe.checkEqual(((XrFeedShareRTMConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("XrFeedShareRTMConfig:%s,%s,%s,%s", getObjects());
    }

    public final float getMsgReportSample() {
        return this.msgReportSample;
    }

    public final int getRtmAddAck() {
        return this.rtmAddAck;
    }

    public final int getRtmRoom2User() {
        return this.rtmRoom2User;
    }

    public final int getUseRtm() {
        return this.useRtm;
    }

    public XrFeedShareRTMConfig() {
        this(1, 1, 0.4f, 0);
    }

    public XrFeedShareRTMConfig(int i, int i2, float f, int i3) {
        this.rtmRoom2User = i;
        this.useRtm = i2;
        this.msgReportSample = f;
        this.rtmAddAck = i3;
    }
}
