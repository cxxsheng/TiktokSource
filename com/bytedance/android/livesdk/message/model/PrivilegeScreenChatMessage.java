package com.bytedance.android.livesdk.message.model;

import X.AbstractC260320A1z;
import X.C2582509xU;
import X.C2582709xW;
import X.InterfaceC1588040rJn;
import X.InterfaceC21248217yn;
import X.InterfaceC2582409xT;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.data.ChatOperateData;
import com.bytedance.android.live.base.model.message.IChatMessage;
import com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage;
import com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage;
import com.bytedance.android.live.base.model.message.IRichTextMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

@ProtoMessage("webcast.im.PrivilegeScreenChatMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class PrivilegeScreenChatMessage extends AbstractC260320A1z implements FlexModel.Delegated<IPrivilegeScreenChatMessage>, IPrivilegeScreenChatMessage, IRichTextMessage, IDanmakuRichTextMessage, ChatOperateData.IChatOperateHolder, InterfaceC1588040rJn {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;
    public C2582509xU mStatusInfo;

    @SerializedName("public_area_common")
    public PublicAreaCommon publicAreaCommon;

    @SerializedName("rtf_content_v2")
    public Text richDisplayText;

    @SerializedName("activity_danmu_background")
    public int skin;

    @SerializedName("style")
    public long style;

    @SerializedName("user")
    public User user;
    public final transient FlexModelDelegate<IPrivilegeScreenChatMessage> delegate = new FlexModelDelegate<>(IPrivilegeScreenChatMessage.class, this);
    public Spannable renderSpan = null;
    public InterfaceC2582409xT selfRichDisplayText = null;
    public transient ChatOperateData chatOperateData = new ChatOperateData();
    public float selfImageScale = 1.0f;
    public Drawable badgeDrawable = null;
    public int badgeHeight = 0;
    public int badgeWidth = 0;
    public long danmakuReceiveTime = 0;
    public long apiSuccessTime = 0;
    public long startSendTime = 0;
    public boolean isSelfAndMock = false;

    @Override // com.bytedance.android.live.base.model.message.IPinMessage
    public boolean canPin() {
        return false;
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean canText() {
        return true;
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

    @Override // com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage
    public long getApiSuccessTime() {
        return this.apiSuccessTime;
    }

    @Override // com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage
    public Drawable getBadgeDrawable() {
        return this.badgeDrawable;
    }

    @Override // com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage
    public int getBadgeHeight() {
        return this.badgeHeight;
    }

    @Override // com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage
    public int getBadgeWidth() {
        return this.badgeWidth;
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage
    public String getChatContent() {
        return this.content;
    }

    @Override // com.bytedance.android.live.base.model.data.ChatOperateData.IChatOperateHolder
    public ChatOperateData getChatOperateData() {
        return this.chatOperateData;
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage
    public User getChatUserInfo() {
        return this.user;
    }

    @Override // com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage
    public String getContent() {
        return this.content;
    }

    @Override // com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage
    public long getDanmakuReceiveTime() {
        return this.danmakuReceiveTime;
    }

    @Override // com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage
    public String getDefaultContent() {
        return this.content;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IPrivilegeScreenChatMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage, com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage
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

    @Override // com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage
    public int getSkin() {
        return this.skin;
    }

    @Override // com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage
    public long getStartSendTime() {
        return this.startSendTime;
    }

    @Override // X.InterfaceC1588040rJn
    public C2582509xU getStatusInfo() {
        return this.mStatusInfo;
    }

    @Override // com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage
    public long getStyle() {
        return this.style;
    }

    @Override // com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage, X.InterfaceC1588040rJn
    public IBaseUser getUser() {
        return this.user;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public IBaseUser getUserInMessage() {
        return this.user;
    }

    @Override // com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage
    public boolean isLocalInsertMsg() {
        return this.isLocalInsertMsg;
    }

    @Override // com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage
    public boolean isSelfAndMock() {
        return this.isSelfAndMock;
    }

    @Override // com.bytedance.android.live.base.model.message.IPinMessage
    public long getPinBaseMessageId() {
        return getMessageId();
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

    @Override // X.InterfaceC1588040rJn
    public boolean enablePanel() {
        InterfaceC2582409xT interfaceC2582409xT;
        if (C2582709xW.LIZ(this.richDisplayText) || ((interfaceC2582409xT = this.selfRichDisplayText) != null && interfaceC2582409xT.LIZ())) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.message.model.BaseLiveMessage, X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean supportDisplayText() {
        if (getBaseMessage() != null && getBaseMessage().supportDisplayText()) {
            return true;
        }
        return false;
    }

    public PrivilegeScreenChatMessage() {
        this.type = MessageType.PRIVILEGE_BARRAGE;
    }

    @Override // com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage
    public void setApiSuccessTime(long j) {
        this.apiSuccessTime = j;
    }

    @Override // com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage
    public void setBadgeDrawable(Drawable drawable) {
        this.badgeDrawable = drawable;
    }

    @Override // com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage
    public void setBadgeHeight(int i) {
        this.badgeHeight = i;
    }

    @Override // com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage
    public void setBadgeWidth(int i) {
        this.badgeWidth = i;
    }

    @Override // com.bytedance.android.live.base.model.data.ChatOperateData.IChatOperateHolder
    public void setChatOperateData(ChatOperateData chatOperateData) {
        this.chatOperateData = chatOperateData;
    }

    @Override // com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage
    public void setContent(String str) {
        this.content = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage
    public void setDanmakuReceiveTime(long j) {
        this.danmakuReceiveTime = j;
    }

    @Override // com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage
    public void setRenderSpan(Spannable spannable) {
        this.renderSpan = spannable;
    }

    @Override // com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage
    public void setSelfAndMock(boolean z) {
        this.isSelfAndMock = z;
    }

    @Override // com.bytedance.android.live.base.model.message.IRichTextMessage
    public void setSelfFakeRichContent(InterfaceC2582409xT interfaceC2582409xT) {
        this.selfRichDisplayText = interfaceC2582409xT;
    }

    @Override // com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage
    public void setSkin(int i) {
        this.skin = i;
    }

    @Override // com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage
    public void setStartSendTime(long j) {
        this.startSendTime = j;
    }

    @Override // com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage
    public void setStyle(long j) {
        this.style = j;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IPrivilegeScreenChatMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IPrivilegeScreenChatMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }

    @Override // com.bytedance.android.live.base.model.message.IPrivilegeScreenChatMessage
    public void setUser(IBaseUser iBaseUser) {
        this.user = (User) ModelUtilsKt.LIZ(User.class, iBaseUser);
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
