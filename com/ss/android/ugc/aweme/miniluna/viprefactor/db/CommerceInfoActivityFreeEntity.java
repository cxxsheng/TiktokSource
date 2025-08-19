package com.ss.android.ugc.aweme.miniluna.viprefactor.db;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CommerceInfoActivityFreeEntity {

    @SerializedName("applied_cnt")
    public final Integer appliedCnt;

    @SerializedName("calendar_dates")
    public final List<FreeVipCalendarDate> calendarDates;

    @SerializedName("end_date")
    public final String endDate;

    @SerializedName("latest_apply_date")
    public final String latestApplyDate;

    @SerializedName("show_tomorrow_info")
    public final Boolean showTomorrowInfo;

    @SerializedName("start_date")
    public final String startDate;

    public final CommerceInfoActivityFreeEntity copy(String str, String str2, Integer num, String str3, List<FreeVipCalendarDate> list, Boolean bool) {
        return new CommerceInfoActivityFreeEntity(str, str2, num, str3, list, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommerceInfoActivityFreeEntity)) {
            return false;
        }
        CommerceInfoActivityFreeEntity commerceInfoActivityFreeEntity = (CommerceInfoActivityFreeEntity) obj;
        return Intrinsics.areEqual(this.endDate, commerceInfoActivityFreeEntity.endDate) && Intrinsics.areEqual(this.startDate, commerceInfoActivityFreeEntity.startDate) && Intrinsics.areEqual(this.appliedCnt, commerceInfoActivityFreeEntity.appliedCnt) && Intrinsics.areEqual(this.latestApplyDate, commerceInfoActivityFreeEntity.latestApplyDate) && Intrinsics.areEqual(this.calendarDates, commerceInfoActivityFreeEntity.calendarDates) && Intrinsics.areEqual(this.showTomorrowInfo, commerceInfoActivityFreeEntity.showTomorrowInfo);
    }

    public int hashCode() {
        String str = this.endDate;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.startDate;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.appliedCnt;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.latestApplyDate;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<FreeVipCalendarDate> list = this.calendarDates;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.showTomorrowInfo;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommerceInfoActivityFreeEntity(endDate=");
        sb.append(this.endDate);
        sb.append(", startDate=");
        sb.append(this.startDate);
        sb.append(", appliedCnt=");
        sb.append(this.appliedCnt);
        sb.append(", latestApplyDate=");
        sb.append(this.latestApplyDate);
        sb.append(", calendarDates=");
        sb.append(this.calendarDates);
        sb.append(", showTomorrowInfo=");
        sb.append(this.showTomorrowInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getAppliedCnt() {
        return this.appliedCnt;
    }

    public final List<FreeVipCalendarDate> getCalendarDates() {
        return this.calendarDates;
    }

    public final String getEndDate() {
        return this.endDate;
    }

    public final String getLatestApplyDate() {
        return this.latestApplyDate;
    }

    public final Boolean getShowTomorrowInfo() {
        return this.showTomorrowInfo;
    }

    public final String getStartDate() {
        return this.startDate;
    }

    public CommerceInfoActivityFreeEntity() {
        this("", "", null, null, null, null);
    }

    public CommerceInfoActivityFreeEntity(String str, String str2, Integer num, String str3, List<FreeVipCalendarDate> list, Boolean bool) {
        this.endDate = str;
        this.startDate = str2;
        this.appliedCnt = num;
        this.latestApplyDate = str3;
        this.calendarDates = list;
        this.showTomorrowInfo = bool;
    }
}
