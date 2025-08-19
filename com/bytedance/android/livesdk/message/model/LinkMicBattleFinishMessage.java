package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;

@ProtoMessage("webcast.im.LinkMicBattleFinish")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkMicBattleFinishMessage extends AbstractC2434109Yy implements FlexModel.Delegated<ILinkMicBattleFinishMessageBridge>, ILinkMicBattleFinishMessageBridge {
    public static int BattleEndReason_NormalToMultiple = 12;
    public final transient FlexModelDelegate<ILinkMicBattleFinishMessageBridge> delegate = new FlexModelDelegate<>(ILinkMicBattleFinishMessageBridge.class, this);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkMicBattleFinishMessageBridge> getDelegate() {
        return this.delegate;
    }

    public LinkMicBattleFinishMessage() {
        this.type = MessageType.LINK_MIC_BATTLE_FINISH;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicBattleFinishMessageBridge>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkMicBattleFinishMessageBridge>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
