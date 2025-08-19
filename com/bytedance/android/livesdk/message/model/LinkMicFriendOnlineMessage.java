package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ILinkMicFriendOnlineMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.LinkMicFriendOnlineMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkMicFriendOnlineMessage extends BaseLiveMessage implements FlexModel.Delegated<ILinkMicFriendOnlineMessage>, ILinkMicFriendOnlineMessage {

    @SerializedName("friend")
    public User friend;

    @SerializedName("in_room")
    public boolean isInRoom;
    public transient FlexModelDelegate<ILinkMicFriendOnlineMessage> modelDefaultDelegate = new FlexModelDelegate<>(ILinkMicFriendOnlineMessage.class, this);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkMicFriendOnlineMessage> getDelegate() {
        return this.modelDefaultDelegate;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicFriendOnlineMessage
    public IBaseUser getFriend() {
        return this.friend;
    }

    @Override // com.bytedance.android.live.base.model.message.ILinkMicFriendOnlineMessage
    public boolean isIsInRoom() {
        return this.isInRoom;
    }

    public LinkMicFriendOnlineMessage() {
        this.type = MessageType.LINK_MIC_FRIEND_ONLINE_MESSAGE;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicFriendOnlineMessage>> R castTo(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicFriendOnlineMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castToOrNull(cls);
    }
}
