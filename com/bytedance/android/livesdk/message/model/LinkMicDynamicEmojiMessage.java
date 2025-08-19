package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.TalkRoomDynamicEmoji;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkMicDynamicEmojiMessage extends BaseLiveMessage implements IPublicScreenMessage, ILinkMicDynamicEmojiMessage, FlexModel.Delegated<ILinkMicDynamicEmojiMessage> {
    public transient FlexModelDelegate<ILinkMicDynamicEmojiMessage> delegate = new FlexModelDelegate<>(ILinkMicDynamicEmojiMessage.class, this);

    @SerializedName("emoji")
    public TalkRoomDynamicEmoji dynamicEmoji;

    @SerializedName("from_user")
    public User fromUser;

    @SerializedName("public_area_common")
    public PublicAreaCommon publicAreaCommon;

    @SerializedName("emoji_image_result")
    public ImageModel randomEmojiImage;

    @SerializedName("to_user")
    public User toUser;

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public IBaseUser getUserInMessage() {
        return null;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkMicDynamicEmojiMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage
    public ITalkRoomDynamicEmojiFlex getDynamicEmoji() {
        return this.dynamicEmoji;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage
    public ITalkRoomDynamicEmojiFlex getDynamicEmojiFlex() {
        return this.dynamicEmoji;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage
    public IBaseUser getFromUser() {
        return this.fromUser;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage
    public PublicAreaCommon getPublicAreaCommon() {
        return this.publicAreaCommon;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage
    public ImageModel getRandomEmojiImage() {
        return this.randomEmojiImage;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage
    public IBaseUser getToUser() {
        return this.toUser;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public PublicAreaCommon getOrInitPublicAreaCommon() {
        if (this.publicAreaCommon == null) {
            this.publicAreaCommon = new PublicAreaCommon();
        }
        return this.publicAreaCommon;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage
    public boolean isSoundEmoji() {
        TalkRoomDynamicEmoji talkRoomDynamicEmoji = this.dynamicEmoji;
        if (talkRoomDynamicEmoji != null && talkRoomDynamicEmoji.isSoundEmoji()) {
            return true;
        }
        return false;
    }

    public LinkMicDynamicEmojiMessage() {
        this.type = MessageType.LINK_MIC_DYNAMIC_EMOJI_MESSAGE;
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean canText() {
        if (getBaseMessage() != null && getBaseMessage().supportDisplayText()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.message.model.BaseLiveMessage, X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean supportDisplayText() {
        if (getBaseMessage() != null && getBaseMessage().supportDisplayText()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage
    public boolean isFriendTreeInteractEmoji() {
        User user;
        TalkRoomDynamicEmoji talkRoomDynamicEmoji;
        User user2 = this.fromUser;
        if (user2 != null && user2.getUserIdCompat().LIZ() && (user = this.toUser) != null && user.getUserIdCompat().LIZ() && (talkRoomDynamicEmoji = this.dynamicEmoji) != null && talkRoomDynamicEmoji.isComboEmoji()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage
    public boolean isInteractEmoji() {
        User user;
        TalkRoomDynamicEmoji talkRoomDynamicEmoji;
        User user2 = this.fromUser;
        if (user2 != null && user2.getUserIdCompat().LIZ() && (user = this.toUser) != null && user.getUserIdCompat().LIZ() && (talkRoomDynamicEmoji = this.dynamicEmoji) != null && talkRoomDynamicEmoji.isInteractEmoji()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage
    public boolean isThanksInteractEmoji() {
        User user;
        TalkRoomDynamicEmoji talkRoomDynamicEmoji;
        User user2 = this.fromUser;
        if (user2 != null && user2.getUserIdCompat().LIZ() && (user = this.toUser) != null && user.getUserIdCompat().LIZ() && (talkRoomDynamicEmoji = this.dynamicEmoji) != null && talkRoomDynamicEmoji.emojiCategory == 4) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicDynamicEmojiMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicDynamicEmojiMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage
    public void setDynamicEmojiFlex(ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex) {
        this.dynamicEmoji = (TalkRoomDynamicEmoji) ModelXCastToKt.getFlexOriginInstance(iTalkRoomDynamicEmojiFlex);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage
    public void setFromUser(IBaseUser iBaseUser) {
        this.fromUser = (User) ModelXCastToKt.getFlexOriginInstance(iBaseUser);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage
    public void setRandomEmojiImage(IImageModel iImageModel) {
        this.randomEmojiImage = (ImageModel) ModelXCastToKt.getFlexOriginInstance(iImageModel);
    }
}
