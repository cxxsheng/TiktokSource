package com.bytedance.android.livesdk.message.model;

import X.AbstractC260320A1z;
import X.C2582509xU;
import X.C2582709xW;
import X.InterfaceC1588040rJn;
import X.InterfaceC21248217yn;
import X.InterfaceC2582409xT;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.data.ChatOperateData;
import com.bytedance.android.live.base.model.message.IChatMessage;
import com.bytedance.android.live.base.model.message.ICommonChatMessage;
import com.bytedance.android.live.base.model.message.ILandscapeAreaCommonIm;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.LandscapeAreaCommonIm;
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
import java.util.List;
import java.util.Map;

@ProtoMessage("webcast.im.ChatMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class ChatMessage extends AbstractC260320A1z implements FlexModel.Delegated<ICommonChatMessage>, ICommonChatMessage, ChatOperateData.IChatOperateHolder, InterfaceC1588040rJn {

    @SerializedName("agree_msg_id")
    public long agreeMsgId;

    @SerializedName("background_image_v2")
    public ImageModel background;

    @IgnoreProtoFieldCheck
    @SerializedName("chat_id")
    public long chatId;

    @SerializedName("chat_by")
    public long chatSource;

    @SerializedName("chat_tags")
    public List<Integer> chatTags;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("event_time")
    public long eventTime;

    @SerializedName("from_intercom")
    public boolean fromIntercom;

    @SerializedName("gift_image")
    public ImageModel giftImage;

    @SerializedName("individual_chat_priority")
    public int individualChatPriority;

    @SerializedName("intercom_hide_user_card")
    public boolean intercomHideUserCard;
    public boolean isSelfSendFake;

    @SerializedName("landscape_area_common")
    public LandscapeAreaCommonIm landscapeAreaCommon;
    public transient String msgId;

    @SerializedName("priority_level")
    public int priorityLevel;

    @SerializedName("public_area_common")
    public PublicAreaCommon publicAreaCommon;

    @SerializedName("rtf_content_v2")
    public Text richDisplayText;
    public transient InterfaceC2582409xT selfRichDisplayText;

    @SerializedName("send_review")
    public boolean sendReview;
    public C2582509xU status;

    @SerializedName("user")
    public User userInfo;

    @SerializedName("visible_to_sender")
    public boolean visibleToSender;
    public final transient FlexModelDelegate<ICommonChatMessage> delegate = new FlexModelDelegate<>(ICommonChatMessage.class, this);

    @SerializedName("full_screen_text_color")
    public String fullScreenTextColor = "#FF0000";
    public transient ChatOperateData chatOperateData = new ChatOperateData();
    public long httpSuccessTimestamps = 0;
    public long startSendTime = 0;
    public boolean isSelfClickSend = false;
    public long danmakuReceiveTime = 0;
    public boolean isFirstFetchShowMessage = false;
    public float selfImageScale = 1.0f;

    @Override // com.bytedance.android.live.base.model.message.IPinMessage
    public boolean canPin() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IPinMessage
    public long getPinCommenterId() {
        return 0L;
    }

    @Override // X.InterfaceC1588040rJn
    public boolean isSecretChat() {
        return false;
    }

    @Override // X.AbstractC1602990rhu, com.ss.ugc.live.sdk.message.data.IMessage
    public void setMessageMethod(String str) {
    }

    @Override // X.AbstractC1602990rhu, com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public void setWRDSSubKey(String str) {
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public long getAgreeMsgId() {
        return this.agreeMsgId;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public ImageModel getBackground() {
        return this.background;
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage
    public String getChatContent() {
        return this.content;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public long getChatId() {
        return this.chatId;
    }

    @Override // com.bytedance.android.live.base.model.data.ChatOperateData.IChatOperateHolder
    public ChatOperateData getChatOperateData() {
        return this.chatOperateData;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public long getChatSource() {
        return this.chatSource;
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage
    public User getChatUserInfo() {
        return this.userInfo;
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage
    public PublicAreaCommon getCommonArea() {
        return this.publicAreaCommon;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public String getContent() {
        return this.content;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public long getDanmakuReceiveTime() {
        return this.danmakuReceiveTime;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ICommonChatMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public long getEventTime() {
        return this.eventTime;
    }

    public String getFullScreenTextColor() {
        return this.fullScreenTextColor;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public IImageModel getGiftImage() {
        return this.giftImage;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public long getHttpSuccessTimestamps() {
        return this.httpSuccessTimestamps;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public LandscapeAreaCommonIm getLandscapeAreaCommon() {
        return this.landscapeAreaCommon;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public String getMsgId() {
        return this.msgId;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public int getPriorityLevel() {
        return this.priorityLevel;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public Text getRichDisplayText() {
        return this.richDisplayText;
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage
    public Text getRichText() {
        return this.richDisplayText;
    }

    @Override // X.InterfaceC1588040rJn
    public C2582509xU getStatusInfo() {
        return this.status;
    }

    @Override // X.InterfaceC1588040rJn
    public IBaseUser getUser() {
        return this.userInfo;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public User getUserInfo() {
        return this.userInfo;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public int individualChatPriority() {
        return this.individualChatPriority;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public boolean intercomHideUserCard() {
        return this.intercomHideUserCard;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public boolean isFirstFetchShowMessage() {
        return this.isFirstFetchShowMessage;
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean isFromOtherIntercomRoom() {
        return this.fromIntercom;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public boolean isSelfClickSend() {
        return this.isSelfClickSend;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public boolean isSelfSendFake() {
        return this.isSelfSendFake;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public boolean isSendReview() {
        return this.sendReview;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public boolean isVisibleToSender() {
        return this.visibleToSender;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public long startSendTime() {
        return this.startSendTime;
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage, com.bytedance.android.live.base.model.message.IPinMessage
    public Map<String, String> getBuriedPoint() {
        return IChatMessage.CC.$default$getBuriedPoint(this);
    }

    @Override // com.bytedance.android.live.base.model.message.IPinMessage
    public long getPinBaseMessageId() {
        return getMessageId();
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage, com.bytedance.android.live.base.model.message.IPinMessage
    public long getPinMessageShowArea() {
        return IChatMessage.CC.$default$getPinMessageShowArea(this);
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage, com.bytedance.android.live.base.model.message.IPinMessage
    public IBaseUser getPinUser() {
        return getChatUserInfo();
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public IBaseUser getUserInMessage() {
        return getUserInfo();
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
        return !C2582709xW.LIZ(this.richDisplayText);
    }

    public int getIndividualChatPriority() {
        PublicAreaCommon publicAreaCommon = this.publicAreaCommon;
        if (publicAreaCommon != null) {
            return publicAreaCommon.individualPriority;
        }
        return 0;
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
        if (this.isSelfSendFake) {
            return this.selfRichDisplayText;
        }
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public ImageModel getUserLabel() {
        PublicAreaCommon publicAreaCommon = this.publicAreaCommon;
        if (publicAreaCommon != null) {
            return publicAreaCommon.userLabel;
        }
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public boolean isHighPriority() {
        if (getIndividualChatPriority() == 80) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public boolean isLowPriority() {
        if (getIndividualChatPriority() == 30) {
            return true;
        }
        return false;
    }

    public boolean isMidPriority() {
        if (!isHighPriority() && !isLowPriority()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public boolean isHotChat() {
        List<Integer> list = this.chatTags;
        if (list != null && list.contains(1)) {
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

    public ChatMessage() {
        MessageType messageType = MessageType.CHAT;
        this.type = messageType;
        setMessageMethod(messageType.getWsMethod());
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public void setChatId(long j) {
        this.chatId = j;
    }

    @Override // com.bytedance.android.live.base.model.data.ChatOperateData.IChatOperateHolder
    public void setChatOperateData(ChatOperateData chatOperateData) {
        this.chatOperateData = chatOperateData;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public void setContent(String str) {
        this.content = str;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public void setDanmakuReceiveTime(long j) {
        this.danmakuReceiveTime = j;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public void setFirstFetchShowMessage(boolean z) {
        this.isFirstFetchShowMessage = z;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public void setFullScreenTextColor(String str) {
        this.fullScreenTextColor = str;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public void setHttpSuccessTimestamps(long j) {
        this.httpSuccessTimestamps = j;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public void setMsgId(String str) {
        this.msgId = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IRichTextMessage
    public void setSelfFakeRichContent(InterfaceC2582409xT interfaceC2582409xT) {
        this.selfRichDisplayText = interfaceC2582409xT;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public void setSelfSendFake(boolean z) {
        this.isSelfSendFake = z;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public void setStartSendTime(long j) {
        this.startSendTime = j;
    }

    public void setVisibleToSender(boolean z) {
        this.visibleToSender = z;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ICommonChatMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ICommonChatMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public void isSelfClickSend(boolean z) {
        this.isSelfClickSend = z;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public void setBackground(IImageModel iImageModel) {
        this.background = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iImageModel);
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public void setGiftImage(IImageModel iImageModel) {
        this.giftImage = (ImageModel) ModelUtilsKt.LIZ(ImageModel.class, iImageModel);
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public void setLandscapeAreaCommon(ILandscapeAreaCommonIm iLandscapeAreaCommonIm) {
        this.landscapeAreaCommon = (LandscapeAreaCommonIm) ModelUtilsKt.LIZ(LandscapeAreaCommonIm.class, iLandscapeAreaCommonIm);
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public void setPublicAreaCommon(IPublicAreaCommon iPublicAreaCommon) {
        this.publicAreaCommon = (PublicAreaCommon) ModelUtilsKt.LIZ(PublicAreaCommon.class, iPublicAreaCommon);
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public void setRichDisplayText(IText iText) {
        this.richDisplayText = (Text) ModelUtilsKt.LIZ(Text.class, iText);
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonChatMessage
    public void setUserInfo(IBaseUser iBaseUser) {
        this.userInfo = (User) ModelUtilsKt.LIZ(User.class, iBaseUser);
    }

    @Override // X.InterfaceC1588040rJn
    public void setStatusInfo(C2582509xU c2582509xU) {
        if (this.status == null) {
            this.status = new C2582509xU();
        }
        if (c2582509xU != null) {
            C2582509xU c2582509xU2 = this.status;
            c2582509xU2.d = c2582509xU.d;
            c2582509xU2.c = c2582509xU.c;
        }
    }
}
