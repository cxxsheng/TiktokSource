package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C0ACZ;
import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkerRTCActionJoinRTCContent extends FlexModel<ILinkerRTCActionJoinRTCContent> {
    public static final C0ACZ Companion = C0ACZ.LIZ;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    boolean getCanJoinRtcAdvance();

    String getLinkMicIdString();

    String getLiveCoreExtInfo();

    String getRtcExtInfo();

    void setCanJoinRtcAdvance(boolean z);

    void setLinkMicIdString(String str);

    void setLiveCoreExtInfo(String str);

    void setRtcExtInfo(String str);
}
