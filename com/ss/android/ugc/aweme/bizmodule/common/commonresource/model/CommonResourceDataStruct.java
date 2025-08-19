package com.ss.android.ugc.aweme.bizmodule.common.commonresource.model;

import X.C973600bKl;
import X.C980970bWe;
import X.InterfaceC972330bIi;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.ControlInfo;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.activityentrance.C2ActivityEntranceData;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.commondialog.ClickThroughDialogDataStruct;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.PopupDataStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class CommonResourceDataStruct implements InterfaceC972330bIi {
    public final List<C2ActivityEntranceData> activityEntranceData;
    public final AtomicTaskConfig atomicTaskConfig;
    public final List<PopupDataStruct> bannerList;
    public final ControlInfo controlInfo;
    public final boolean isSuc;
    public final List<PopupDataStruct> popupList;
    public C973600bKl refreshEvent;
    public final Boolean skipUpdatePopView;
    public final List<ClickThroughDialogDataStruct> throughPopUpListData;
    public final C980970bWe topGuideData;

    public final CommonResourceDataStruct copy(boolean z, List<PopupDataStruct> list, List<PopupDataStruct> list2, C980970bWe c980970bWe, List<ClickThroughDialogDataStruct> list3, List<C2ActivityEntranceData> list4, ControlInfo controlInfo, AtomicTaskConfig atomicTaskConfig, Boolean bool) {
        return new CommonResourceDataStruct(z, list, list2, c980970bWe, list3, list4, controlInfo, atomicTaskConfig, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommonResourceDataStruct)) {
            return false;
        }
        CommonResourceDataStruct commonResourceDataStruct = (CommonResourceDataStruct) obj;
        return this.isSuc == commonResourceDataStruct.isSuc && Intrinsics.areEqual(this.popupList, commonResourceDataStruct.popupList) && Intrinsics.areEqual(this.bannerList, commonResourceDataStruct.bannerList) && Intrinsics.areEqual(this.topGuideData, commonResourceDataStruct.topGuideData) && Intrinsics.areEqual(this.throughPopUpListData, commonResourceDataStruct.throughPopUpListData) && Intrinsics.areEqual(this.activityEntranceData, commonResourceDataStruct.activityEntranceData) && Intrinsics.areEqual(this.controlInfo, commonResourceDataStruct.controlInfo) && Intrinsics.areEqual(this.atomicTaskConfig, commonResourceDataStruct.atomicTaskConfig) && Intrinsics.areEqual(this.skipUpdatePopView, commonResourceDataStruct.skipUpdatePopView);
    }

    public int hashCode() {
        int i = (this.isSuc ? 1231 : 1237) * 31;
        List<PopupDataStruct> list = this.popupList;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<PopupDataStruct> list2 = this.bannerList;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        C980970bWe c980970bWe = this.topGuideData;
        int iHashCode3 = (iHashCode2 + (c980970bWe == null ? 0 : c980970bWe.hashCode())) * 31;
        List<ClickThroughDialogDataStruct> list3 = this.throughPopUpListData;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<C2ActivityEntranceData> list4 = this.activityEntranceData;
        int iHashCode5 = (iHashCode4 + (list4 == null ? 0 : list4.hashCode())) * 31;
        ControlInfo controlInfo = this.controlInfo;
        int iHashCode6 = (iHashCode5 + (controlInfo == null ? 0 : controlInfo.hashCode())) * 31;
        AtomicTaskConfig atomicTaskConfig = this.atomicTaskConfig;
        int iHashCode7 = (iHashCode6 + (atomicTaskConfig == null ? 0 : atomicTaskConfig.hashCode())) * 31;
        Boolean bool = this.skipUpdatePopView;
        return iHashCode7 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonResourceDataStruct(isSuc=");
        sb.append(this.isSuc);
        sb.append(", popupList=");
        sb.append(this.popupList);
        sb.append(", bannerList=");
        sb.append(this.bannerList);
        sb.append(", topGuideData=");
        sb.append(this.topGuideData);
        sb.append(", throughPopUpListData=");
        sb.append(this.throughPopUpListData);
        sb.append(", activityEntranceData=");
        sb.append(this.activityEntranceData);
        sb.append(", controlInfo=");
        sb.append(this.controlInfo);
        sb.append(", atomicTaskConfig=");
        sb.append(this.atomicTaskConfig);
        sb.append(", skipUpdatePopView=");
        sb.append(this.skipUpdatePopView);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C2ActivityEntranceData> getActivityEntranceData() {
        return this.activityEntranceData;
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

    public final List<PopupDataStruct> getPopupList() {
        return this.popupList;
    }

    public C973600bKl getRefreshEvent() {
        return this.refreshEvent;
    }

    public final Boolean getSkipUpdatePopView() {
        return this.skipUpdatePopView;
    }

    public final List<ClickThroughDialogDataStruct> getThroughPopUpListData() {
        return this.throughPopUpListData;
    }

    public final C980970bWe getTopGuideData() {
        return this.topGuideData;
    }

    @Override // X.InterfaceC972330bIi
    public boolean isSuc() {
        return this.isSuc;
    }

    @Override // X.InterfaceC972330bIi
    public void setRefreshEvent(C973600bKl c973600bKl) {
        this.refreshEvent = c973600bKl;
    }

    public CommonResourceDataStruct(boolean z, List<PopupDataStruct> list, List<PopupDataStruct> list2, C980970bWe c980970bWe, List<ClickThroughDialogDataStruct> list3, List<C2ActivityEntranceData> list4, ControlInfo controlInfo, AtomicTaskConfig atomicTaskConfig, Boolean bool) {
        this.isSuc = z;
        this.popupList = list;
        this.bannerList = list2;
        this.topGuideData = c980970bWe;
        this.throughPopUpListData = list3;
        this.activityEntranceData = list4;
        this.controlInfo = controlInfo;
        this.atomicTaskConfig = atomicTaskConfig;
        this.skipUpdatePopView = bool;
    }
}
