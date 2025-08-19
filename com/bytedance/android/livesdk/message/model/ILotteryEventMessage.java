package com.bytedance.android.livesdk.message.model;

import X.C21081017Uv;
import X.InterfaceC1638720sdX;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public interface ILotteryEventMessage extends FlexModel<ILotteryEventMessage>, InterfaceC1638720sdX, IBaseLiveMessage {
    public static final C21081017Uv Companion = new Object() { // from class: X.17Uv
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean currUserIsAnchor();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ ICommonMessageData getBaseMessage();

    @Override // X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    List<Integer> getConditionsType();

    Map<String, String> getExtra();

    String getLotteryAuditFailureReason();

    long getLotteryCurrentTime();

    long getLotteryDrawTime();

    long getLotteryId();

    String getLotteryRulePageScheme();

    long getLotteryStartTime();

    int getLotteryStatus();

    long getLuckyCount();

    long getMaxRandomDelayDurationByMs();

    long getPrizeCount();

    int getPrizeType();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ byte[] getRawPayload();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ long getReceiveTime();

    String getServerBizData();

    String getUiConfig();

    boolean getUseNewDrawInteraction();

    /* synthetic */ void setBaseMessage(ICommonMessageData iCommonMessageData);

    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean supportDisplayText();
}
