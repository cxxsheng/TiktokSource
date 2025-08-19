package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public interface ILinkSettingNotifyMessage extends FlexModel<ILinkSettingNotifyMessage> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IPaidOrTimeLimitChangeContent getPaidOrTimeLimitChangeContent();

    List<ILinkmicSetting> getSettings();
}
