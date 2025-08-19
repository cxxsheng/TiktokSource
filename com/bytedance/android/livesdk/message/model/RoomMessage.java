package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.C918490Zts;
import X.InterfaceC21248217yn;
import X.InterfaceC2424709Vi;
import com.bytedance.android.live.base.model.message.IRoomMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import java.util.Objects;

@ProtoMessage("webcast.im.RoomMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class RoomMessage extends AbstractC2434109Yy implements FlexModel.Delegated<IRoomMessage>, IRoomMessage {

    @SerializedName("biz_scene")
    public String bizScene;

    @SerializedName("buried_point")
    public Map<String, String> buriedPoint;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;
    public final transient FlexModelDelegate<IRoomMessage> delegate = new FlexModelDelegate<>(IRoomMessage.class, this);

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public RoomMessageExtra extra;

    @SerializedName("forced_guarantee")
    public boolean forcedGuarantee;

    @SerializedName("public_area_common")
    public PublicAreaCommon publicAreaCommon;

    @SerializedName("roomMessageType")
    public int roomMessageType;

    @SerializedName("supprot_landscape")
    public boolean supprotLandscape;

    @SerializedName("system_top_msg")
    public boolean systemTopMsg;

    @Override // com.bytedance.android.live.base.model.message.IPinMessage
    public long getPinMessageShowArea() {
        return 2L;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomMessage
    public String getBizScene() {
        return this.bizScene;
    }

    @Override // com.bytedance.android.live.base.model.message.IPinMessage
    public Map<String, String> getBuriedPoint() {
        return this.buriedPoint;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomMessage
    public String getContent() {
        return this.content;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IRoomMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomMessage
    public boolean getForcedGuarantee() {
        return this.forcedGuarantee;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomMessage
    public InterfaceC2424709Vi getRoomMessageExtra() {
        return this.extra;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomMessage
    public int getRoomMessageType() {
        return this.roomMessageType;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomMessage
    public boolean getSupprotLandscape() {
        return this.supprotLandscape;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomMessage
    public boolean getSystemTopMsg() {
        return this.systemTopMsg;
    }

    public boolean isForcedGuarantee() {
        return this.forcedGuarantee;
    }

    public boolean isSystemTopMsg() {
        return this.systemTopMsg;
    }

    @Override // com.bytedance.android.live.base.model.message.IPinMessage
    public long getPinBaseMessageId() {
        return getMessageId();
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public IBaseUser getUserInMessage() {
        return getPinUser();
    }

    @Override // com.bytedance.android.live.base.model.message.IPinMessage
    public boolean canPin() {
        PublicAreaCommon publicAreaCommon = this.publicAreaCommon;
        if (publicAreaCommon != null && publicAreaCommon.canPin()) {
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

    @Override // com.bytedance.android.live.base.model.message.IPinMessage
    public User getPinUser() {
        return (User) ModelXCastToKt.toModel(this.baseMessage.user);
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomMessage
    public boolean isGiftTypeMessage() {
        return Objects.equals(this.bizScene, "send_gift");
    }

    public RoomMessage() {
        this.type = MessageType.ROOM;
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean canText() {
        if (StringUtils.isEmpty(this.content) && !supportDisplayText()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.base.model.message.IPinMessage
    public long getPinCommenterId() {
        IBaseUser iBaseUser;
        CommonMessageData commonMessageData = this.baseMessage;
        if (commonMessageData != null && (iBaseUser = commonMessageData.user) != null) {
            return C918490Zts.LJFF(iBaseUser.getIdString());
        }
        return 0L;
    }

    @Override // com.bytedance.android.livesdk.message.model.BaseLiveMessage, X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean supportDisplayText() {
        if (getBaseMessage() != null && getBaseMessage().supportDisplayText()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomMessage
    public void setBizScene(String str) {
        this.bizScene = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomMessage
    public void setContent(String str) {
        this.content = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomMessage
    public void setForcedGuarantee(boolean z) {
        this.forcedGuarantee = z;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomMessage
    public void setRoomMessageType(int i) {
        this.roomMessageType = i;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomMessage
    public void setSupprotLandscape(boolean z) {
        this.supprotLandscape = z;
    }

    @Override // com.bytedance.android.live.base.model.message.IRoomMessage
    public void setSystemTopMsg(boolean z) {
        this.systemTopMsg = z;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IRoomMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IRoomMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
