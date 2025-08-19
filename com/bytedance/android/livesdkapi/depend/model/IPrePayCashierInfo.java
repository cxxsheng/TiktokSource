package com.bytedance.android.livesdkapi.depend.model;

import X.C21187617p1;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IPrePayCashierInfo extends FlexModel<IPrePayCashierInfo> {
    public static final C21187617p1 Companion = C21187617p1.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getBatchQueryInfo();

    int getCustomOneStepPay();

    long getOneStepPay();

    Map<Long, IDiamondRenderDataInfo> getRenderDataMap();

    void setBatchQueryInfo(long j);

    void setCustomOneStepPay(int i);

    void setOneStepPay(long j);

    void setRenderDataMap(Map<Long, ? extends IDiamondRenderDataInfo> map);
}
