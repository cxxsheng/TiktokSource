package com.ss.android.ugc.aweme.task.core.model;

import X.C1104020ej7;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class WidgetIncentiveInfo {

    @SerializedName("click_popup")
    public final IncentivePopupConfig clickPopup;

    @SerializedName("desktop_config")
    public final List<C1104020ej7> desktopConfigs;

    @SerializedName("end_time")
    public final Long endTime;

    @SerializedName("follow_popup")
    public final IncentivePopupConfig followPopup;

    @SerializedName("guide_popup")
    public final List<IncentivePopupConfig> guidePopups;

    @SerializedName("guide_resource")
    public final String guideResource;

    @SerializedName("is_increase")
    public final boolean isIncrease;

    @SerializedName("start_time")
    public final Long startTime;

    @SerializedName("task_page_schema")
    public final String taskPageSchema;

    public final WidgetIncentiveInfo copy(List<C1104020ej7> list, Long l, Long l2, String str, boolean z, String str2, List<IncentivePopupConfig> list2, IncentivePopupConfig incentivePopupConfig, IncentivePopupConfig incentivePopupConfig2) {
        return new WidgetIncentiveInfo(list, l, l2, str, z, str2, list2, incentivePopupConfig, incentivePopupConfig2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WidgetIncentiveInfo)) {
            return false;
        }
        WidgetIncentiveInfo widgetIncentiveInfo = (WidgetIncentiveInfo) obj;
        return Intrinsics.areEqual(this.desktopConfigs, widgetIncentiveInfo.desktopConfigs) && Intrinsics.areEqual(this.startTime, widgetIncentiveInfo.startTime) && Intrinsics.areEqual(this.endTime, widgetIncentiveInfo.endTime) && Intrinsics.areEqual(this.guideResource, widgetIncentiveInfo.guideResource) && this.isIncrease == widgetIncentiveInfo.isIncrease && Intrinsics.areEqual(this.taskPageSchema, widgetIncentiveInfo.taskPageSchema) && Intrinsics.areEqual(this.guidePopups, widgetIncentiveInfo.guidePopups) && Intrinsics.areEqual(this.clickPopup, widgetIncentiveInfo.clickPopup) && Intrinsics.areEqual(this.followPopup, widgetIncentiveInfo.followPopup);
    }

    public int hashCode() {
        List<C1104020ej7> list = this.desktopConfigs;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Long l = this.startTime;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.endTime;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.guideResource;
        int iHashCode4 = (((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + (this.isIncrease ? 1231 : 1237)) * 31;
        String str2 = this.taskPageSchema;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<IncentivePopupConfig> list2 = this.guidePopups;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        IncentivePopupConfig incentivePopupConfig = this.clickPopup;
        int iHashCode7 = (iHashCode6 + (incentivePopupConfig == null ? 0 : incentivePopupConfig.hashCode())) * 31;
        IncentivePopupConfig incentivePopupConfig2 = this.followPopup;
        return iHashCode7 + (incentivePopupConfig2 != null ? incentivePopupConfig2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WidgetIncentiveInfo(desktopConfigs=");
        sb.append(this.desktopConfigs);
        sb.append(", startTime=");
        sb.append(this.startTime);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(", guideResource=");
        sb.append(this.guideResource);
        sb.append(", isIncrease=");
        sb.append(this.isIncrease);
        sb.append(", taskPageSchema=");
        sb.append(this.taskPageSchema);
        sb.append(", guidePopups=");
        sb.append(this.guidePopups);
        sb.append(", clickPopup=");
        sb.append(this.clickPopup);
        sb.append(", followPopup=");
        sb.append(this.followPopup);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final IncentivePopupConfig getClickPopup() {
        return this.clickPopup;
    }

    public final List<C1104020ej7> getDesktopConfigs() {
        return this.desktopConfigs;
    }

    public final Long getEndTime() {
        return this.endTime;
    }

    public final IncentivePopupConfig getFollowPopup() {
        return this.followPopup;
    }

    public final List<IncentivePopupConfig> getGuidePopups() {
        return this.guidePopups;
    }

    public final String getGuideResource() {
        return this.guideResource;
    }

    public final Long getStartTime() {
        return this.startTime;
    }

    public final String getTaskPageSchema() {
        return this.taskPageSchema;
    }

    public final boolean isIncrease() {
        return this.isIncrease;
    }

    public WidgetIncentiveInfo() {
        this(null, -1L, -1L, null, false, null, null, null, null);
    }

    public WidgetIncentiveInfo(List<C1104020ej7> list, Long l, Long l2, String str, boolean z, String str2, List<IncentivePopupConfig> list2, IncentivePopupConfig incentivePopupConfig, IncentivePopupConfig incentivePopupConfig2) {
        this.desktopConfigs = list;
        this.startTime = l;
        this.endTime = l2;
        this.guideResource = str;
        this.isIncrease = z;
        this.taskPageSchema = str2;
        this.guidePopups = list2;
        this.clickPopup = incentivePopupConfig;
        this.followPopup = incentivePopupConfig2;
    }
}
