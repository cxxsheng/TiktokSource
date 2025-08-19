package com.ss.android.ugc.aweme.bizmodule.common.commonresource;

import X.C980970bWe;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.activityentrance.C2ActivityEntranceData;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.commondialog.ClickThroughDialogDataStruct;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.PopupDataStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class CommonResourceResponse extends BaseResponse {

    @SerializedName("activity_entrance_list")
    public final List<C2ActivityEntranceData> activityEntranceList;

    @SerializedName("task_config")
    public final AtomicTaskConfig atomicTaskConfig;

    @SerializedName("bottom_banner_list")
    public final List<PopupDataStruct> bannerList;

    @SerializedName("control_info")
    public final ControlInfo controlInfo;

    @SerializedName("pendant_list")
    public final List<ClickThroughDialogDataStruct> pendantThroughPopUpList;

    @SerializedName("popup_list")
    public final List<PopupDataStruct> popupList;

    @SerializedName("top_groupon_tab_guide")
    public final C980970bWe tabGuide;

    public final CommonResourceResponse copy(List<PopupDataStruct> list, List<PopupDataStruct> list2, C980970bWe c980970bWe, List<ClickThroughDialogDataStruct> list3, List<C2ActivityEntranceData> list4, AtomicTaskConfig atomicTaskConfig, ControlInfo controlInfo) {
        return new CommonResourceResponse(list, list2, c980970bWe, list3, list4, atomicTaskConfig, controlInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonResourceResponse)) {
            return false;
        }
        CommonResourceResponse commonResourceResponse = (CommonResourceResponse) obj;
        return Intrinsics.areEqual(this.popupList, commonResourceResponse.popupList) && Intrinsics.areEqual(this.bannerList, commonResourceResponse.bannerList) && Intrinsics.areEqual(this.tabGuide, commonResourceResponse.tabGuide) && Intrinsics.areEqual(this.pendantThroughPopUpList, commonResourceResponse.pendantThroughPopUpList) && Intrinsics.areEqual(this.activityEntranceList, commonResourceResponse.activityEntranceList) && Intrinsics.areEqual(this.atomicTaskConfig, commonResourceResponse.atomicTaskConfig) && Intrinsics.areEqual(this.controlInfo, commonResourceResponse.controlInfo);
    }

    public int hashCode() {
        List<PopupDataStruct> list = this.popupList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<PopupDataStruct> list2 = this.bannerList;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        C980970bWe c980970bWe = this.tabGuide;
        int iHashCode3 = (iHashCode2 + (c980970bWe == null ? 0 : c980970bWe.hashCode())) * 31;
        List<ClickThroughDialogDataStruct> list3 = this.pendantThroughPopUpList;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<C2ActivityEntranceData> list4 = this.activityEntranceList;
        int iHashCode5 = (iHashCode4 + (list4 == null ? 0 : list4.hashCode())) * 31;
        AtomicTaskConfig atomicTaskConfig = this.atomicTaskConfig;
        int iHashCode6 = (iHashCode5 + (atomicTaskConfig == null ? 0 : atomicTaskConfig.hashCode())) * 31;
        ControlInfo controlInfo = this.controlInfo;
        return iHashCode6 + (controlInfo != null ? controlInfo.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonResourceResponse(popupList=");
        sb.append(this.popupList);
        sb.append(", bannerList=");
        sb.append(this.bannerList);
        sb.append(", tabGuide=");
        sb.append(this.tabGuide);
        sb.append(", pendantThroughPopUpList=");
        sb.append(this.pendantThroughPopUpList);
        sb.append(", activityEntranceList=");
        sb.append(this.activityEntranceList);
        sb.append(", atomicTaskConfig=");
        sb.append(this.atomicTaskConfig);
        sb.append(", controlInfo=");
        sb.append(this.controlInfo);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C2ActivityEntranceData> getActivityEntranceList() {
        return this.activityEntranceList;
    }

    public final AtomicTaskConfig getAtomicTaskConfig() {
        return this.atomicTaskConfig;
    }

    public final List<PopupDataStruct> getBannerList() {
        return this.bannerList;
    }

    public final ControlInfo getControlInfo() {
        return this.controlInfo;
    }

    public final List<ClickThroughDialogDataStruct> getPendantThroughPopUpList() {
        return this.pendantThroughPopUpList;
    }

    public final List<PopupDataStruct> getPopupList() {
        return this.popupList;
    }

    public final C980970bWe getTabGuide() {
        return this.tabGuide;
    }

    public CommonResourceResponse() {
        this(null, null, null, null, null, null, null);
    }

    public CommonResourceResponse(List<PopupDataStruct> list, List<PopupDataStruct> list2, C980970bWe c980970bWe, List<ClickThroughDialogDataStruct> list3, List<C2ActivityEntranceData> list4, AtomicTaskConfig atomicTaskConfig, ControlInfo controlInfo) {
        this.popupList = list;
        this.bannerList = list2;
        this.tabGuide = c980970bWe;
        this.pendantThroughPopUpList = list3;
        this.activityEntranceList = list4;
        this.atomicTaskConfig = atomicTaskConfig;
        this.controlInfo = controlInfo;
    }
}
