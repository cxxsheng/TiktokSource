package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.gson.ToStringSerializer;
import com.bytedance.android.live.profit.vote.IGiftVoteResult;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

@ProtoMessage("webcast.im.GiftVoteMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class GiftVoteMessage extends AbstractC2434109Yy implements FlexModel.Delegated<IGiftVoteMessage>, IGiftVoteMessage {
    public final transient FlexModelDelegate<IGiftVoteMessage> delegate = new FlexModelDelegate<>(IGiftVoteMessage.class, this);

    @SerializedName("current_time")
    public long mCurrentTime;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String mExtra;

    @SerializedName("finish_time")
    public long mFinishTime;

    @SerializedName("msg_type")
    public long mMsgType;

    @SerializedName("results")
    public List<IGiftVoteResult> mResults;

    @SerializedName("vote_id")
    @JsonAdapter(ToStringSerializer.class)
    public long mVoteId;

    @SerializedName("vote_type")
    public long mVoteType;

    @Override // com.bytedance.android.livesdk.message.model.IGiftVoteMessage
    public long getCurrentTime() {
        return this.mCurrentTime;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IGiftVoteMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftVoteMessage
    public String getExtra() {
        return this.mExtra;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftVoteMessage
    public long getFinishTime() {
        return this.mFinishTime;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftVoteMessage
    public long getMsgType() {
        return this.mMsgType;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftVoteMessage
    public long getVoteId() {
        return this.mVoteId;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftVoteMessage
    public long getVoteType() {
        return this.mVoteType;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftVoteMessage
    public List<IGiftVoteResult> getResults() {
        return KotlinTypeUtilsKt.LIZ(this.mResults);
    }

    public GiftVoteMessage() {
        this.type = MessageType.GIFT_VOTE_MESSAGE;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGiftVoteMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGiftVoteMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
