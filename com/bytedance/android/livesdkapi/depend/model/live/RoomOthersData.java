package com.bytedance.android.livesdkapi.depend.model.live;

import X.C07WH;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2530509p6;
import X.C2583709xg;
import X.C2584109xk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.model.live.vr.VrInfo;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.data.RoomOthersData")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class RoomOthersData extends FlexModelBase<IRoomOthersData> implements IRoomOthersData, InterfaceC2508409lX, C07WH {
    public static final C2583709xg Companion = new C2583709xg();
    public static final InterfaceC21248117ym<RoomOthersData> META;
    public static final InterfaceC21252217zR meta_anchor_bottom_tool_bar;
    public static final InterfaceC21252217zR meta_anchor_together_live;
    public static final InterfaceC21252217zR meta_appointment_info;
    public static final InterfaceC21252217zR meta_cloud_collaborate_data;
    public static final InterfaceC21252217zR meta_deco_detail;
    public static final InterfaceC21252217zR meta_group_live_data;
    public static final InterfaceC21252217zR meta_live_matrix_info;
    public static final InterfaceC21252217zR meta_metric_tracker_data_list;
    public static final InterfaceC21252217zR meta_more_panel_info;
    public static final InterfaceC21252217zR meta_mosaic_version;
    public static final InterfaceC21252217zR meta_recognition_containers;
    public static final InterfaceC21252217zR meta_vr_info;

    @SerializedName("anchor_together_live")
    public C2584109xk anchorTogetherLive;
    public NullableCachedModelProperty<C2584109xk> anchorTogetherLiveDelegate;

    @SerializedName("appointment_info")
    public AppointmentData appointmentInfo;
    public NullableCachedModelProperty<AppointmentData> appointmentInfoDelegate;

    @SerializedName("cloud_collaborate_data")
    public C2530509p6 cloudCollaborateData;
    public NullableCachedModelProperty<C2530509p6> cloudCollaborateDataDelegate;

    @SerializedName("deco_detail")
    public DecorationDetail decoDetail;
    public NullableCachedModelProperty<DecorationDetail> decoDetailDelegate;

    @SerializedName("group_live_data")
    public GroupLiveData groupLiveData;
    public NullableCachedModelProperty<GroupLiveData> groupLiveDataDelegate;

    @SerializedName("live_matrix_info")
    public LiveMatrixData liveMatrixData;
    public NullableCachedModelProperty<LiveMatrixData> liveMatrixDataDelegate;

    @SerializedName("anchor_bottom_tool_bar")
    public IAnchorBottomToolbar mAnchorBottomToolbar;
    public NullableCachedModelProperty<IAnchorBottomToolbar> mAnchorBottomToolbarDelegate;

    @SerializedName("metric_tracker_data_list")
    public List<MetricTrackerData> metricTrackerData;

    @SerializedName("more_panel_info")
    public MorePanelData morePanelInfo;
    public NullableCachedModelProperty<MorePanelData> morePanelInfoDelegate;

    @SerializedName("mosaic_version")
    public Long mosaicVersion;

    @SerializedName("recognition_containers")
    public StreamRecognitionContainers recognitionContainers;
    public NullableCachedModelProperty<StreamRecognitionContainers> recognitionContainersDelegate;

    @SerializedName("vr_info")
    public VrInfo vrInfo;
    public NullableCachedModelProperty<VrInfo> vrInfoDelegate;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData
    public C2584109xk getAnchorTogetherLive() {
        return this.anchorTogetherLiveDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData
    public AppointmentData getAppointmentInfo() {
        return this.appointmentInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData
    public C2530509p6 getCloudCollaborateData() {
        return this.cloudCollaborateDataDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData
    public DecorationDetail getDecoDetail() {
        return this.decoDetailDelegate.getValue();
    }

    public final GroupLiveData getGroupLiveData() {
        return this.groupLiveDataDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData
    public LiveMatrixData getLiveMatrixData() {
        return this.liveMatrixDataDelegate.getValue();
    }

    public final IAnchorBottomToolbar getMAnchorBottomToolbar() {
        return this.mAnchorBottomToolbarDelegate.getValue();
    }

    public final List<MetricTrackerData> getMetricTrackerData() {
        return (List) getDataNode().get(meta_metric_tracker_data_list, new ArrayList());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData
    public MorePanelData getMorePanelInfo() {
        return this.morePanelInfoDelegate.getValue();
    }

    public final Long getMosaicVersion() {
        return (Long) getDataNode().get(meta_mosaic_version, 0L);
    }

    public final StreamRecognitionContainers getRecognitionContainers() {
        return this.recognitionContainersDelegate.getValue();
    }

    public final VrInfo getVrInfo() {
        return this.vrInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData
    public void setAnchorTogetherLive(C2584109xk c2584109xk) {
        this.anchorTogetherLiveDelegate.setValue(c2584109xk);
    }

    public void setAppointmentInfo(AppointmentData appointmentData) {
        this.appointmentInfoDelegate.setValue(appointmentData);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData
    public void setCloudCollaborateData(C2530509p6 c2530509p6) {
        this.cloudCollaborateDataDelegate.setValue(c2530509p6);
    }

    public void setDecoDetail(DecorationDetail decorationDetail) {
        this.decoDetailDelegate.setValue(decorationDetail);
    }

    public final void setGroupLiveData(GroupLiveData groupLiveData) {
        this.groupLiveDataDelegate.setValue(groupLiveData);
    }

    public void setLiveMatrixData(LiveMatrixData liveMatrixData) {
        this.liveMatrixDataDelegate.setValue(liveMatrixData);
    }

    public final void setMAnchorBottomToolbar(IAnchorBottomToolbar iAnchorBottomToolbar) {
        this.mAnchorBottomToolbarDelegate.setValue(iAnchorBottomToolbar);
    }

    public final void setMetricTrackerData(List<MetricTrackerData> list) {
        getDataNode().set(meta_metric_tracker_data_list, list);
    }

    public void setMorePanelInfo(MorePanelData morePanelData) {
        this.morePanelInfoDelegate.setValue(morePanelData);
    }

    public final void setMosaicVersion(Long l) {
        getDataNode().set(meta_mosaic_version, l);
    }

    public final void setRecognitionContainers(StreamRecognitionContainers streamRecognitionContainers) {
        this.recognitionContainersDelegate.setValue(streamRecognitionContainers);
    }

    public final void setVrInfo(VrInfo vrInfo) {
        this.vrInfoDelegate.setValue(vrInfo);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData
    public IAnchorBottomToolbar getAnchorBottomToolbar() {
        return getMAnchorBottomToolbar();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData
    public IGroupLiveData getGroupData() {
        return getGroupLiveData();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData
    public Long getMV() {
        return getMosaicVersion();
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("more_panel_info", 2, new C21247617yh("webcast.data.MorePanelData"), AFLambdaS301S0000000_5.get$arr$(2688));
        meta_more_panel_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("deco_detail", 1, new C21247617yh("webcast.data.DecotationDetail"), AFLambdaS301S0000000_5.get$arr$(2684));
        meta_deco_detail = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("appointment_info", 3, new C21247617yh("webcast.data.AppointmentData"), AFLambdaS301S0000000_5.get$arr$(2682));
        meta_appointment_info = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("live_matrix_info", 6, new C21247617yh("webcast.data.LiveMatrixInfo"), AFLambdaS301S0000000_5.get$arr$(2686));
        meta_live_matrix_info = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("anchor_together_live", 16, new C21247617yh("webcast.data.AnchorTogetherLive"), AFLambdaS301S0000000_5.get$arr$(2681));
        meta_anchor_together_live = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("cloud_collaborate_data", 21, new C21247617yh("webcast.data.CloudCollaborateData"), AFLambdaS301S0000000_5.get$arr$(2683));
        meta_cloud_collaborate_data = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("group_live_data", 11, new C21247617yh("webcast.data.GroupLiveData"), AFLambdaS301S0000000_5.get$arr$(2685));
        meta_group_live_data = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("metric_tracker_data_list", 19, new C1607280rop(new C21247617yh("webcast.data.MetricTrackerData")), AFLambdaS301S0000000_5.get$arr$(2687));
        meta_metric_tracker_data_list = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("recognition_containers", 14, new C21247617yh("webcast.data.StreamRecognitionContainers"), AFLambdaS301S0000000_5.get$arr$(2689));
        meta_recognition_containers = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("anchor_bottom_tool_bar", 15, new C21247617yh("webcast.data.AnchorBottomToolBar"), AFLambdaS301S0000000_5.get$arr$(2680));
        meta_anchor_bottom_tool_bar = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("mosaic_version", 17, C0A2Z.LIZJ, null);
        meta_mosaic_version = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("vr_info", 20, new C21247617yh("webcast.data.VrInfo"), AFLambdaS301S0000000_5.get$arr$(2690));
        meta_vr_info = c21247917yk12;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk2, c21247917yk, c21247917yk12, c21247917yk3, c21247917yk4, c21247917yk9, c21247917yk5, c21247917yk6, c21247917yk8, c21247917yk7, c21247917yk11, c21247917yk10};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(RoomOthersData.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.RoomOthersData");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 12);
        META = new C21247817yj(RoomOthersData.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public RoomOthersData() {
        super(IRoomOthersData.class);
        this.morePanelInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_more_panel_info, null);
        this.decoDetailDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_deco_detail, null);
        this.appointmentInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_appointment_info, null);
        this.liveMatrixDataDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_live_matrix_info, null);
        this.anchorTogetherLiveDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_anchor_together_live, null);
        this.cloudCollaborateDataDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_cloud_collaborate_data, null);
        this.groupLiveDataDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_group_live_data, null);
        this.recognitionContainersDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_recognition_containers, null);
        this.mAnchorBottomToolbarDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_anchor_bottom_tool_bar, null);
        this.vrInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_vr_info, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData
    public void setMV(Long l) {
        setMosaicVersion(l);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoomOthersData(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.morePanelInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_more_panel_info, null);
        this.decoDetailDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_deco_detail, null);
        this.appointmentInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_appointment_info, null);
        this.liveMatrixDataDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_live_matrix_info, null);
        this.anchorTogetherLiveDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_anchor_together_live, null);
        this.cloudCollaborateDataDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_cloud_collaborate_data, null);
        this.groupLiveDataDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_group_live_data, null);
        this.recognitionContainersDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_recognition_containers, null);
        this.mAnchorBottomToolbarDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_anchor_bottom_tool_bar, null);
        this.vrInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_vr_info, null);
        getDataNode().initWith(reader, META);
    }
}
