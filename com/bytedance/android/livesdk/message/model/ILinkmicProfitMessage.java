package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkmicProfitMessage extends FlexModel<ILinkmicProfitMessage>, IBaseLiveMessage {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean currUserIsAnchor();

    ILinkmicProfitAudioSubtitleCheckInContent getAudioSubtitleCheckInContent();

    ILinkmicProfitAudioSubtitleCloseContent getAudioSubtitleCloseContent();

    ILinkmicProfitAudioSubtitleStartContent getAudioSubtitleStartContent();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ ICommonMessageData getBaseMessage();

    ILinkmicGameBarrageRtcRoomCreateContent getGameBarrageRtcRoomCreateContent();

    ILinkmicGameBarrageStartContent getGameBarrageStartContent();

    ILinkmicGameBarrageStopContent getGameBarrageStopContent();

    ILinkScreenCastCloseContent getInteractScreenCastInfoCloseContent();

    ILinkScreenCastOpenContent getInteractScreenCastInfoOpenContent();

    ILinkRoomBattleInviteContent getLinkRoomFightInviteContent();

    ILinkmicRoomBattleRandomMatchSuccessContent getLinkRoomFightMatchSuccessContent();

    ILinkRoomBattleReplyContentBridge getLinkRoomFightReplyContent();

    ILinkmicGiftRecipientContent getLinkmicGiftRecipientContent();

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    long getMessageId();

    int getMsgType();

    ILinkmicProfitNormalPaidLinkmicAddPriceContent getNormalPaidLinkmicAddPriceContent();

    ILinkmicProfitNormalPaidLinkmicCloseContent getNormalPaidLinkmicCloseContent();

    ILinkmicProfitNormalPaidLinkmicConfigUpdateContent getNormalPaidLinkmicConfigUpdateContent();

    ILinkmicProfitNormalPaidLinkmicOpenContent getNormalPaidLinkmicOpenContent();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ byte[] getRawPayload();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ long getReceiveTime();

    /* synthetic */ void setBaseMessage(ICommonMessageData iCommonMessageData);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean supportDisplayText();

    /* loaded from: classes52.dex */
    public enum LinkmicProfitMessageType {
        TypeProfit_Unknown(0),
        TypeProfit_NormalPaidLinkmicOpen(7),
        TypeProfit_NormalPaidLinkmicClose(8),
        TypeProfit_NormalPaidLinkmicConfigUpdate(9),
        TypeProfit_RoomBattleInvite(12),
        TypeProfit_RoomBattleReply(13),
        TypeProfit_NormalPaidLinkmicAddPrice(14),
        TypeProfit_InteractiveScreenCastOpen(15),
        TypeProfit_InteractiveScreenCastClose(16),
        TypeProfit_RoomBattleRandomMatchSuccess(17),
        TypeProfit_GiftRecipient(18),
        TypeProfit_AudioSubtitleCheckIn(19),
        TypeProfit_AudioSubtitleStart(20),
        TypeProfit_AudioSubtitleClose(21),
        TypeProfit_GameBarrageStart(22),
        TypeProfit_GameBarrageStop(23);

        public final int value;

        public final int getValue() {
            return this.value;
        }

        LinkmicProfitMessageType(int i) {
            this.value = i;
        }
    }
}
