package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.model.live.link.IRoomBattleProcessInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkRoomFightReplyContent extends FlexModel<ILinkRoomFightReplyContent> {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    Integer getCrossRoomKind();

    int getCrossType();

    long getFollowStatus();

    List<LinkRoomFightReplyGuestInfo> getGuestInfos();

    long getInviteSource();

    String getInviteeAnchorId();

    Long getInviteeLiveRoomMode();

    long getInviteeRoomId();

    IRoomBattleProcessInfo getProcessStatus();

    int getReplyOperate();

    String getReplyToast();

    int getReplyType();

    String getReplyUserId();
}
