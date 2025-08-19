package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicChannelKickOutMessageBridge;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.LinkMicOChannelKickOutMsg")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkMicOChannelKictOutMessage extends AbstractC2434109Yy implements FlexModel.Delegated<ILinkMicChannelKickOutMessageBridge>, ILinkMicChannelKickOutMessageBridge {
    public final transient FlexModelDelegate<ILinkMicChannelKickOutMessageBridge> delegate = new FlexModelDelegate<>(ILinkMicChannelKickOutMessageBridge.class, this);

    @SerializedName("toast_msg")
    public String mToastMsg;

    @SerializedName("kick_out_uid")
    public long userId;

    @SerializedName("kick_out_open_id")
    public String userOpenId;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkMicChannelKickOutMessageBridge> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicChannelKickOutMessageBridge, X.InterfaceC2472109fg
    public String getToastMsg() {
        return this.mToastMsg;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicChannelKickOutMessageBridge
    public String getUserId() {
        return UserIdCompat.CC.userId(Long.valueOf(this.userId), this.userOpenId);
    }

    public LinkMicOChannelKictOutMessage() {
        this.type = MessageType.LINK_OFFICIAL_KICK_OUT;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicChannelKickOutMessageBridge>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicChannelKickOutMessageBridge>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
