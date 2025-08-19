package com.ss.android.ugc.aweme.commerce.service.models;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PromotionAppointment implements Serializable {

    @SerializedName("appointment_num")
    public int appointmentNum;

    @SerializedName("is_appointment")
    public boolean isAppointment;

    @SerializedName("server_time")
    public long serverTime;

    @SerializedName("show_label")
    public String showLabel;

    @SerializedName("show_text")
    public String showText;

    @SerializedName("start_time")
    public long startTime;

    @SerializedName("start_time_text")
    public String startTimeText;

    public final PromotionAppointment copy(long j, long j2, String str, String str2, String str3, boolean z, int i) {
        return new PromotionAppointment(j, j2, str, str2, str3, z, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromotionAppointment)) {
            return false;
        }
        PromotionAppointment promotionAppointment = (PromotionAppointment) obj;
        return this.startTime == promotionAppointment.startTime && this.serverTime == promotionAppointment.serverTime && Intrinsics.areEqual(this.startTimeText, promotionAppointment.startTimeText) && Intrinsics.areEqual(this.showText, promotionAppointment.showText) && Intrinsics.areEqual(this.showLabel, promotionAppointment.showLabel) && this.isAppointment == promotionAppointment.isAppointment && this.appointmentNum == promotionAppointment.appointmentNum;
    }

    public int hashCode() {
        long j = this.startTime;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.serverTime;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        String str = this.startTimeText;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.showText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.showLabel;
        return ((((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.isAppointment ? 1231 : 1237)) * 31) + this.appointmentNum;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionAppointment(startTime=");
        sb.append(this.startTime);
        sb.append(", serverTime=");
        sb.append(this.serverTime);
        sb.append(", startTimeText=");
        sb.append(this.startTimeText);
        sb.append(", showText=");
        sb.append(this.showText);
        sb.append(", showLabel=");
        sb.append(this.showLabel);
        sb.append(", isAppointment=");
        sb.append(this.isAppointment);
        sb.append(", appointmentNum=");
        sb.append(this.appointmentNum);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAppointmentNum() {
        return this.appointmentNum;
    }

    public final long getServerTime() {
        return this.serverTime;
    }

    public final String getShowLabel() {
        return this.showLabel;
    }

    public final String getShowText() {
        return this.showText;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final String getStartTimeText() {
        return this.startTimeText;
    }

    public final boolean isAppointment() {
        return this.isAppointment;
    }

    public PromotionAppointment() {
        this(0L, 0L, "", "", "", false, 0);
    }

    public final void setAppointment(boolean z) {
        this.isAppointment = z;
    }

    public final void setAppointmentNum(int i) {
        this.appointmentNum = i;
    }

    public final void setServerTime(long j) {
        this.serverTime = j;
    }

    public final void setShowLabel(String str) {
        this.showLabel = str;
    }

    public final void setShowText(String str) {
        this.showText = str;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setStartTimeText(String str) {
        this.startTimeText = str;
    }

    public PromotionAppointment(long j, long j2, String str, String str2, String str3, boolean z, int i) {
        this.startTime = j;
        this.serverTime = j2;
        this.startTimeText = str;
        this.showText = str2;
        this.showLabel = str3;
        this.isAppointment = z;
        this.appointmentNum = i;
    }
}
