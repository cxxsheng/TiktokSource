package com.ss.android.ugc.aweme.poi.coi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CoiDisplayInfo implements Serializable {

    @SerializedName("coi_display_strategy")
    public final Integer coiDisplayAB;

    @SerializedName("info_group")
    public final List<CoiCellTypeInfo> infoGroup;

    @SerializedName("location_anchor_texts")
    public final List<String> locationAnchorInfo;

    @SerializedName("mob_info")
    public final CoiDisplayMobiInfo mobInfo;

    @SerializedName("rating_group")
    public final List<CoiCellTypeInfo> ratingGroup;

    @SerializedName("single_coi_middle_line_group")
    public final List<CoiCellTypeInfo> recGroup;

    @SerializedName("single_location_text")
    public final List<String> singleLocationInfo;

    @SerializedName("subtitle_group")
    public final List<CoiCellTypeInfo> subtitleGroup;

    @SerializedName("title_group")
    public final List<CoiCellTypeInfo> titleGroup;

    public final CoiDisplayInfo copy(Integer num, List<String> list, List<String> list2, List<CoiCellTypeInfo> list3, List<CoiCellTypeInfo> list4, List<CoiCellTypeInfo> list5, List<CoiCellTypeInfo> list6, List<CoiCellTypeInfo> list7, CoiDisplayMobiInfo coiDisplayMobiInfo) {
        return new CoiDisplayInfo(num, list, list2, list3, list4, list5, list6, list7, coiDisplayMobiInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoiDisplayInfo)) {
            return false;
        }
        CoiDisplayInfo coiDisplayInfo = (CoiDisplayInfo) obj;
        return Intrinsics.areEqual(this.coiDisplayAB, coiDisplayInfo.coiDisplayAB) && Intrinsics.areEqual(this.locationAnchorInfo, coiDisplayInfo.locationAnchorInfo) && Intrinsics.areEqual(this.singleLocationInfo, coiDisplayInfo.singleLocationInfo) && Intrinsics.areEqual(this.titleGroup, coiDisplayInfo.titleGroup) && Intrinsics.areEqual(this.subtitleGroup, coiDisplayInfo.subtitleGroup) && Intrinsics.areEqual(this.infoGroup, coiDisplayInfo.infoGroup) && Intrinsics.areEqual(this.recGroup, coiDisplayInfo.recGroup) && Intrinsics.areEqual(this.ratingGroup, coiDisplayInfo.ratingGroup) && Intrinsics.areEqual(this.mobInfo, coiDisplayInfo.mobInfo);
    }

    public int hashCode() {
        Integer num = this.coiDisplayAB;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        List<String> list = this.locationAnchorInfo;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.singleLocationInfo;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<CoiCellTypeInfo> list3 = this.titleGroup;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<CoiCellTypeInfo> list4 = this.subtitleGroup;
        int iHashCode5 = (iHashCode4 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<CoiCellTypeInfo> list5 = this.infoGroup;
        int iHashCode6 = (iHashCode5 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<CoiCellTypeInfo> list6 = this.recGroup;
        int iHashCode7 = (iHashCode6 + (list6 == null ? 0 : list6.hashCode())) * 31;
        List<CoiCellTypeInfo> list7 = this.ratingGroup;
        int iHashCode8 = (iHashCode7 + (list7 == null ? 0 : list7.hashCode())) * 31;
        CoiDisplayMobiInfo coiDisplayMobiInfo = this.mobInfo;
        return iHashCode8 + (coiDisplayMobiInfo != null ? coiDisplayMobiInfo.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoiDisplayInfo(coiDisplayAB=");
        sb.append(this.coiDisplayAB);
        sb.append(", locationAnchorInfo=");
        sb.append(this.locationAnchorInfo);
        sb.append(", singleLocationInfo=");
        sb.append(this.singleLocationInfo);
        sb.append(", titleGroup=");
        sb.append(this.titleGroup);
        sb.append(", subtitleGroup=");
        sb.append(this.subtitleGroup);
        sb.append(", infoGroup=");
        sb.append(this.infoGroup);
        sb.append(", recGroup=");
        sb.append(this.recGroup);
        sb.append(", ratingGroup=");
        sb.append(this.ratingGroup);
        sb.append(", mobInfo=");
        sb.append(this.mobInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getCoiDisplayAB() {
        return this.coiDisplayAB;
    }

    public final List<CoiCellTypeInfo> getInfoGroup() {
        return this.infoGroup;
    }

    public final List<String> getLocationAnchorInfo() {
        return this.locationAnchorInfo;
    }

    public final CoiDisplayMobiInfo getMobInfo() {
        return this.mobInfo;
    }

    public final List<CoiCellTypeInfo> getRatingGroup() {
        return this.ratingGroup;
    }

    public final List<CoiCellTypeInfo> getRecGroup() {
        return this.recGroup;
    }

    public final List<String> getSingleLocationInfo() {
        return this.singleLocationInfo;
    }

    public final List<CoiCellTypeInfo> getSubtitleGroup() {
        return this.subtitleGroup;
    }

    public final List<CoiCellTypeInfo> getTitleGroup() {
        return this.titleGroup;
    }

    public CoiDisplayInfo() {
        this(0, null, null, null, null, null, null, null, null);
    }

    public CoiDisplayInfo(Integer num, List<String> list, List<String> list2, List<CoiCellTypeInfo> list3, List<CoiCellTypeInfo> list4, List<CoiCellTypeInfo> list5, List<CoiCellTypeInfo> list6, List<CoiCellTypeInfo> list7, CoiDisplayMobiInfo coiDisplayMobiInfo) {
        this.coiDisplayAB = num;
        this.locationAnchorInfo = list;
        this.singleLocationInfo = list2;
        this.titleGroup = list3;
        this.subtitleGroup = list4;
        this.infoGroup = list5;
        this.recGroup = list6;
        this.ratingGroup = list7;
        this.mobInfo = coiDisplayMobiInfo;
    }
}
