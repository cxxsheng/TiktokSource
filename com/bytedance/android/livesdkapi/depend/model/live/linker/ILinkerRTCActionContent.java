package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkerRTCActionContent extends FlexModel<ILinkerRTCActionContent> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getActionType();

    ILinkerRTCActionJoinRTCContent getJoinRtcContent();

    void setActionType(int i);

    void setJoinRtcContent(ILinkerRTCActionJoinRTCContent iLinkerRTCActionJoinRTCContent);
}
