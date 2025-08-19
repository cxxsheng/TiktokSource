package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.ILinkIntercomInviteMessageBridge;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@ProtoMessage("webcast.im.IntercomInviteMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkIntercomInviteMessage extends AbstractC2434109Yy implements FlexModel.Delegated<ILinkIntercomInviteMessageBridge>, ILinkIntercomInviteMessageBridge {
    public final transient FlexModelDelegate<ILinkIntercomInviteMessageBridge> delegate = new FlexModelDelegate<>(ILinkIntercomInviteMessageBridge.class, this);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkIntercomInviteMessageBridge> getDelegate() {
        return this.delegate;
    }

    public LinkIntercomInviteMessage() {
        this.type = MessageType.INTER_COM_INVITE;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkIntercomInviteMessageBridge>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkIntercomInviteMessageBridge>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
