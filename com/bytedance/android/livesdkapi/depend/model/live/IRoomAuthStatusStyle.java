package com.bytedance.android.livesdkapi.depend.model.live;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes27.dex */
public interface IRoomAuthStatusStyle extends FlexModel<IRoomAuthStatusStyle> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    int getAnchorSwitch();

    int getAnchorSwitchForPaidLive();

    String getContent();

    String getContentForPaidLive();

    String getSwitchStatusAnchorTipMsg();

    String getSwitchStatusTipMsg();

    int getUnableStyle();

    void setAnchorSwitch(int i);

    void setAnchorSwitchForPaidLive(int i);

    void setContent(String str);

    void setContentForPaidLive(String str);

    void setSwitchStatusAnchorTipMsg(String str);

    void setSwitchStatusTipMsg(String str);

    void setUnableStyle(int i);
}
