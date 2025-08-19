package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract;
import com.bytedance.android.livesdk.chatroom.model.interact.IScore;
import com.bytedance.android.livesdk.chatroom.model.interact.IThemedCompetitionInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkmicThemedCompetitionScoreChangeContent extends FlexModel<ILinkmicThemedCompetitionScoreChangeContent> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IScore getChangeUserScore();

    IThemedCompetitionInfo getInfo();

    ILinkMicQuickInteract getQuickInteract();

    String getScoreChangeUserIdStr();
}
