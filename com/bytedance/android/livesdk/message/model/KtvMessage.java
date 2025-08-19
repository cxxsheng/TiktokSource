package com.bytedance.android.livesdk.message.model;

import X.C0A2Z;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2453509cg;
import X.C2508509lY;
import X.C2586009y3;
import X.C2586309y6;
import X.C2586409y7;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class KtvMessage extends BaseLiveMessage implements FlexModel.Delegated<IKtvMessage>, IKtvMessage {
    public static final C2586309y6 Companion = new C2586309y6();
    public static final InterfaceC21248117ym<KtvMessage> META;
    public static final InterfaceC21252217zR meta_audience_add_song_setting_changed;
    public static final InterfaceC21252217zR meta_audience_multi_chorus_setting_changed;
    public static final InterfaceC21252217zR meta_audience_order_song_chat_content;
    public static final InterfaceC21252217zR meta_audience_order_song_content;
    public static final InterfaceC21252217zR meta_close_ktv_component_content;
    public static final InterfaceC21252217zR meta_common;
    public static final InterfaceC21252217zR meta_ktv_stage_hide_lyrics_switch_changed;
    public static final InterfaceC21252217zR meta_message_type;
    public static final InterfaceC21252217zR meta_multi_chorus_waiting_list_changed;
    public static final InterfaceC21252217zR meta_open_ktv_component_content;
    public static final InterfaceC21252217zR meta_pause_play_song_content;
    public static final InterfaceC21252217zR meta_permit_want_to_listen_song;
    public static final InterfaceC21252217zR meta_set_setting_order_song_content;
    public static final InterfaceC21252217zR meta_song_waiting_list_changed;
    public static final InterfaceC21252217zR meta_want_to_listen_song_list_changed;
    public static final InterfaceC21252217zR meta_want_to_listen_song_removed;

    @SerializedName("audience_add_song_setting_changed")
    public AudienceAddSongSettingChangedContent _audienceAddSongSettingChangedContent;

    @SerializedName("audience_multi_chorus_setting_changed")
    public AudienceMultiChorusSettingChangedContent _audienceMultiChorusSettingChangedContent;

    @SerializedName("audience_order_song_chat_content")
    public AudienceOrderSongChatContent _audienceOrderSongChatContent;

    @SerializedName("audience_order_song_content")
    public C2508509lY _audienceOrderSongContent;

    @SerializedName("close_ktv_component_content")
    public C2586409y7 _closeKtvComponentContent;

    @SerializedName("ktv_stage_hide_lyrics_switch_changed")
    public C2586009y3 _ktvStageHideLyricsSwitchChanged;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public int _messageType;

    @SerializedName("multi_chorus_waiting_list_changed")
    public MultiChorusWaitingListChangedContent _multiChorusWaitingListChangedContent;

    @SerializedName("open_ktv_component_content")
    public OpenKtvComponentContent _openKtvComponentContent;

    @SerializedName("pause_play_song_content")
    public PausePlaySongContent _pausePlaySongContent;

    @SerializedName("permit_want_to_listen_song")
    public PermitWantToListenSongContent _permitWantToListenSong;

    @SerializedName("set_setting_order_song_content")
    public C2453509cg _setSettingOrderSongContent;

    @SerializedName("song_waiting_list_changed")
    public SongWaitingListChangedContent _songWaitingListChangedContent;

    @SerializedName("want_to_listen_song_list_changed")
    public WantListenListChangedContent _wantListenListChangedContent;

    @SerializedName("want_to_listen_song_removed")
    public WantToListenSongRemovedContent _wantToListenSongRemovedContent;
    public final transient FlexModelDelegate<IKtvMessage> delegate;

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public AudienceAddSongSettingChangedContent getAudienceAddSongSettingChangedContent() {
        return this._audienceAddSongSettingChangedContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public AudienceMultiChorusSettingChangedContent getAudienceMultiChorusSettingChangedContent() {
        return this._audienceMultiChorusSettingChangedContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public AudienceOrderSongChatContent getAudienceOrderSongChatContent() {
        return this._audienceOrderSongChatContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public C2508509lY getAudienceOrderSongContent() {
        return this._audienceOrderSongContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public C2586409y7 getCloseKtvComponentContent() {
        return this._closeKtvComponentContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public C2586009y3 getKtvStageHideLyricsSwitchChanged() {
        return this._ktvStageHideLyricsSwitchChanged;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public int getMessageType() {
        return this._messageType;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public MultiChorusWaitingListChangedContent getMultiChorusWaitingListChangedContent() {
        return this._multiChorusWaitingListChangedContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public OpenKtvComponentContent getOpenKtvComponentContent() {
        return this._openKtvComponentContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public PausePlaySongContent getPausePlaySongContent() {
        return this._pausePlaySongContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public PermitWantToListenSongContent getPermitWantToListenSong() {
        return this._permitWantToListenSong;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public C2453509cg getSetSettingOrderSongContent() {
        return this._setSettingOrderSongContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public SongWaitingListChangedContent getSongWaitingListChangedContent() {
        return this._songWaitingListChangedContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public WantListenListChangedContent getWantListenListChangedContent() {
        return this._wantListenListChangedContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public WantToListenSongRemovedContent getWantToListenSongRemovedContent() {
        return this._wantToListenSongRemovedContent;
    }

    public final AudienceAddSongSettingChangedContent get_audienceAddSongSettingChangedContent() {
        return this._audienceAddSongSettingChangedContent;
    }

    public final AudienceMultiChorusSettingChangedContent get_audienceMultiChorusSettingChangedContent() {
        return this._audienceMultiChorusSettingChangedContent;
    }

    public final AudienceOrderSongChatContent get_audienceOrderSongChatContent() {
        return this._audienceOrderSongChatContent;
    }

    public final C2508509lY get_audienceOrderSongContent() {
        return this._audienceOrderSongContent;
    }

    public final C2586409y7 get_closeKtvComponentContent() {
        return this._closeKtvComponentContent;
    }

    public final C2586009y3 get_ktvStageHideLyricsSwitchChanged() {
        return this._ktvStageHideLyricsSwitchChanged;
    }

    public final int get_messageType() {
        return this._messageType;
    }

    public final MultiChorusWaitingListChangedContent get_multiChorusWaitingListChangedContent() {
        return this._multiChorusWaitingListChangedContent;
    }

    public final OpenKtvComponentContent get_openKtvComponentContent() {
        return this._openKtvComponentContent;
    }

    public final PausePlaySongContent get_pausePlaySongContent() {
        return this._pausePlaySongContent;
    }

    public final PermitWantToListenSongContent get_permitWantToListenSong() {
        return this._permitWantToListenSong;
    }

    public final C2453509cg get_setSettingOrderSongContent() {
        return this._setSettingOrderSongContent;
    }

    public final SongWaitingListChangedContent get_songWaitingListChangedContent() {
        return this._songWaitingListChangedContent;
    }

    public final WantListenListChangedContent get_wantListenListChangedContent() {
        return this._wantListenListChangedContent;
    }

    public final WantToListenSongRemovedContent get_wantToListenSongRemovedContent() {
        return this._wantToListenSongRemovedContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public void setAudienceAddSongSettingChangedContent(AudienceAddSongSettingChangedContent audienceAddSongSettingChangedContent) {
        this._audienceAddSongSettingChangedContent = audienceAddSongSettingChangedContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public void setAudienceMultiChorusSettingChangedContent(AudienceMultiChorusSettingChangedContent audienceMultiChorusSettingChangedContent) {
        this._audienceMultiChorusSettingChangedContent = audienceMultiChorusSettingChangedContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public void setAudienceOrderSongChatContent(AudienceOrderSongChatContent audienceOrderSongChatContent) {
        this._audienceOrderSongChatContent = audienceOrderSongChatContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public void setAudienceOrderSongContent(C2508509lY c2508509lY) {
        this._audienceOrderSongContent = c2508509lY;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public void setCloseKtvComponentContent(C2586409y7 c2586409y7) {
        this._closeKtvComponentContent = c2586409y7;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public void setKtvStageHideLyricsSwitchChanged(C2586009y3 c2586009y3) {
        this._ktvStageHideLyricsSwitchChanged = c2586009y3;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public void setMessageType(int i) {
        this._messageType = i;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public void setMultiChorusWaitingListChangedContent(MultiChorusWaitingListChangedContent multiChorusWaitingListChangedContent) {
        this._multiChorusWaitingListChangedContent = multiChorusWaitingListChangedContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public void setOpenKtvComponentContent(OpenKtvComponentContent openKtvComponentContent) {
        this._openKtvComponentContent = openKtvComponentContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public void setPausePlaySongContent(PausePlaySongContent pausePlaySongContent) {
        this._pausePlaySongContent = pausePlaySongContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public void setPermitWantToListenSong(PermitWantToListenSongContent permitWantToListenSongContent) {
        this._permitWantToListenSong = permitWantToListenSongContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public void setSetSettingOrderSongContent(C2453509cg c2453509cg) {
        this._setSettingOrderSongContent = c2453509cg;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public void setSongWaitingListChangedContent(SongWaitingListChangedContent songWaitingListChangedContent) {
        this._songWaitingListChangedContent = songWaitingListChangedContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public void setWantListenListChangedContent(WantListenListChangedContent wantListenListChangedContent) {
        this._wantListenListChangedContent = wantListenListChangedContent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IKtvMessage
    public void setWantToListenSongRemovedContent(WantToListenSongRemovedContent wantToListenSongRemovedContent) {
        this._wantToListenSongRemovedContent = wantToListenSongRemovedContent;
    }

    public final void set_audienceAddSongSettingChangedContent(AudienceAddSongSettingChangedContent audienceAddSongSettingChangedContent) {
        this._audienceAddSongSettingChangedContent = audienceAddSongSettingChangedContent;
    }

    public final void set_audienceMultiChorusSettingChangedContent(AudienceMultiChorusSettingChangedContent audienceMultiChorusSettingChangedContent) {
        this._audienceMultiChorusSettingChangedContent = audienceMultiChorusSettingChangedContent;
    }

    public final void set_audienceOrderSongChatContent(AudienceOrderSongChatContent audienceOrderSongChatContent) {
        this._audienceOrderSongChatContent = audienceOrderSongChatContent;
    }

    public final void set_audienceOrderSongContent(C2508509lY c2508509lY) {
        this._audienceOrderSongContent = c2508509lY;
    }

    public final void set_closeKtvComponentContent(C2586409y7 c2586409y7) {
        this._closeKtvComponentContent = c2586409y7;
    }

    public final void set_ktvStageHideLyricsSwitchChanged(C2586009y3 c2586009y3) {
        this._ktvStageHideLyricsSwitchChanged = c2586009y3;
    }

    public final void set_messageType(int i) {
        this._messageType = i;
    }

    public final void set_multiChorusWaitingListChangedContent(MultiChorusWaitingListChangedContent multiChorusWaitingListChangedContent) {
        this._multiChorusWaitingListChangedContent = multiChorusWaitingListChangedContent;
    }

    public final void set_openKtvComponentContent(OpenKtvComponentContent openKtvComponentContent) {
        this._openKtvComponentContent = openKtvComponentContent;
    }

    public final void set_pausePlaySongContent(PausePlaySongContent pausePlaySongContent) {
        this._pausePlaySongContent = pausePlaySongContent;
    }

    public final void set_permitWantToListenSong(PermitWantToListenSongContent permitWantToListenSongContent) {
        this._permitWantToListenSong = permitWantToListenSongContent;
    }

    public final void set_setSettingOrderSongContent(C2453509cg c2453509cg) {
        this._setSettingOrderSongContent = c2453509cg;
    }

    public final void set_songWaitingListChangedContent(SongWaitingListChangedContent songWaitingListChangedContent) {
        this._songWaitingListChangedContent = songWaitingListChangedContent;
    }

    public final void set_wantListenListChangedContent(WantListenListChangedContent wantListenListChangedContent) {
        this._wantListenListChangedContent = wantListenListChangedContent;
    }

    public final void set_wantToListenSongRemovedContent(WantToListenSongRemovedContent wantToListenSongRemovedContent) {
        this._wantToListenSongRemovedContent = wantToListenSongRemovedContent;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IKtvMessage> getDelegate() {
        return this.delegate;
    }

    public KtvMessage() {
        this.type = MessageType.KTV_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IKtvMessage.class, this);
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean canText() {
        if ((getMessageType() == 3 || getMessageType() == 4) && getAudienceOrderSongChatContent() != null) {
            return true;
        }
        return false;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk(PushMessageHelper.MESSAGE_TYPE, 2, C0A2Z.LIZJ, null);
        meta_message_type = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("set_setting_order_song_content", 3, new C21247617yh("webcast.im.SetSettingOrderSongContent"), AFLambdaS301S0000000_5.get$arr$(1637));
        meta_set_setting_order_song_content = c21247917yk2;
        C21247917yk c21247917yk3 = new C21247917yk("audience_order_song_content", 4, new C21247617yh("webcast.im.AudienceOrderSongContent"), AFLambdaS301S0000000_5.get$arr$(1629));
        meta_audience_order_song_content = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("audience_order_song_chat_content", 5, new C21247617yh("webcast.im.AudienceOrderSongChatContent"), AFLambdaS301S0000000_5.get$arr$(1628));
        meta_audience_order_song_chat_content = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("pause_play_song_content", 6, new C21247617yh("webcast.im.PausePlaySongContent"), AFLambdaS301S0000000_5.get$arr$(1635));
        meta_pause_play_song_content = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("open_ktv_component_content", 7, new C21247617yh("webcast.im.OpenKtvComponentContent"), AFLambdaS301S0000000_5.get$arr$(1634));
        meta_open_ktv_component_content = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("close_ktv_component_content", 8, new C21247617yh("webcast.im.CloseKtvComponentContent"), AFLambdaS301S0000000_5.get$arr$(1630));
        meta_close_ktv_component_content = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("audience_add_song_setting_changed", 9, new C21247617yh("webcast.im.AudienceAddSongSettingChangedContent"), AFLambdaS301S0000000_5.get$arr$(1626));
        meta_audience_add_song_setting_changed = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("song_waiting_list_changed", 10, new C21247617yh("webcast.im.SongWaitingListChangedContent"), AFLambdaS301S0000000_5.get$arr$(1638));
        meta_song_waiting_list_changed = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("want_to_listen_song_list_changed", 11, new C21247617yh("webcast.im.WantToListenSongListChangedContent"), AFLambdaS301S0000000_5.get$arr$(1639));
        meta_want_to_listen_song_list_changed = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("permit_want_to_listen_song", 12, new C21247617yh("webcast.im.PermitWantToListenSongContent"), AFLambdaS301S0000000_5.get$arr$(1636));
        meta_permit_want_to_listen_song = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("audience_multi_chorus_setting_changed", 14, new C21247617yh("webcast.im.AudienceMultiChorusSettingChangedContent"), AFLambdaS301S0000000_5.get$arr$(1627));
        meta_audience_multi_chorus_setting_changed = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("multi_chorus_waiting_list_changed", 15, new C21247617yh("webcast.im.MultiChorusWaitingListChangedContent"), AFLambdaS301S0000000_5.get$arr$(1633));
        meta_multi_chorus_waiting_list_changed = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("want_to_listen_song_removed", 13, new C21247617yh("webcast.im.WantToListenSongRemovedContent"), AFLambdaS301S0000000_5.get$arr$(1640));
        meta_want_to_listen_song_removed = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("ktv_stage_hide_lyrics_switch_changed", 16, new C21247617yh("webcast.im.KTVStageHideLyricsSwitchChangedContent"), AFLambdaS301S0000000_5.get$arr$(1632));
        meta_ktv_stage_hide_lyrics_switch_changed = c21247917yk15;
        C21247917yk c21247917yk16 = new C21247917yk("common", 1, new C21247617yh("webcast.im.Common"), AFLambdaS301S0000000_5.get$arr$(1631));
        meta_common = c21247917yk16;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk12, c21247917yk10, c21247917yk4, c21247917yk3, c21247917yk6, c21247917yk9, c21247917yk, c21247917yk11, c21247917yk5, c21247917yk14, c21247917yk15, c21247917yk7, c21247917yk16, c21247917yk13, c21247917yk8, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(KtvMessage.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.KtvMessage");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 16);
        META = new C21247817yj(KtvMessage.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IKtvMessage>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castTo(type);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IKtvMessage>> R castToOrNull(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return (R) getDelegate().castToOrNull(type);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvMessage(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.type = MessageType.KTV_MESSAGE;
        this.delegate = new FlexModelDelegate<>(IKtvMessage.class, this);
        getDelegate().getDataNode().initWith(reader, META);
    }
}
