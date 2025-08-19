package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleRejectMessageBridge;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.BattleRejectMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkMicBattleRejectMessage extends AbstractC2434109Yy implements FlexModel.Delegated<ILinkMicBattleRejectMessageBridge>, ILinkMicBattleRejectMessageBridge {

    @SerializedName("battle_id")
    public long battleId;

    @SerializedName("channel_id")
    public long channelId;
    public transient FlexModelDelegate<ILinkMicBattleRejectMessageBridge> delegate = new FlexModelDelegate<>(ILinkMicBattleRejectMessageBridge.class, this);

    @SerializedName("invite_type")
    public int inviteType;

    @SerializedName("multiple_again_prompts")
    public String prompt;

    @SerializedName("reject_open_uid")
    public String rejectOpenUid;

    @SerializedName("reject_uid")
    public String rejectUid;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkMicBattleRejectMessageBridge> getDelegate() {
        return this.delegate;
    }

    public LinkMicBattleRejectMessage() {
        this.type = MessageType.LINK_MIC_BATTLE_REJECT;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicBattleRejectMessageBridge>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicBattleRejectMessageBridge>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
