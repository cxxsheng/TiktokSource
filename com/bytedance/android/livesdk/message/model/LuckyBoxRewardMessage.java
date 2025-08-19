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
import java.util.Collections;
import java.util.List;

@ProtoMessage("webcast.im.LuckyBoxRewardMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LuckyBoxRewardMessage extends AbstractC2434109Yy implements FlexModel.Delegated<ILuckyBoxRewardMessage>, ILuckyBoxRewardMessage {

    @SerializedName("box_id")
    public long boxId;

    @SerializedName("box_id_str")
    public String boxIdStr;
    public final transient FlexModelDelegate<ILuckyBoxRewardMessage> delegate = new FlexModelDelegate<>(ILuckyBoxRewardMessage.class, this);

    @SerializedName("related_item_id")
    public String relatedItemId;

    @SerializedName("reward_message_type")
    public long rewardMessageType;

    @SerializedName("rewarded_user_id")
    public List<String> rewardUserId;

    @SerializedName("rewarded_user_openid")
    public List<String> rewardUserOpenId;

    @SerializedName("rewarded_detail")
    public List<String> rewardedDetail;

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxRewardMessage
    public long getBoxId() {
        return this.boxId;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxRewardMessage
    public String getBoxIdStr() {
        return this.boxIdStr;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILuckyBoxRewardMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxRewardMessage
    public String getRelatedItemId() {
        return this.relatedItemId;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxRewardMessage
    public long getRewardMessageType() {
        return this.rewardMessageType;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxRewardMessage
    public List<String> getRewardUserId() {
        List<String> list = this.rewardUserId;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxRewardMessage
    public List<String> getRewardedDetail() {
        List<String> list = this.rewardedDetail;
        if (list == null) {
            return Collections.emptyList();
        }
        return list;
    }

    public LuckyBoxRewardMessage() {
        setType(MessageType.LUCKY_BOX_REWARD_MESSAGE);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILuckyBoxRewardMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILuckyBoxRewardMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
