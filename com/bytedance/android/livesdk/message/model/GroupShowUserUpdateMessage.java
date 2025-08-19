package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.C266510APu;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.GroupShowUserUpdateMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class GroupShowUserUpdateMessage extends AbstractC2434109Yy implements FlexModel.Delegated<IGroupShowUserUpdateMessage>, IGroupShowUserUpdateMessage {
    public final transient FlexModelDelegate<IGroupShowUserUpdateMessage> delegate = new FlexModelDelegate<>(IGroupShowUserUpdateMessage.class, this);

    @SerializedName("info")
    public C266510APu info;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IGroupShowUserUpdateMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGroupShowUserUpdateMessage
    public C266510APu getInfo() {
        return this.info;
    }

    public GroupShowUserUpdateMessage() {
        this.type = MessageType.GROUP_SHOW_USER_UPDATE;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGroupShowUserUpdateMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGroupShowUserUpdateMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
