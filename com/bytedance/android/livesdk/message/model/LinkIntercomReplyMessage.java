package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdk.link.model.bridge.ILinkIntercomReplyMessageBridge;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.IntercomReplyMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkIntercomReplyMessage extends BaseLiveMessage implements FlexModel.Delegated<ILinkIntercomReplyMessageBridge>, ILinkIntercomReplyMessageBridge {
    public final transient FlexModelDelegate<ILinkIntercomReplyMessageBridge> delegate = new FlexModelDelegate<>(ILinkIntercomReplyMessageBridge.class, this);

    @SerializedName("reply_status")
    public int mReplyStatus;

    @SerializedName("toast")
    public String mToast;

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkIntercomReplyMessageBridge
    public long getReplyStatus() {
        return this.mReplyStatus;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkIntercomReplyMessageBridge> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkIntercomReplyMessageBridge
    public String getToast() {
        return this.mToast;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkIntercomReplyMessageBridge, X.InterfaceC1638720sdX
    public ICommonMessageData getCommonData() {
        return getBaseMessage();
    }

    public LinkIntercomReplyMessage() {
        this.type = MessageType.INTER_COM_INVITE;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkIntercomReplyMessageBridge
    public void setCommonData(ICommonMessageData iCommonMessageData) {
        setBaseMessage(iCommonMessageData);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkIntercomReplyMessageBridge>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkIntercomReplyMessageBridge>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
