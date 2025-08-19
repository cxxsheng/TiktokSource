package com.bytedance.android.livesdkapi.depend.model;

import X.C21188117p6;
import X.InterfaceC21248217yn;
import X.InterfaceC405430FoI;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface IPreRenderDataInfo extends FlexModel<IPreRenderDataInfo>, InterfaceC405430FoI {
    public static final C21188117p6 Companion = C21188117p6.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // X.InterfaceC405430FoI
    /* synthetic */ String getPayBizParams();

    @Override // X.InterfaceC405430FoI
    /* synthetic */ String getRenderData();

    /* synthetic */ void setPayBizParams(String str);

    /* synthetic */ void setRenderData(String str);
}
