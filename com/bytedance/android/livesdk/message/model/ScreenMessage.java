package com.bytedance.android.livesdk.message.model;

import X.AbstractC260320A1z;
import X.C2493509j8;
import X.C2582509xU;
import X.C2582709xW;
import X.InterfaceC1588040rJn;
import X.InterfaceC21248217yn;
import X.InterfaceC2582409xT;
import android.text.Spannable;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.data.ChatOperateData;
import com.bytedance.android.live.base.model.data.ScreenChatMessageContentExt;
import com.bytedance.android.live.base.model.data.ScreenOfficialCommentConfig;
import com.bytedance.android.live.base.model.message.IChatMessage;
import com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage;
import com.bytedance.android.live.base.model.message.IScreenMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.MessageIdentity;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

@ProtoMessage("webcast.im.ScreenChatMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class ScreenMessage extends AbstractC260320A1z implements FlexModel.Delegated<IScreenMessage>, IScreenMessage, IDanmakuRichTextMessage, ChatOperateData.IChatOperateHolder, InterfaceC1588040rJn {

    @SerializedName("background_image_v2")
    public ImageModel background;

    @SerializedName("effect_v2")
    public C2493509j8 ceremonyEffect;

    @IgnoreProtoFieldCheck
    @SerializedName("chat_id")
    public long chatId;

    @SerializedName("screen_chat_type")
    public int chatType;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("content_ext")
    public ScreenChatMessageContentExt contentExt;

    @SerializedName("event_time")
    public long eventTime;
    public C2582509xU mStatusInfo;

    @SerializedName("chat_identity_info")
    public MessageIdentity messageIdentity;

    @SerializedName("public_area_does_not_display")
    public boolean notShowInPublicScreen;

    @SerializedName("official_comment_config")
    public ScreenOfficialCommentConfig officialCommentConfig;

    @SerializedName("priority")
    public int priority;

    @SerializedName("public_area_common")
    public PublicAreaCommon publicAreaCommon;

    @SerializedName("rtf_content_v2")
    public Text richDisplayText;

    @SerializedName("send_review")
    public boolean sendReview;

    @SerializedName("user")
    public User userInfo;
    public final transient FlexModelDelegate<IScreenMessage> delegate = new FlexModelDelegate<>(IScreenMessage.class, this);
    public long danmakuReceiveTime = 0;
    public long apiSuccessTime = 0;
    public long startSendTime = 0;
    public boolean isSelfAndMock = false;
    public transient ChatOperateData chatOperateData = new ChatOperateData();
    public Spannable renderSpan = null;
    public InterfaceC2582409xT selfRichDisplayText = null;
    public float selfImageScale = 1.0f;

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

    @Override // X.InterfaceC1588040rJn
    public boolean isSecretChat() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IScreenMessage
    public long getApiSuccessTime() {
        return this.apiSuccessTime;
    }

    @Override // com.bytedance.android.live.base.model.message.IScreenMessage
    public ImageModel getBackground() {
        return this.background;
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage
    public String getChatContent() {
        return this.content;
    }

    public long getChatId() {
        return this.chatId;
    }

    @Override // com.bytedance.android.live.base.model.data.ChatOperateData.IChatOperateHolder
    public ChatOperateData getChatOperateData() {
        return this.chatOperateData;
    }

    public int getChatType() {
        return this.chatType;
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage
    public User getChatUserInfo() {
        return this.userInfo;
    }

    @Override // com.bytedance.android.live.base.model.message.IScreenMessage
    public String getContent() {
        return this.content;
    }

    @Override // com.bytedance.android.live.base.model.message.IScreenMessage
    public ScreenChatMessageContentExt getContentExt() {
        return this.contentExt;
    }

    @Override // com.bytedance.android.live.base.model.message.IScreenMessage
    public long getDanmakuReceiveTime() {
        return this.danmakuReceiveTime;
    }

    @Override // com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage
    public String getDefaultContent() {
        return this.content;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IScreenMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.live.base.model.message.IScreenMessage
    public C2493509j8 getEffect() {
        return this.ceremonyEffect;
    }

    @Override // com.bytedance.android.live.base.model.message.IScreenMessage
    public long getEventTime() {
        return this.eventTime;
    }

    @Override // X.AbstractC260320A1z, com.bytedance.android.live.base.model.message.IBaseInteractivityMessage
    public MessageIdentity getMessageIdentity() {
        return this.messageIdentity;
    }

    @Override // com.bytedance.android.live.base.model.message.IScreenMessage
    public ScreenOfficialCommentConfig getOfficialCommentConfig() {
        return this.officialCommentConfig;
    }

    @Override // com.bytedance.android.live.base.model.message.IScreenMessage, com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage
    public Spannable getRenderSpan() {
        return this.renderSpan;
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage
    public Text getRichText() {
        return this.richDisplayText;
    }

    @Override // com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage
    public Text getRichTextContent() {
        return this.richDisplayText;
    }

    @Override // com.bytedance.android.live.base.model.message.IScreenMessage
    public boolean getSendReview() {
        return this.sendReview;
    }

    @Override // com.bytedance.android.live.base.model.message.IScreenMessage
    public long getStartSendTime() {
        return this.startSendTime;
    }

    @Override // X.InterfaceC1588040rJn
    public C2582509xU getStatusInfo() {
        return this.mStatusInfo;
    }

    @Override // X.InterfaceC1588040rJn
    public IBaseUser getUser() {
        return this.userInfo;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public IBaseUser getUserInMessage() {
        return this.userInfo;
    }

    @Override // com.bytedance.android.live.base.model.message.IScreenMessage
    public User getUserInfo() {
        return this.userInfo;
    }

    @Override // com.bytedance.android.live.base.model.message.IScreenMessage
    public boolean isLocalInsertMsg() {
        return this.isLocalInsertMsg;
    }

    @Override // com.bytedance.android.live.base.model.message.IScreenMessage
    public boolean isSelfAndMock() {
        return this.isSelfAndMock;
    }

    @Override // com.bytedance.android.live.base.model.message.IScreenMessage
    public boolean notShowInPublicScreen() {
        return this.notShowInPublicScreen;
    }

    public boolean getIsHighPriority() {
        if (this.priority != 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IPinMessage
    public long getPinBaseMessageId() {
        return getMessageId();
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean canText() {
        if (this.userInfo != null && !StringUtils.isEmpty(this.content)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1588040rJn
    public boolean enablePanel() {
        if (this.officialCommentConfig == null && !C2582709xW.LIZ(this.richDisplayText)) {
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

    @Override // com.bytedance.android.live.base.model.message.IRichTextMessage
    public InterfaceC2582409xT getSelfFakeRichContent() {
        if (this.isLocalInsertMsg) {
            return this.selfRichDisplayText;
        }
        return null;
    }

    public ImageModel getUserLabel() {
        PublicAreaCommon publicAreaCommon = this.publicAreaCommon;
        if (publicAreaCommon != null) {
            return publicAreaCommon.userLabel;
        }
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.IScreenMessage
    public boolean isOfficialDanmaku() {
        ScreenOfficialCommentConfig screenOfficialCommentConfig = this.officialCommentConfig;
        if (screenOfficialCommentConfig != null && screenOfficialCommentConfig.isOfficial()) {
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

    public ScreenMessage() {
        this.type = MessageType.SCREEN;
    }

    @Override // com.bytedance.android.live.base.model.message.IScreenMessage
    public void setApiSuccessTime(long j) {
        this.apiSuccessTime = j;
    }

    public void setBackground(ImageModel imageModel) {
        this.background = imageModel;
    }

    public void setCeremonyEffect(C2493509j8 c2493509j8) {
        this.ceremonyEffect = c2493509j8;
    }

    public void setChatId(long j) {
        this.chatId = j;
    }

    @Override // com.bytedance.android.live.base.model.data.ChatOperateData.IChatOperateHolder
    public void setChatOperateData(ChatOperateData chatOperateData) {
        this.chatOperateData = chatOperateData;
    }

    public void setChatType(int i) {
        this.chatType = i;
    }

    public void setContent(String str) {
        this.content = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IScreenMessage
    public void setDanmakuReceiveTime(long j) {
        this.danmakuReceiveTime = j;
    }

    @Override // X.AbstractC260320A1z, com.bytedance.android.live.base.model.message.IBaseInteractivityMessage
    public void setMessageIdentity(MessageIdentity messageIdentity) {
        this.messageIdentity = messageIdentity;
    }

    public void setPriority(int i) {
        this.priority = i;
    }

    public void setPublicAreaCommon(PublicAreaCommon publicAreaCommon) {
        this.publicAreaCommon = publicAreaCommon;
    }

    @Override // com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage
    public void setRenderSpan(Spannable spannable) {
        this.renderSpan = spannable;
    }

    @Override // com.bytedance.android.live.base.model.message.IScreenMessage
    public void setSelfAndMock(boolean z) {
        this.isSelfAndMock = z;
    }

    @Override // com.bytedance.android.live.base.model.message.IRichTextMessage
    public void setSelfFakeRichContent(InterfaceC2582409xT interfaceC2582409xT) {
        this.selfRichDisplayText = interfaceC2582409xT;
    }

    @Override // com.bytedance.android.live.base.model.message.IScreenMessage
    public void setStartSendTime(long j) {
        this.startSendTime = j;
    }

    public void setUserInfo(User user) {
        this.userInfo = user;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IScreenMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IScreenMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }

    @Override // X.InterfaceC1588040rJn
    public void setStatusInfo(C2582509xU c2582509xU) {
        if (this.mStatusInfo == null) {
            this.mStatusInfo = new C2582509xU();
        }
        if (c2582509xU != null) {
            C2582509xU c2582509xU2 = this.mStatusInfo;
            c2582509xU2.d = c2582509xU.d;
            c2582509xU2.c = c2582509xU.c;
        }
    }
}
