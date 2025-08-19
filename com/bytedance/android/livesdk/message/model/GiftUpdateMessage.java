package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.gift.model.IGiftSortStrategy;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

@ProtoMessage("webcast.im.GiftUpdateMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class GiftUpdateMessage extends AbstractC2434109Yy implements FlexModel.Delegated<IGiftUpdateMessage>, IGiftUpdateMessage {

    @SerializedName("gift_sort_strategy")
    public IGiftSortStrategy giftSortStrategy;

    @SerializedName("update_type")
    public int updateType;
    public final transient FlexModelDelegate<IGiftUpdateMessage> delegate = new FlexModelDelegate<>(IGiftUpdateMessage.class, this);

    @SerializedName("update_gift_ids")
    public List<Long> updateGiftIds = new ArrayList();

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IGiftUpdateMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftUpdateMessage
    public IGiftSortStrategy getGiftSortStrategy() {
        return this.giftSortStrategy;
    }

    public List<Long> getUpdateGiftIds() {
        return this.updateGiftIds;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftUpdateMessage
    public int getUpdateType() {
        return this.updateType;
    }

    public GiftUpdateMessage() {
        this.type = MessageType.GIFT_UPDATE;
    }

    @SerializedName("update_type")
    public void setUpdateType(int i) {
        this.updateType = i;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGiftUpdateMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGiftUpdateMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
