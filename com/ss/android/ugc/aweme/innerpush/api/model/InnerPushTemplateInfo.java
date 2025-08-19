package com.ss.android.ugc.aweme.innerpush.api.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class InnerPushTemplateInfo implements Serializable {

    @SerializedName("exempt_info")
    public InnerPushExemptInfo exemptInfo;

    @SerializedName("exit_info")
    public List<InnerPushExitInfo> exitInfo;

    @SerializedName("group_tag")
    public String groupTag;

    @SerializedName("priority")
    public Integer priority;

    @SerializedName("type_tag")
    public String typeTag;

    @SerializedName("ui_info")
    public InnerPushUIInfo widgetInfo;

    public final InnerPushTemplateInfo copy(String str, String str2, Integer num, InnerPushExemptInfo innerPushExemptInfo, InnerPushUIInfo innerPushUIInfo, List<InnerPushExitInfo> list) {
        return new InnerPushTemplateInfo(str, str2, num, innerPushExemptInfo, innerPushUIInfo, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InnerPushTemplateInfo)) {
            return false;
        }
        InnerPushTemplateInfo innerPushTemplateInfo = (InnerPushTemplateInfo) obj;
        return Intrinsics.areEqual(this.groupTag, innerPushTemplateInfo.groupTag) && Intrinsics.areEqual(this.typeTag, innerPushTemplateInfo.typeTag) && Intrinsics.areEqual(this.priority, innerPushTemplateInfo.priority) && Intrinsics.areEqual(this.exemptInfo, innerPushTemplateInfo.exemptInfo) && Intrinsics.areEqual(this.widgetInfo, innerPushTemplateInfo.widgetInfo) && Intrinsics.areEqual(this.exitInfo, innerPushTemplateInfo.exitInfo);
    }

    public int hashCode() {
        String str = this.groupTag;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.typeTag;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.priority;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        InnerPushExemptInfo innerPushExemptInfo = this.exemptInfo;
        int iHashCode4 = (iHashCode3 + (innerPushExemptInfo == null ? 0 : innerPushExemptInfo.hashCode())) * 31;
        InnerPushUIInfo innerPushUIInfo = this.widgetInfo;
        int iHashCode5 = (iHashCode4 + (innerPushUIInfo == null ? 0 : innerPushUIInfo.hashCode())) * 31;
        List<InnerPushExitInfo> list = this.exitInfo;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public final InnerPushExemptInfo getExemptInfo() {
        return this.exemptInfo;
    }

    public final List<InnerPushExitInfo> getExitInfo() {
        return this.exitInfo;
    }

    public final String getGroupTag() {
        return this.groupTag;
    }

    public final Integer getPriority() {
        return this.priority;
    }

    public final String getTypeTag() {
        return this.typeTag;
    }

    public final InnerPushUIInfo getWidgetInfo() {
        return this.widgetInfo;
    }

    public InnerPushTemplateInfo() {
        this("", "", null, null, null, null);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ttag: group: ");
        sb.append(this.groupTag);
        sb.append(", type: ");
        sb.append(this.typeTag);
        sb.append(", priority: ");
        sb.append(this.priority);
        return StringBuilderCache.release(sb);
    }

    public final void setExemptInfo(InnerPushExemptInfo innerPushExemptInfo) {
        this.exemptInfo = innerPushExemptInfo;
    }

    public final void setExitInfo(List<InnerPushExitInfo> list) {
        this.exitInfo = list;
    }

    public final void setGroupTag(String str) {
        this.groupTag = str;
    }

    public final void setPriority(Integer num) {
        this.priority = num;
    }

    public final void setTypeTag(String str) {
        this.typeTag = str;
    }

    public final void setWidgetInfo(InnerPushUIInfo innerPushUIInfo) {
        this.widgetInfo = innerPushUIInfo;
    }

    public InnerPushTemplateInfo(String str, String str2, Integer num, InnerPushExemptInfo innerPushExemptInfo, InnerPushUIInfo innerPushUIInfo, List<InnerPushExitInfo> list) {
        this.groupTag = str;
        this.typeTag = str2;
        this.priority = num;
        this.exemptInfo = innerPushExemptInfo;
        this.widgetInfo = innerPushUIInfo;
        this.exitInfo = list;
    }
}
