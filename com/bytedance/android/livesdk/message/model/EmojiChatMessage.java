package com.bytedance.android.livesdk.message.model;

import X.AbstractC260320A1z;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.message.IChatMessage;
import com.bytedance.android.live.base.model.message.IEmojiChatMessage;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.Map;

@ProtoMessage("webcast.im.EmojiChatMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class EmojiChatMessage extends AbstractC260320A1z implements FlexModel.Delegated<IEmojiChatMessage>, IEmojiChatMessage {

    @SerializedName("default_content")
    public String defaultContent;
    public final transient FlexModelDelegate<IEmojiChatMessage> delegate = new FlexModelDelegate<>(IEmojiChatMessage.class, this);

    @SerializedName("emoji_content")
    public Text emojiContent;

    @SerializedName("emoji_id")
    public Long emojiId;

    @SerializedName("from_intercom")
    public boolean fromIntercom;

    @SerializedName("intercom_hide_user_card")
    public boolean intercomHideUserCard;
    public boolean isSelfSendFake;

    @SerializedName("public_area_common")
    public PublicAreaCommon publicAreaCommon;

    @SerializedName("user")
    public User userInfo;

    @Override // com.bytedance.android.live.base.model.message.IPinMessage
    public boolean canPin() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage, com.bytedance.android.live.base.model.message.IPinMessage
    public final /* synthetic */ Map getBuriedPoint() {
        return IChatMessage.CC.$default$getBuriedPoint(this);
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage
    public PublicAreaCommon getCommonArea() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.IPinMessage
    public long getPinCommenterId() {
        return 0L;
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage, com.bytedance.android.live.base.model.message.IPinMessage
    public final /* synthetic */ long getPinMessageShowArea() {
        return IChatMessage.CC.$default$getPinMessageShowArea(this);
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage, com.bytedance.android.live.base.model.message.IPinMessage
    public final /* synthetic */ IBaseUser getPinUser() {
        return getChatUserInfo();
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage
    public String getChatContent() {
        return this.defaultContent;
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage
    public User getChatUserInfo() {
        return this.userInfo;
    }

    @Override // com.bytedance.android.live.base.model.message.IEmojiChatMessage
    public String getDefaultContent() {
        return this.defaultContent;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IEmojiChatMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.live.base.model.message.IEmojiChatMessage
    public Text getEmojiContent() {
        return this.emojiContent;
    }

    @Override // com.bytedance.android.live.base.model.message.IEmojiChatMessage
    public Long getEmojiId() {
        return this.emojiId;
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage
    public IText getRichText() {
        return this.emojiContent;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public IBaseUser getUserInMessage() {
        return this.userInfo;
    }

    @Override // com.bytedance.android.live.base.model.message.IEmojiChatMessage
    public User getUserInfo() {
        return this.userInfo;
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean isFromOtherIntercomRoom() {
        return this.fromIntercom;
    }

    public boolean isSelfSendFake() {
        return this.isSelfSendFake;
    }

    @Override // com.bytedance.android.live.base.model.message.IPinMessage
    public long getPinBaseMessageId() {
        return getMessageId();
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean canText() {
        if (this.userInfo != null && !StringUtils.isEmpty(this.defaultContent)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public PublicAreaCommon getOrInitPublicAreaCommon() {
        if (this.publicAreaCommon == null) {
            this.publicAreaCommon = new PublicAreaCommon();
        }
        return this.publicAreaCommon;
    }

    public EmojiChatMessage() {
        this.type = MessageType.EMOJI_CHAT_MESSAGE;
    }

    @Override // com.bytedance.android.livesdk.message.model.BaseLiveMessage, X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean supportDisplayText() {
        if (getBaseMessage() != null && getBaseMessage().supportDisplayText()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IEmojiChatMessage
    public void setDefaultContent(String str) {
        this.defaultContent = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IEmojiChatMessage
    public void setEmojiId(Long l) {
        this.emojiId = l;
    }

    @Override // com.bytedance.android.live.base.model.message.IEmojiChatMessage
    public void setSelfSendFake(boolean z) {
        this.isSelfSendFake = z;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IEmojiChatMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IEmojiChatMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }

    @Override // com.bytedance.android.live.base.model.message.IEmojiChatMessage
    public void setEmojiContent(IText iText) {
        this.emojiContent = (Text) ModelUtilsKt.LIZ(Text.class, iText);
    }

    @Override // com.bytedance.android.live.base.model.message.IEmojiChatMessage
    public void setUserInfo(IBaseUser iBaseUser) {
        this.userInfo = (User) ModelUtilsKt.LIZ(User.class, iBaseUser);
    }
}
