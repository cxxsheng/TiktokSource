package com.bytedance.android.livesdk.message.model;

import X.C0AD5;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes8.dex */
public interface ILinkMicDynamicEmojiMessage extends FlexModel<ILinkMicDynamicEmojiMessage>, IBaseLiveMessage {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean currUserIsAnchor();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ ICommonMessageData getBaseMessage();

    C0AD5 getDynamicEmoji();

    ITalkRoomDynamicEmojiFlex getDynamicEmojiFlex();

    IBaseUser getFromUser();

    IPublicAreaCommon getPublicAreaCommon();

    IImageModel getRandomEmojiImage();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ byte[] getRawPayload();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ long getReceiveTime();

    IBaseUser getToUser();

    boolean isFriendTreeInteractEmoji();

    boolean isInteractEmoji();

    boolean isSoundEmoji();

    boolean isThanksInteractEmoji();

    /* synthetic */ void setBaseMessage(ICommonMessageData iCommonMessageData);

    void setCurrUserIsAnchor(boolean z);

    void setDynamicEmojiFlex(ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex);

    void setFromUser(IBaseUser iBaseUser);

    void setRandomEmojiImage(IImageModel iImageModel);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean supportDisplayText();
}
