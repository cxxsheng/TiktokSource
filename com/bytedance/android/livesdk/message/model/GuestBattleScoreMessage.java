package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IGuestBattleScoreMessage;
import com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.GuestBattleScoreMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class GuestBattleScoreMessage extends BaseLiveMessage implements FlexModel.Delegated<IGuestBattleScoreMessage>, IGuestBattleScoreMessage {

    @SerializedName("battle_info")
    public GuestBattleInfo battleInfo;

    @SerializedName("crown_upgrade")
    public boolean crownUpgrade;
    public transient FlexModelDelegate<IGuestBattleScoreMessage> modelDefaultDelegate = new FlexModelDelegate<>(IGuestBattleScoreMessage.class, this);

    @Override // com.bytedance.android.live.base.model.message.IGuestBattleScoreMessage
    public boolean crownUpgrade() {
        return this.crownUpgrade;
    }

    @Override // com.bytedance.android.live.base.model.message.IGuestBattleScoreMessage
    public IGuestBattleInfo getBattleInfo() {
        return this.battleInfo;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IGuestBattleScoreMessage> getDelegate() {
        return this.modelDefaultDelegate;
    }

    @Override // com.bytedance.android.live.base.model.message.IGuestBattleScoreMessage
    public boolean isCrownUpgrade() {
        return this.crownUpgrade;
    }

    public GuestBattleScoreMessage() {
        this.type = MessageType.LINK_GUEST_BATTLE_SCORE_MESSAGE;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuestBattleScoreMessage{battleInfo=");
        sb.append(this.battleInfo);
        sb.append(", crownUpgrade=");
        sb.append(this.crownUpgrade);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGuestBattleScoreMessage>> R castTo(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGuestBattleScoreMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castToOrNull(cls);
    }
}
