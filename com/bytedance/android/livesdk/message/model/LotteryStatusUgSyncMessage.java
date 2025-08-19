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
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.UgLotteryStatusSyncMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LotteryStatusUgSyncMessage extends AbstractC2434109Yy implements FlexModel.Delegated<ILotteryStatusUgSyncMessage>, ILotteryStatusUgSyncMessage {
    public final transient FlexModelDelegate<ILotteryStatusUgSyncMessage> delegate = new FlexModelDelegate<>(ILotteryStatusUgSyncMessage.class, this);

    @SerializedName("icon")
    public String icon;

    @SerializedName("lottery_id")
    public long lotteryId;

    @SerializedName("lottery_type")
    public long lotteryType;

    @SerializedName("schema")
    public String schema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("toast")
    public String toast;

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILotteryStatusUgSyncMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryStatusUgSyncMessage
    public String getIcon() {
        return this.icon;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryStatusUgSyncMessage
    public long getLotteryId() {
        return this.lotteryId;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryStatusUgSyncMessage
    public long getLotteryType() {
        return this.lotteryType;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryStatusUgSyncMessage
    public String getSchema() {
        return this.schema;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryStatusUgSyncMessage
    public String getTitle() {
        return this.title;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryStatusUgSyncMessage
    public String getToast() {
        return this.toast;
    }

    public LotteryStatusUgSyncMessage() {
        setType(MessageType.LOTTERY_LOTTERY_STATUS_REFRESH_EVENT);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILotteryStatusUgSyncMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILotteryStatusUgSyncMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
