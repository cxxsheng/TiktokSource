package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@ProtoMessage("webcast.im.LinkMicHostModifyMsg")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkMicHostModifyMessage extends BaseLiveMessage implements FlexModel.Delegated<ILinkMicHostModifyMessage>, ILinkMicHostModifyMessage {

    @SerializedName("host_open_ids")
    public List<String> hostOpenIds;
    public transient FlexModelDelegate<ILinkMicHostModifyMessage> modelDefaultDelegate = new FlexModelDelegate<>(ILinkMicHostModifyMessage.class, this);

    @SerializedName("host_uids")
    public List<Long> userId;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkMicHostModifyMessage> getDelegate() {
        return this.modelDefaultDelegate;
    }

    public List<Long> getUserId() {
        return this.userId;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkMicHostModifyMessage
    public List<String> getUserIdString() {
        return UserIdCompat.CC.userIds(this.userId, this.hostOpenIds);
    }

    public LinkMicHostModifyMessage() {
        this.type = MessageType.LINKMIC_HOST_MODIFY;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicHostModifyMessage>> R castTo(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicHostModifyMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castToOrNull(cls);
    }
}
