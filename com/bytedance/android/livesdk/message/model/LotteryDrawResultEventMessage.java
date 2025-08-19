package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

@ProtoMessage("webcast.im.LotteryDrawResultEventMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LotteryDrawResultEventMessage extends AbstractC2434109Yy implements FlexModel.Delegated<ILotteryDrawResultEventMessage>, ILotteryDrawResultEventMessage {
    public final transient FlexModelDelegate<ILotteryDrawResultEventMessage> delegate = new FlexModelDelegate<>(ILotteryDrawResultEventMessage.class, this);

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("lottery_id")
    public long lotteryId;

    @SerializedName("user_ids")
    public List<Long> userIds;

    @SerializedName("user_openids")
    public List<String> userOpenIds;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILotteryDrawResultEventMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryDrawResultEventMessage
    public String getExtra() {
        return this.extra;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryDrawResultEventMessage
    public long getLotteryId() {
        return this.lotteryId;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryDrawResultEventMessage
    public List<String> getUserIds() {
        return UserIdCompat.CC.userIds(this.userIds, this.userOpenIds);
    }

    public LotteryDrawResultEventMessage() {
        setType(MessageType.LOTTERY_DRAW_RESULT_EVENT);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILotteryDrawResultEventMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILotteryDrawResultEventMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
