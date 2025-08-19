package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.LuckyBoxEndMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LuckyBoxEndMessage extends AbstractC2434109Yy implements FlexModel.Delegated<ILuckyBoxEndMessage>, ILuckyBoxEndMessage {

    @SerializedName("box_id")
    public long boxId;
    public final transient FlexModelDelegate<ILuckyBoxEndMessage> delegate = new FlexModelDelegate<>(ILuckyBoxEndMessage.class, this);

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxEndMessage
    public long getBoxId() {
        return this.boxId;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILuckyBoxEndMessage> getDelegate() {
        return this.delegate;
    }

    public LuckyBoxEndMessage() {
        setType(MessageType.LUCKY_BOX_END);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILuckyBoxEndMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILuckyBoxEndMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
