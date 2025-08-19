package com.bytedance.android.livesdk.message.model;

import X.AbstractC260320A1z;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.message.IAudioChatMessage;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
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
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.AudioChatMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class AudioChatMessage extends AbstractC260320A1z implements FlexModel.Delegated<IAudioChatMessage>, IAudioChatMessage, IPublicScreenMessage {

    @SerializedName("audio_duration")
    public long audioDuration;
    public String audioPath;

    @SerializedName("audio_url")
    public String audioUrl;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;
    public boolean isAnchorAsrResult;
    public transient String msgId;

    @SerializedName("public_area_common")
    public PublicAreaCommon publicAreaCommon;

    @SerializedName("rtf_content")
    public Text rtfContent;
    public final transient FlexModelDelegate<IAudioChatMessage> delegate = new FlexModelDelegate<>(IAudioChatMessage.class, this);

    @SerializedName("user")
    public User userInfo = null;
    public int sendStatus = 0;
    public int readStatus = 0;

    @Override // X.AbstractC1602990rhu, com.ss.ugc.live.sdk.message.data.IMessage
    public void setMessageMethod(String str) {
    }

    @Override // X.AbstractC1602990rhu, com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public void setWRDSSubKey(String str) {
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public long getAudioDuration() {
        return this.audioDuration;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public String getAudioPath() {
        return this.audioPath;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public String getAudioUrl() {
        return this.audioUrl;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public String getChatContent() {
        return this.content;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public String getContent() {
        return this.content;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IAudioChatMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public String getMsgId() {
        return this.msgId;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public int getReadStatus() {
        return this.readStatus;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public IText getRtfContent() {
        return this.rtfContent;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public int getSendStatus() {
        return this.sendStatus;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public IBaseUser getUserInMessage() {
        return this.userInfo;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public User getUserInfo() {
        return this.userInfo;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public boolean isAnchorAsrResult() {
        return this.isAnchorAsrResult;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public PublicAreaCommon getOrInitPublicAreaCommon() {
        if (this.publicAreaCommon == null) {
            this.publicAreaCommon = new PublicAreaCommon();
        }
        return this.publicAreaCommon;
    }

    public AudioChatMessage() {
        this.type = MessageType.AUDIO_CHAT;
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean canText() {
        if (this.userInfo != null) {
            if (!StringUtils.isEmpty(this.audioPath) || !StringUtils.isEmpty(this.audioUrl)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public void setAudioDuration(long j) {
        this.audioDuration = j;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public void setAudioPath(String str) {
        this.audioPath = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public void setAudioUrl(String str) {
        this.audioUrl = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public void setContent(String str) {
        this.content = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public void setMsgId(String str) {
        this.msgId = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public void setReadStatus(int i) {
        this.readStatus = i;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public void setSendStatus(int i) {
        this.sendStatus = i;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IAudioChatMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IAudioChatMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public void isAnchorAsrResult(boolean z) {
        this.isAnchorAsrResult = z;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public void setRtfContent(IText iText) {
        this.rtfContent = (Text) ModelUtilsKt.LIZ(Text.class, iText);
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public void setUserInfo(IBaseUser iBaseUser) {
        this.userInfo = (User) ModelUtilsKt.LIZ(User.class, iBaseUser);
    }
}
