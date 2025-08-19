package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.ILinkMicAdventureCallCancelContent;
import com.bytedance.android.live.base.model.message.ILinkMicAdventureCallInviteContent;
import com.bytedance.android.live.base.model.message.ILinkMicAdventureCallReplyContent;
import com.bytedance.android.live.base.model.message.ILinkMicAdventureCardContent;
import com.bytedance.android.live.base.model.message.ILinkMicAdventureFinishContent;
import com.bytedance.android.live.base.model.message.ILinkMicAdventureInviteContent;
import com.bytedance.android.live.base.model.message.ILinkMicAdventurePairFinishContent;
import com.bytedance.android.live.base.model.message.ILinkMicAdventurePairInfoChangeContent;
import com.bytedance.android.live.base.model.message.ILinkMicAdventurePlayModeInfoChangeContent;
import com.bytedance.android.live.base.model.message.ILinkMicAdventureReplyContent;
import com.bytedance.android.live.base.model.message.ILinkMicAdventureStartContent;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public interface ILinkMicAdventureMessage extends FlexModel<ILinkMicAdventureMessage>, IBaseLiveMessage {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean currUserIsAnchor();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ ICommonMessageData getBaseMessage();

    ILinkMicAdventureCallCancelContent getCallCancelContent();

    ILinkMicAdventureCallInviteContent getCallInviteContent();

    ILinkMicAdventureCallReplyContent getCallReplyContent();

    ILinkMicAdventureCardContent getCardContent();

    ILinkMicAdventureFinishContent getFinishContent();

    ILinkMicAdventureInviteContent getInviteContent();

    int getMsgType();

    ILinkMicAdventurePairFinishContent getPairFinishContent();

    ILinkMicAdventurePairInfoChangeContent getPairInfoChange();

    ILinkMicAdventurePlayModeInfoChangeContent getPlayModeInfoChange();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ byte[] getRawPayload();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ long getReceiveTime();

    ILinkMicAdventureReplyContent getReplyContent();

    ILinkMicAdventureStartContent getStartContent();

    /* synthetic */ void setBaseMessage(ICommonMessageData iCommonMessageData);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean supportDisplayText();
}
