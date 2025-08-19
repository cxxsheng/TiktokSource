package com.bytedance.android.livesdkapi.depend.model.live;

import X.C2530509p6;
import X.C2584109xk;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IRoomOthersData extends FlexModel<IRoomOthersData> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IAnchorBottomToolbar getAnchorBottomToolbar();

    C2584109xk getAnchorTogetherLive();

    IAppointmentData getAppointmentInfo();

    C2530509p6 getCloudCollaborateData();

    IDecorationDetail getDecoDetail();

    IGroupLiveData getGroupData();

    ILiveMatrixData getLiveMatrixData();

    Long getMV();

    IMorePanelData getMorePanelInfo();

    void setAnchorTogetherLive(C2584109xk c2584109xk);

    void setCloudCollaborateData(C2530509p6 c2530509p6);

    void setMV(Long l);
}
