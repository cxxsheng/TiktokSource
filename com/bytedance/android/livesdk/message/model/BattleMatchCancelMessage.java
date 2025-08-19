package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.IBattleMatchCancelBridge;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.BattleMatchCancelMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class BattleMatchCancelMessage extends AbstractC2434109Yy implements FlexModel.Delegated<IBattleMatchCancelBridge>, IBattleMatchCancelBridge {
    public final transient FlexModelDelegate<IBattleMatchCancelBridge> delegate = new FlexModelDelegate<>(IBattleMatchCancelBridge.class, this);

    @SerializedName("from_open_id")
    public String fromOpenUserId;

    @SerializedName("from_user_id")
    public long fromUserId;

    @SerializedName("to_open_id")
    public String toOpenUserId;

    @SerializedName("to_user_id")
    public long toUserId;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IBattleMatchCancelBridge> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleMatchCancelBridge
    public String getFromOpenUserId() {
        return this.fromOpenUserId;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleMatchCancelBridge
    public long getFromUserId() {
        return this.fromUserId;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleMatchCancelBridge
    public String getToOpenUserId() {
        return this.toOpenUserId;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.IBattleMatchCancelBridge
    public long getToUserId() {
        return this.toUserId;
    }

    public BattleMatchCancelMessage() {
        this.type = MessageType.LINK_BATTLE_MATCH_CANCEL;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IBattleMatchCancelBridge>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IBattleMatchCancelBridge>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
