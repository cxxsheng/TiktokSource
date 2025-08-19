package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.LinkMicOChannelNotifyMsg")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkMicOfficialChannelNotifyMessage extends BaseLiveMessage implements FlexModel.Delegated<ILinkMicOfficialChannelNotifyMessage>, ILinkMicOfficialChannelNotifyMessage {

    @SerializedName("toast_msg")
    public String mToastMsg;

    @SerializedName("type")
    public int mType;
    public transient FlexModelDelegate<ILinkMicOfficialChannelNotifyMessage> modelDefaultDelegate = new FlexModelDelegate<>(ILinkMicOfficialChannelNotifyMessage.class, this);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkMicOfficialChannelNotifyMessage> getDelegate() {
        return this.modelDefaultDelegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicOfficialChannelNotifyMessage
    public String getMToastMsg() {
        return this.mToastMsg;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicOfficialChannelNotifyMessage
    public int getMType() {
        return this.mType;
    }

    public LinkMicOfficialChannelNotifyMessage() {
        this.type = MessageType.LINKMIC_CHANNEL_NOTIFY;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicOfficialChannelNotifyMessage>> R castTo(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicOfficialChannelNotifyMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castToOrNull(cls);
    }
}
