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
import com.xiaomi.mipush.sdk.PushMessageHelper;

@ProtoMessage("webcast.im.GiftSortMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class GiftSortMessage extends AbstractC2434109Yy implements FlexModel.Delegated<IGiftSortMessage>, IGiftSortMessage {
    public final transient FlexModelDelegate<IGiftSortMessage> delegate = new FlexModelDelegate<>(IGiftSortMessage.class, this);

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public long mMsgType;

    @SerializedName("min_consume_level")
    public long minConsumeLevel;

    @SerializedName("scene_insert_strategy")
    public IGiftSortStrategy sceneInsertStrategy;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IGiftSortMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftSortMessage
    public long getMinConsumeLevel() {
        return this.minConsumeLevel;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftSortMessage
    public long getMsgType() {
        return this.mMsgType;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftSortMessage
    public IGiftSortStrategy getSceneInsertStrategy() {
        return this.sceneInsertStrategy;
    }

    public GiftSortMessage() {
        this.type = MessageType.GIFT_SORT;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftSortMessage
    public void setMinConsumeLevel(long j) {
        this.minConsumeLevel = j;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftSortMessage
    public void setSceneInsertStrategy(IGiftSortStrategy iGiftSortStrategy) {
        this.sceneInsertStrategy = iGiftSortStrategy;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGiftSortMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGiftSortMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
