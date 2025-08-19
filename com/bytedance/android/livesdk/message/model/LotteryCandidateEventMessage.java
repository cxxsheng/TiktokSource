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

@ProtoMessage("webcast.im.LotteryCandidateEventMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LotteryCandidateEventMessage extends AbstractC2434109Yy implements FlexModel.Delegated<ILotteryCandidateEventMessage>, ILotteryCandidateEventMessage {

    @SerializedName("user_openid")
    public String UserOpenid;
    public final transient FlexModelDelegate<ILotteryCandidateEventMessage> delegate = new FlexModelDelegate<>(ILotteryCandidateEventMessage.class, this);

    @SerializedName("participate_success")
    public boolean isParticipateSuccess;

    @SerializedName("lottery_id")
    public long lotteryId;

    @SerializedName("user_id")
    public long userId;

    @SerializedName("version")
    public long version;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILotteryCandidateEventMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryCandidateEventMessage
    public long getLotteryId() {
        return this.lotteryId;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryCandidateEventMessage
    public long getUserId() {
        return this.userId;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryCandidateEventMessage
    public long getVersion() {
        return this.version;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryCandidateEventMessage
    public boolean isParticipateSuccess() {
        return this.isParticipateSuccess;
    }

    public LotteryCandidateEventMessage() {
        setType(MessageType.LOTTERY_CANDIDATE_EVENT);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILotteryCandidateEventMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILotteryCandidateEventMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
