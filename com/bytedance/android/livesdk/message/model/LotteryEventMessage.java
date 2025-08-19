package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;

@ProtoMessage("webcast.im.LotteryEventNewMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes39.dex */
public class LotteryEventMessage extends AbstractC2434109Yy implements FlexModel.Delegated<ILotteryEventMessage>, ILotteryEventMessage {

    @SerializedName("conditions")
    public List<Integer> conditionsType;
    public final transient FlexModelDelegate<ILotteryEventMessage> delegate = new FlexModelDelegate<>(ILotteryEventMessage.class, this);

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> extra;

    @SerializedName("lottery_audit_failure_reason")
    public String lotteryAuditFailureReason;

    @SerializedName("lottery_current_time")
    public long lotteryCurrentTime;

    @SerializedName("lottery_draw_time")
    public long lotteryDrawTime;

    @SerializedName("lottery_id")
    public long lotteryId;

    @SerializedName("rule_page_scheme")
    public String lotteryRulePageScheme;

    @SerializedName("lottery_start_time")
    public long lotteryStartTime;

    @SerializedName("lottery_status")
    public int lotteryStatus;

    @SerializedName("lucky_count")
    public long luckyCount;

    @SerializedName("max_random_delay_duration_by_ms")
    public long maxRandomDelayDurationByMs;

    @SerializedName("prize_count")
    public long prizeCount;

    @SerializedName("prize_type")
    public int prizeType;

    @SerializedName("server_biz_data")
    public String serverBizData;

    @SerializedName("ui_config")
    public String uiConfig;

    @SerializedName("use_new_draw_interaction")
    public boolean useNewDrawInteraction;

    @Override // com.bytedance.android.livesdk.message.model.BaseLiveMessage, X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean supportDisplayText() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryEventMessage
    public List<Integer> getConditionsType() {
        return this.conditionsType;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILotteryEventMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryEventMessage
    public Map<String, String> getExtra() {
        return this.extra;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryEventMessage
    public String getLotteryAuditFailureReason() {
        return this.lotteryAuditFailureReason;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryEventMessage
    public long getLotteryCurrentTime() {
        return this.lotteryCurrentTime;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryEventMessage
    public long getLotteryDrawTime() {
        return this.lotteryDrawTime;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryEventMessage
    public long getLotteryId() {
        return this.lotteryId;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryEventMessage
    public String getLotteryRulePageScheme() {
        return this.lotteryRulePageScheme;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryEventMessage
    public long getLotteryStartTime() {
        return this.lotteryStartTime;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryEventMessage
    public int getLotteryStatus() {
        return this.lotteryStatus;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryEventMessage
    public long getLuckyCount() {
        return this.luckyCount;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryEventMessage
    public long getMaxRandomDelayDurationByMs() {
        return this.maxRandomDelayDurationByMs;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryEventMessage
    public long getPrizeCount() {
        return this.prizeCount;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryEventMessage
    public int getPrizeType() {
        return this.prizeType;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryEventMessage
    public String getServerBizData() {
        return this.serverBizData;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryEventMessage
    public String getUiConfig() {
        return this.uiConfig;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILotteryEventMessage
    public boolean getUseNewDrawInteraction() {
        return this.useNewDrawInteraction;
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean canText() {
        CommonMessageData baseMessage = getBaseMessage();
        if (baseMessage != null && baseMessage.supportDisplayText()) {
            return true;
        }
        return false;
    }

    public LotteryEventMessage() {
        setType(MessageType.LOTTERY_V2_EVENT);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILotteryEventMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILotteryEventMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
