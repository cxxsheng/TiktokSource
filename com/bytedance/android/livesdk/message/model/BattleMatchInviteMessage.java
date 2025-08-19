package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.link.model.bridge.IBattleMatchInviteBridge;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.BattleMatchInviteMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class BattleMatchInviteMessage extends AbstractC2434109Yy implements FlexModel.Delegated<IBattleMatchInviteBridge>, IBattleMatchInviteBridge {
    public final transient FlexModelDelegate<IBattleMatchInviteBridge> delegate = new FlexModelDelegate<>(IBattleMatchInviteBridge.class, this);

    @SerializedName("from_open_id")
    public String fromOpenUid;

    @SerializedName("from_user_id")
    public long fromUid;

    @SerializedName("to_open_id")
    public String toOpenUid;

    @SerializedName("to_user_id")
    public long toUid;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IBattleMatchInviteBridge> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleMatchInviteBridge
    public String get_fromUid() {
        return UserIdCompat.CC.userId(Long.valueOf(this.fromUid), this.fromOpenUid);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleMatchInviteBridge
    public String get_toUid() {
        return UserIdCompat.CC.userId(Long.valueOf(this.toUid), this.toOpenUid);
    }

    public BattleMatchInviteMessage() {
        this.type = MessageType.LINK_BATTLE_MATCH_INVITE;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IBattleMatchInviteBridge>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IBattleMatchInviteBridge>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
