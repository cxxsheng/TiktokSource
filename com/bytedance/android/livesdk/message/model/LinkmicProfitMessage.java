package com.bytedance.android.livesdk.message.model;

import X.C09P4;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.LinkmicProfitMessage")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicProfitMessage extends BaseLiveMessage implements ILinkmicProfitMessage, FlexModel.Delegated<ILinkmicProfitMessage> {
    public static final C09P4 Companion = new C09P4();
    public static final InterfaceC21248117ym<LinkmicProfitMessage> META;
    public static final InterfaceC21252217zR meta_audio_subtitle_check_in_content;
    public static final InterfaceC21252217zR meta_audio_subtitle_close_content;
    public static final InterfaceC21252217zR meta_audio_subtitle_start_content;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_game_barrage_rtc_room_create_conetent;
    public static final InterfaceC21252217zR meta_game_barrage_start_conetent;
    public static final InterfaceC21252217zR meta_game_barrage_stop_conetent;
    public static final InterfaceC21252217zR meta_gift_recipient_content;
    public static final InterfaceC21252217zR meta_interactive_screen_cast_close_content;
    public static final InterfaceC21252217zR meta_interactive_screen_cast_open_content;
    public static final InterfaceC21252217zR meta_msg_type;
    public static final InterfaceC21252217zR meta_normal_paid_linkmic_add_price_content;
    public static final InterfaceC21252217zR meta_normal_paid_linkmic_close_content;
    public static final InterfaceC21252217zR meta_normal_paid_linkmic_config_update_content;
    public static final InterfaceC21252217zR meta_normal_paid_linkmic_open_content;
    public static final InterfaceC21252217zR meta_room_battle_invite_content;
    public static final InterfaceC21252217zR meta_room_battle_match_success_content;
    public static final InterfaceC21252217zR meta_room_battle_reply_content;

    @SerializedName("audio_subtitle_check_in_content")
    public ILinkmicProfitAudioSubtitleCheckInContent _audioSubtitleCheckInContent;

    @SerializedName("audio_subtitle_close_content")
    public ILinkmicProfitAudioSubtitleCloseContent _audioSubtitleCloseContent;

    @SerializedName("audio_subtitle_start_content")
    public ILinkmicProfitAudioSubtitleStartContent _audioSubtitleStartContent;

    @SerializedName("game_barrage_rtc_room_create_conetent")
    public ILinkmicGameBarrageRtcRoomCreateContent _gameBarrageRtcRoomCreateContent;

    @SerializedName("game_barrage_start_conetent")
    public ILinkmicGameBarrageStartContent _gameBarrageStartContent;

    @SerializedName("game_barrage_stop_conetent")
    public ILinkmicGameBarrageStopContent _gameBarrageStopContent;

    @SerializedName("interactive_screen_cast_close_content")
    public ILinkScreenCastCloseContent _interactScreenCastInfoCloseContent;

    @SerializedName("interactive_screen_cast_open_content")
    public ILinkScreenCastOpenContent _interactScreenCastInfoOpenContent;

    @SerializedName("room_battle_invite_content")
    public ILinkRoomBattleInviteContent _linkRoomFightInviteContent;

    @SerializedName("room_battle_match_success_content")
    public ILinkmicRoomBattleRandomMatchSuccessContent _linkRoomFightMatchSuccessContent;

    @SerializedName("room_battle_reply_content")
    public ILinkRoomBattleReplyContentBridge _linkRoomFightReplyContent;

    @SerializedName("gift_recipient_content")
    public ILinkmicGiftRecipientContent _linkmicGiftRecipientContent;

    @SerializedName("msg_type")
    public int _msgType;

    @SerializedName("normal_paid_linkmic_add_price_content")
    public ILinkmicProfitNormalPaidLinkmicAddPriceContent _normalPaidLinkmicAddPriceContent;

    @SerializedName("normal_paid_linkmic_close_content")
    public ILinkmicProfitNormalPaidLinkmicCloseContent _normalPaidLinkmicCloseContent;

    @SerializedName("normal_paid_linkmic_config_update_content")
    public ILinkmicProfitNormalPaidLinkmicConfigUpdateContent _normalPaidLinkmicConfigUpdateContent;

    @SerializedName("normal_paid_linkmic_open_content")
    public ILinkmicProfitNormalPaidLinkmicOpenContent _normalPaidLinkmicOpenContent;
    public final transient FlexModelDelegate<ILinkmicProfitMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage
    public ILinkmicProfitAudioSubtitleCheckInContent getAudioSubtitleCheckInContent() {
        return this._audioSubtitleCheckInContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage
    public ILinkmicProfitAudioSubtitleCloseContent getAudioSubtitleCloseContent() {
        return this._audioSubtitleCloseContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage
    public ILinkmicProfitAudioSubtitleStartContent getAudioSubtitleStartContent() {
        return this._audioSubtitleStartContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage
    public ILinkmicGameBarrageRtcRoomCreateContent getGameBarrageRtcRoomCreateContent() {
        return this._gameBarrageRtcRoomCreateContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage
    public ILinkmicGameBarrageStartContent getGameBarrageStartContent() {
        return this._gameBarrageStartContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage
    public ILinkmicGameBarrageStopContent getGameBarrageStopContent() {
        return this._gameBarrageStopContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage
    public ILinkScreenCastCloseContent getInteractScreenCastInfoCloseContent() {
        return this._interactScreenCastInfoCloseContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage
    public ILinkScreenCastOpenContent getInteractScreenCastInfoOpenContent() {
        return this._interactScreenCastInfoOpenContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage
    public ILinkRoomBattleInviteContent getLinkRoomFightInviteContent() {
        return this._linkRoomFightInviteContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage
    public ILinkmicRoomBattleRandomMatchSuccessContent getLinkRoomFightMatchSuccessContent() {
        return this._linkRoomFightMatchSuccessContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage
    public ILinkRoomBattleReplyContentBridge getLinkRoomFightReplyContent() {
        return this._linkRoomFightReplyContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage
    public ILinkmicGiftRecipientContent getLinkmicGiftRecipientContent() {
        return this._linkmicGiftRecipientContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage
    public int getMsgType() {
        return this._msgType;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage
    public ILinkmicProfitNormalPaidLinkmicAddPriceContent getNormalPaidLinkmicAddPriceContent() {
        return this._normalPaidLinkmicAddPriceContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage
    public ILinkmicProfitNormalPaidLinkmicCloseContent getNormalPaidLinkmicCloseContent() {
        return this._normalPaidLinkmicCloseContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage
    public ILinkmicProfitNormalPaidLinkmicConfigUpdateContent getNormalPaidLinkmicConfigUpdateContent() {
        return this._normalPaidLinkmicConfigUpdateContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage
    public ILinkmicProfitNormalPaidLinkmicOpenContent getNormalPaidLinkmicOpenContent() {
        return this._normalPaidLinkmicOpenContent;
    }

    public final ILinkmicProfitAudioSubtitleCheckInContent get_audioSubtitleCheckInContent() {
        return this._audioSubtitleCheckInContent;
    }

    public final ILinkmicProfitAudioSubtitleCloseContent get_audioSubtitleCloseContent() {
        return this._audioSubtitleCloseContent;
    }

    public final ILinkmicProfitAudioSubtitleStartContent get_audioSubtitleStartContent() {
        return this._audioSubtitleStartContent;
    }

    public final ILinkmicGameBarrageRtcRoomCreateContent get_gameBarrageRtcRoomCreateContent() {
        return this._gameBarrageRtcRoomCreateContent;
    }

    public final ILinkmicGameBarrageStartContent get_gameBarrageStartContent() {
        return this._gameBarrageStartContent;
    }

    public final ILinkmicGameBarrageStopContent get_gameBarrageStopContent() {
        return this._gameBarrageStopContent;
    }

    public final ILinkScreenCastCloseContent get_interactScreenCastInfoCloseContent() {
        return this._interactScreenCastInfoCloseContent;
    }

    public final ILinkScreenCastOpenContent get_interactScreenCastInfoOpenContent() {
        return this._interactScreenCastInfoOpenContent;
    }

    public final ILinkRoomBattleInviteContent get_linkRoomFightInviteContent() {
        return this._linkRoomFightInviteContent;
    }

    public final ILinkmicRoomBattleRandomMatchSuccessContent get_linkRoomFightMatchSuccessContent() {
        return this._linkRoomFightMatchSuccessContent;
    }

    public final ILinkRoomBattleReplyContentBridge get_linkRoomFightReplyContent() {
        return this._linkRoomFightReplyContent;
    }

    public final ILinkmicGiftRecipientContent get_linkmicGiftRecipientContent() {
        return this._linkmicGiftRecipientContent;
    }

    public final int get_msgType() {
        return this._msgType;
    }

    public final ILinkmicProfitNormalPaidLinkmicAddPriceContent get_normalPaidLinkmicAddPriceContent() {
        return this._normalPaidLinkmicAddPriceContent;
    }

    public final ILinkmicProfitNormalPaidLinkmicCloseContent get_normalPaidLinkmicCloseContent() {
        return this._normalPaidLinkmicCloseContent;
    }

    public final ILinkmicProfitNormalPaidLinkmicConfigUpdateContent get_normalPaidLinkmicConfigUpdateContent() {
        return this._normalPaidLinkmicConfigUpdateContent;
    }

    public final ILinkmicProfitNormalPaidLinkmicOpenContent get_normalPaidLinkmicOpenContent() {
        return this._normalPaidLinkmicOpenContent;
    }

    public void setAudioSubtitleCheckInContent(ILinkmicProfitAudioSubtitleCheckInContent iLinkmicProfitAudioSubtitleCheckInContent) {
        this._audioSubtitleCheckInContent = iLinkmicProfitAudioSubtitleCheckInContent;
    }

    public void setAudioSubtitleCloseContent(ILinkmicProfitAudioSubtitleCloseContent iLinkmicProfitAudioSubtitleCloseContent) {
        this._audioSubtitleCloseContent = iLinkmicProfitAudioSubtitleCloseContent;
    }

    public void setAudioSubtitleStartContent(ILinkmicProfitAudioSubtitleStartContent iLinkmicProfitAudioSubtitleStartContent) {
        this._audioSubtitleStartContent = iLinkmicProfitAudioSubtitleStartContent;
    }

    public void setGameBarrageRtcRoomCreateContent(ILinkmicGameBarrageRtcRoomCreateContent iLinkmicGameBarrageRtcRoomCreateContent) {
        this._gameBarrageRtcRoomCreateContent = iLinkmicGameBarrageRtcRoomCreateContent;
    }

    public void setGameBarrageStartContent(ILinkmicGameBarrageStartContent iLinkmicGameBarrageStartContent) {
        this._gameBarrageStartContent = iLinkmicGameBarrageStartContent;
    }

    public void setGameBarrageStopContent(ILinkmicGameBarrageStopContent iLinkmicGameBarrageStopContent) {
        this._gameBarrageStopContent = iLinkmicGameBarrageStopContent;
    }

    public void setInteractScreenCastInfoCloseContent(ILinkScreenCastCloseContent iLinkScreenCastCloseContent) {
        this._interactScreenCastInfoCloseContent = iLinkScreenCastCloseContent;
    }

    public void setInteractScreenCastInfoOpenContent(ILinkScreenCastOpenContent iLinkScreenCastOpenContent) {
        this._interactScreenCastInfoOpenContent = iLinkScreenCastOpenContent;
    }

    public void setLinkRoomFightInviteContent(ILinkRoomBattleInviteContent iLinkRoomBattleInviteContent) {
        this._linkRoomFightInviteContent = iLinkRoomBattleInviteContent;
    }

    public void setLinkRoomFightMatchSuccessContent(ILinkmicRoomBattleRandomMatchSuccessContent iLinkmicRoomBattleRandomMatchSuccessContent) {
        this._linkRoomFightMatchSuccessContent = iLinkmicRoomBattleRandomMatchSuccessContent;
    }

    public void setLinkRoomFightReplyContent(ILinkRoomBattleReplyContentBridge iLinkRoomBattleReplyContentBridge) {
        this._linkRoomFightReplyContent = iLinkRoomBattleReplyContentBridge;
    }

    public void setLinkmicGiftRecipientContent(ILinkmicGiftRecipientContent iLinkmicGiftRecipientContent) {
        this._linkmicGiftRecipientContent = iLinkmicGiftRecipientContent;
    }

    public void setMsgType(int i) {
        this._msgType = i;
    }

    public void setNormalPaidLinkmicAddPriceContent(ILinkmicProfitNormalPaidLinkmicAddPriceContent iLinkmicProfitNormalPaidLinkmicAddPriceContent) {
        this._normalPaidLinkmicAddPriceContent = iLinkmicProfitNormalPaidLinkmicAddPriceContent;
    }

    public void setNormalPaidLinkmicCloseContent(ILinkmicProfitNormalPaidLinkmicCloseContent iLinkmicProfitNormalPaidLinkmicCloseContent) {
        this._normalPaidLinkmicCloseContent = iLinkmicProfitNormalPaidLinkmicCloseContent;
    }

    public void setNormalPaidLinkmicConfigUpdateContent(ILinkmicProfitNormalPaidLinkmicConfigUpdateContent iLinkmicProfitNormalPaidLinkmicConfigUpdateContent) {
        this._normalPaidLinkmicConfigUpdateContent = iLinkmicProfitNormalPaidLinkmicConfigUpdateContent;
    }

    public void setNormalPaidLinkmicOpenContent(ILinkmicProfitNormalPaidLinkmicOpenContent iLinkmicProfitNormalPaidLinkmicOpenContent) {
        this._normalPaidLinkmicOpenContent = iLinkmicProfitNormalPaidLinkmicOpenContent;
    }

    public final void set_audioSubtitleCheckInContent(ILinkmicProfitAudioSubtitleCheckInContent iLinkmicProfitAudioSubtitleCheckInContent) {
        this._audioSubtitleCheckInContent = iLinkmicProfitAudioSubtitleCheckInContent;
    }

    public final void set_audioSubtitleCloseContent(ILinkmicProfitAudioSubtitleCloseContent iLinkmicProfitAudioSubtitleCloseContent) {
        this._audioSubtitleCloseContent = iLinkmicProfitAudioSubtitleCloseContent;
    }

    public final void set_audioSubtitleStartContent(ILinkmicProfitAudioSubtitleStartContent iLinkmicProfitAudioSubtitleStartContent) {
        this._audioSubtitleStartContent = iLinkmicProfitAudioSubtitleStartContent;
    }

    public final void set_gameBarrageRtcRoomCreateContent(ILinkmicGameBarrageRtcRoomCreateContent iLinkmicGameBarrageRtcRoomCreateContent) {
        this._gameBarrageRtcRoomCreateContent = iLinkmicGameBarrageRtcRoomCreateContent;
    }

    public final void set_gameBarrageStartContent(ILinkmicGameBarrageStartContent iLinkmicGameBarrageStartContent) {
        this._gameBarrageStartContent = iLinkmicGameBarrageStartContent;
    }

    public final void set_gameBarrageStopContent(ILinkmicGameBarrageStopContent iLinkmicGameBarrageStopContent) {
        this._gameBarrageStopContent = iLinkmicGameBarrageStopContent;
    }

    public final void set_interactScreenCastInfoCloseContent(ILinkScreenCastCloseContent iLinkScreenCastCloseContent) {
        this._interactScreenCastInfoCloseContent = iLinkScreenCastCloseContent;
    }

    public final void set_interactScreenCastInfoOpenContent(ILinkScreenCastOpenContent iLinkScreenCastOpenContent) {
        this._interactScreenCastInfoOpenContent = iLinkScreenCastOpenContent;
    }

    public final void set_linkRoomFightInviteContent(ILinkRoomBattleInviteContent iLinkRoomBattleInviteContent) {
        this._linkRoomFightInviteContent = iLinkRoomBattleInviteContent;
    }

    public final void set_linkRoomFightMatchSuccessContent(ILinkmicRoomBattleRandomMatchSuccessContent iLinkmicRoomBattleRandomMatchSuccessContent) {
        this._linkRoomFightMatchSuccessContent = iLinkmicRoomBattleRandomMatchSuccessContent;
    }

    public final void set_linkRoomFightReplyContent(ILinkRoomBattleReplyContentBridge iLinkRoomBattleReplyContentBridge) {
        this._linkRoomFightReplyContent = iLinkRoomBattleReplyContentBridge;
    }

    public final void set_linkmicGiftRecipientContent(ILinkmicGiftRecipientContent iLinkmicGiftRecipientContent) {
        this._linkmicGiftRecipientContent = iLinkmicGiftRecipientContent;
    }

    public final void set_msgType(int i) {
        this._msgType = i;
    }

    public final void set_normalPaidLinkmicAddPriceContent(ILinkmicProfitNormalPaidLinkmicAddPriceContent iLinkmicProfitNormalPaidLinkmicAddPriceContent) {
        this._normalPaidLinkmicAddPriceContent = iLinkmicProfitNormalPaidLinkmicAddPriceContent;
    }

    public final void set_normalPaidLinkmicCloseContent(ILinkmicProfitNormalPaidLinkmicCloseContent iLinkmicProfitNormalPaidLinkmicCloseContent) {
        this._normalPaidLinkmicCloseContent = iLinkmicProfitNormalPaidLinkmicCloseContent;
    }

    public final void set_normalPaidLinkmicConfigUpdateContent(ILinkmicProfitNormalPaidLinkmicConfigUpdateContent iLinkmicProfitNormalPaidLinkmicConfigUpdateContent) {
        this._normalPaidLinkmicConfigUpdateContent = iLinkmicProfitNormalPaidLinkmicConfigUpdateContent;
    }

    public final void set_normalPaidLinkmicOpenContent(ILinkmicProfitNormalPaidLinkmicOpenContent iLinkmicProfitNormalPaidLinkmicOpenContent) {
        this._normalPaidLinkmicOpenContent = iLinkmicProfitNormalPaidLinkmicOpenContent;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkmicProfitMessage> getDelegate() {
        return this.delegate;
    }

    @Override // X.AbstractC1602990rhu, com.ss.ugc.live.sdk.message.data.IMessage
    public long getMessageId() {
        return super.getMessageId();
    }

    public LinkmicProfitMessage() {
        this.type = MessageType.LINK_MIC_PROFIT;
        this.delegate = new FlexModelDelegate<>(ILinkmicProfitMessage.class, this);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("msg_type", 2, C260330A2a.LIZJ, null);
        meta_msg_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("normal_paid_linkmic_open_content", 26, new C21247617yh("webcast.im.LinkmicProfitNormalPaidLinkmicOpenContent"), AFLambdaS301S0000000_5.get$arr$(1932));
        meta_normal_paid_linkmic_open_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("normal_paid_linkmic_close_content", 27, new C21247617yh("webcast.im.LinkmicProfitNormalPaidLinkmicCloseContent"), AFLambdaS301S0000000_5.get$arr$(1930));
        meta_normal_paid_linkmic_close_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("normal_paid_linkmic_config_update_content", 28, new C21247617yh("webcast.im.LinkmicProfitNormalPaidLinkmicConfigUpdateContent"), AFLambdaS301S0000000_5.get$arr$(1931));
        meta_normal_paid_linkmic_config_update_content = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("room_battle_invite_content", 31, new C21247617yh("webcast.im.LinkmicRoomBattleInviteContent"), AFLambdaS301S0000000_5.get$arr$(1933));
        meta_room_battle_invite_content = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("room_battle_reply_content", 32, new C21247617yh("webcast.im.LinkmicRoomBattleReplyContent"), AFLambdaS301S0000000_5.get$arr$(1935));
        meta_room_battle_reply_content = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("normal_paid_linkmic_add_price_content", 33, new C21247617yh("webcast.im.LinkmicProfitNormalPaidLinkmicAddPriceContent"), AFLambdaS301S0000000_5.get$arr$(1929));
        meta_normal_paid_linkmic_add_price_content = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("interactive_screen_cast_open_content", 34, new C21247617yh("webcast.im.LinkmicProfitInteractiveScreenCastOpenContent"), AFLambdaS301S0000000_5.get$arr$(1928));
        meta_interactive_screen_cast_open_content = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("interactive_screen_cast_close_content", 35, new C21247617yh("webcast.im.LinkmicProfitInteractiveScreenCastCloseContent"), AFLambdaS301S0000000_5.get$arr$(1927));
        meta_interactive_screen_cast_close_content = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("room_battle_match_success_content", 36, new C21247617yh("webcast.im.LinkmicRoomBattleMatchSuccessContent"), AFLambdaS301S0000000_5.get$arr$(1934));
        meta_room_battle_match_success_content = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("gift_recipient_content", 37, new C21247617yh("webcast.im.LinkmicGiftRecipientContent"), AFLambdaS301S0000000_5.get$arr$(1926));
        meta_gift_recipient_content = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("game_barrage_start_conetent", 41, new C21247617yh("webcast.im.LinkmicGameBarrageStartContent"), AFLambdaS301S0000000_5.get$arr$(1924));
        meta_game_barrage_start_conetent = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("game_barrage_stop_conetent", 42, new C21247617yh("webcast.im.LinkmicGameBarrageStopContent"), AFLambdaS301S0000000_5.get$arr$(1925));
        meta_game_barrage_stop_conetent = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("game_barrage_rtc_room_create_conetent", 43, new C21247617yh("webcast.im.LinkmicGameBarrageRtcRoomCreateContent"), AFLambdaS301S0000000_5.get$arr$(1923));
        meta_game_barrage_rtc_room_create_conetent = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("audio_subtitle_check_in_content", 38, new C21247617yh("webcast.im.LinkmicProfitAudioSubtitleCheckInContent"), AFLambdaS301S0000000_5.get$arr$(1919));
        meta_audio_subtitle_check_in_content = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("audio_subtitle_start_content", 39, new C21247617yh("webcast.im.LinkmicProfitAudioSubtitleStartContent"), AFLambdaS301S0000000_5.get$arr$(1921));
        meta_audio_subtitle_start_content = c21247917yk16;
        C21247917yk c21247917yk17 = new C21247917yk("audio_subtitle_close_content", 40, new C21247617yh("webcast.im.LinkmicProfitAudioSubtitleCloseContent"), AFLambdaS301S0000000_5.get$arr$(1920));
        meta_audio_subtitle_close_content = c21247917yk17;
        C21247917yk c21247917yk18 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1922));
        meta_common = c21247917yk18;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk13, c21247917yk11, c21247917yk7, c21247917yk10, c21247917yk14, c21247917yk3, c21247917yk5, c21247917yk12, c21247917yk2, c21247917yk8, c21247917yk18, c21247917yk4, c21247917yk, c21247917yk6, c21247917yk9, c21247917yk17, c21247917yk15, c21247917yk16};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicProfitMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.LinkmicProfitMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 18);
        META = new C21247817yj(LinkmicProfitMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkmicProfitMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkmicProfitMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicProfitMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.LINK_MIC_PROFIT;
        this.delegate = new FlexModelDelegate<>(ILinkmicProfitMessage.class, this);
        getDelegate().getDataNode().initWith(reader, META);
    }
}
