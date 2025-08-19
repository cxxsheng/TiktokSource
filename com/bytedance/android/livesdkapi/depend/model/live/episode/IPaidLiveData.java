package com.bytedance.android.livesdkapi.depend.model.live.episode;

import X.C0ABC;
import X.C0ABD;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IPaidLiveData extends FlexModel<IPaidLiveData> {
    public static final C0ABC Companion = new Object() { // from class: X.0ABC
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    Long getAsyncAuthAB();

    C0ABD getAsyncAuthData();

    String getDataId();

    int getDataType();

    /* renamed from: getDelivery */
    Integer mo326getDelivery();

    /* renamed from: getDuration */
    Long mo327getDuration();

    Long getKeepAliveTime();

    /* renamed from: getMaxViewDuration */
    Long mo328getMaxViewDuration();

    int getPaidType();

    Boolean getShowDeliveryTip();

    int getSubscribeRoomViewRight();

    String getSubscribeRoomWatchStatus();

    ITicketData getTicketSession();

    int getViewRight();

    Long needRefreshStream();

    void setKeepAliveTime(long j);
}
