package com.bytedance.android.livesdk.message.model;

import X.C2453509cg;
import X.C2508509lY;
import X.C2586009y3;
import X.C2586409y7;
import X.C2596109zg;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface IKtvMessage extends FlexModel<IKtvMessage>, IBaseLiveMessage {
    public static final C2596109zg Companion = new Object() { // from class: X.09zg
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean currUserIsAnchor();

    AudienceAddSongSettingChangedContent getAudienceAddSongSettingChangedContent();

    AudienceMultiChorusSettingChangedContent getAudienceMultiChorusSettingChangedContent();

    AudienceOrderSongChatContent getAudienceOrderSongChatContent();

    C2508509lY getAudienceOrderSongContent();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ ICommonMessageData getBaseMessage();

    C2586409y7 getCloseKtvComponentContent();

    C2586009y3 getKtvStageHideLyricsSwitchChanged();

    int getMessageType();

    MultiChorusWaitingListChangedContent getMultiChorusWaitingListChangedContent();

    OpenKtvComponentContent getOpenKtvComponentContent();

    PausePlaySongContent getPausePlaySongContent();

    PermitWantToListenSongContent getPermitWantToListenSong();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ byte[] getRawPayload();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ long getReceiveTime();

    C2453509cg getSetSettingOrderSongContent();

    SongWaitingListChangedContent getSongWaitingListChangedContent();

    WantListenListChangedContent getWantListenListChangedContent();

    WantToListenSongRemovedContent getWantToListenSongRemovedContent();

    void setAudienceAddSongSettingChangedContent(AudienceAddSongSettingChangedContent audienceAddSongSettingChangedContent);

    void setAudienceMultiChorusSettingChangedContent(AudienceMultiChorusSettingChangedContent audienceMultiChorusSettingChangedContent);

    void setAudienceOrderSongChatContent(AudienceOrderSongChatContent audienceOrderSongChatContent);

    void setAudienceOrderSongContent(C2508509lY c2508509lY);

    /* synthetic */ void setBaseMessage(ICommonMessageData iCommonMessageData);

    void setCloseKtvComponentContent(C2586409y7 c2586409y7);

    void setKtvStageHideLyricsSwitchChanged(C2586009y3 c2586009y3);

    void setMessageType(int i);

    void setMultiChorusWaitingListChangedContent(MultiChorusWaitingListChangedContent multiChorusWaitingListChangedContent);

    void setOpenKtvComponentContent(OpenKtvComponentContent openKtvComponentContent);

    void setPausePlaySongContent(PausePlaySongContent pausePlaySongContent);

    void setPermitWantToListenSong(PermitWantToListenSongContent permitWantToListenSongContent);

    void setSetSettingOrderSongContent(C2453509cg c2453509cg);

    void setSongWaitingListChangedContent(SongWaitingListChangedContent songWaitingListChangedContent);

    void setWantListenListChangedContent(WantListenListChangedContent wantListenListChangedContent);

    void setWantToListenSongRemovedContent(WantToListenSongRemovedContent wantToListenSongRemovedContent);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean supportDisplayText();
}
