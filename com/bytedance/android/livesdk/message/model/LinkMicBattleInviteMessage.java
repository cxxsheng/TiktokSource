package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleInviteMessageBridge;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.BattleInviteMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkMicBattleInviteMessage extends AbstractC2434109Yy implements FlexModel.Delegated<ILinkMicBattleInviteMessageBridge>, ILinkMicBattleInviteMessageBridge {

    @SerializedName("battle_id")
    public long battleId;

    @SerializedName("channel_id")
    public long channelId;
    public final transient FlexModelDelegate<ILinkMicBattleInviteMessageBridge> delegate = new FlexModelDelegate<>(ILinkMicBattleInviteMessageBridge.class, this);

    @SerializedName("invite_open_uid")
    public String inviteOpenUid;

    @SerializedName("invite_type")
    public int inviteType;

    @SerializedName("invite_uid")
    public String inviteUid;

    @SerializedName("multiple_again_prompts")
    public String prompts;

    @SerializedName("sign_extra")
    public String signExtra;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkMicBattleInviteMessageBridge> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleInviteMessageBridge
    public String get_inviteUid() {
        return UserIdCompat.CC.userId(this.inviteUid, this.inviteOpenUid);
    }

    public LinkMicBattleInviteMessage() {
        this.type = MessageType.LINK_MIC_BATTLE_INVITE;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicBattleInviteMessageBridge>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicBattleInviteMessageBridge>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
