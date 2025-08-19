package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ILinkMicPositionMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.PushMessageHelper;

@ProtoMessage("webcast.im.LinkMicPositionMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkMicPositionMessage extends BaseLiveMessage implements FlexModel.Delegated<ILinkMicPositionMessage>, ILinkMicPositionMessage {

    @SerializedName("list_change_content")
    public LinkMicPositionListChangeContent listChangeContent;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public int messageType;
    public transient FlexModelDelegate<ILinkMicPositionMessage> modelDefaultDelegate = new FlexModelDelegate<>(ILinkMicPositionMessage.class, this);

    @SerializedName("verify_content")
    public LinkMicPositionVerifyContent verifyContent;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkMicPositionMessage> getDelegate() {
        return this.modelDefaultDelegate;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicPositionMessage
    public LinkMicPositionListChangeContent getListChangeContent() {
        return this.listChangeContent;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicPositionMessage
    public int getMessageTypeInt() {
        return this.messageType;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicPositionMessage
    public LinkMicPositionVerifyContent getVerifyContent() {
        return this.verifyContent;
    }

    public LinkMicPositionMessage() {
        this.type = MessageType.LINK_MIC_POSITION;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicPositionMessage>> R castTo(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicPositionMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castToOrNull(cls);
    }
}
