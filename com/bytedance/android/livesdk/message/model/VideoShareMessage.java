package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IChatMessage;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.IVideoShareMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;

@ProtoMessage("webcast.im.VideoShareMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class VideoShareMessage extends BaseLiveMessage implements FlexModel.Delegated<IVideoShareMessage>, IVideoShareMessage {

    @SerializedName("item_id")
    public long itemId;

    @SerializedName("item_id_str")
    public String itemIdStr;

    @SerializedName("item_type")
    public long itemType;

    @SerializedName("item_type_str")
    public String itemTypeStr;

    @SerializedName("public_area_common")
    public PublicAreaCommon publicAreaCommon;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("user")
    public User userInfo;
    public transient FlexModelDelegate<IVideoShareMessage> modelDefaultDelegate = new FlexModelDelegate<>(IVideoShareMessage.class, this);
    public boolean isPin = false;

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
    public IText getRichText() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage
    public String getChatContent() {
        return this.title;
    }

    @Override // com.bytedance.android.live.base.model.message.IChatMessage
    public User getChatUserInfo() {
        return this.userInfo;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IVideoShareMessage> getDelegate() {
        return this.modelDefaultDelegate;
    }

    @Override // com.bytedance.android.live.base.model.message.IVideoShareMessage
    public long getItemId() {
        return this.itemId;
    }

    @Override // com.bytedance.android.live.base.model.message.IVideoShareMessage
    public String getItemIdStr() {
        return this.itemIdStr;
    }

    @Override // com.bytedance.android.live.base.model.message.IVideoShareMessage
    public long getItemType() {
        return this.itemType;
    }

    @Override // com.bytedance.android.live.base.model.message.IVideoShareMessage
    public String getItemTypeStr() {
        return this.itemTypeStr;
    }

    @Override // com.bytedance.android.live.base.model.message.IVideoShareMessage
    public IPublicAreaCommon getPublicAreaCommon() {
        return this.publicAreaCommon;
    }

    @Override // com.bytedance.android.live.base.model.message.IVideoShareMessage
    public String getTitle() {
        return this.title;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public IBaseUser getUserInMessage() {
        return this.userInfo;
    }

    @Override // com.bytedance.android.live.base.model.message.IVideoShareMessage
    public IBaseUser getUserInfo() {
        return this.userInfo;
    }

    @Override // com.bytedance.android.live.base.model.message.IVideoShareMessage
    public boolean isPin() {
        return this.isPin;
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

    public VideoShareMessage() {
        MessageType messageType = MessageType.VIDEO_SHARE_MESSAGE;
        this.type = messageType;
        setMessageMethod(messageType.getWsMethod());
    }

    @Override // com.bytedance.android.live.base.model.message.IVideoShareMessage
    public void setItemId(long j) {
        this.itemId = j;
    }

    @Override // com.bytedance.android.live.base.model.message.IVideoShareMessage
    public void setItemIdStr(String str) {
        this.itemIdStr = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IVideoShareMessage
    public void setItemType(long j) {
        this.itemType = j;
    }

    @Override // com.bytedance.android.live.base.model.message.IVideoShareMessage
    public void setItemTypeStr(String str) {
        this.itemTypeStr = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IVideoShareMessage
    public void setPin(boolean z) {
        this.isPin = z;
    }

    @Override // com.bytedance.android.live.base.model.message.IVideoShareMessage
    public void setTitle(String str) {
        this.title = str;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IVideoShareMessage>> R castTo(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IVideoShareMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castToOrNull(cls);
    }

    @Override // com.bytedance.android.live.base.model.message.IVideoShareMessage
    public void setBaseUser(IBaseUser iBaseUser) {
        this.userInfo = (User) ModelXCastToKt.getFlexOriginInstance(iBaseUser);
    }
}
