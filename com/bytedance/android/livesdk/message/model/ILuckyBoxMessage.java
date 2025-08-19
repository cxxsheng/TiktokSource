package com.bytedance.android.livesdk.message.model;

import X.InterfaceC1638720sdX;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface ILuckyBoxMessage extends FlexModel<ILuckyBoxMessage>, InterfaceC1638720sdX, IBaseLiveMessage {

    @JsonAdapter(FlexModelTypeAdapterFactory.class)
    public interface ITextMessageParams extends FlexModel<ITextMessageParams> {
        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castTo(Class cls);

        @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
        /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

        IText getText();
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean currUserIsAnchor();

    String getActivityId();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ ICommonMessageData getBaseMessage();

    String getBizExtra();

    String getBoxIdStr();

    int getBoxStatus();

    long getBoxType();

    long getBusinessType();

    @Override // X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    long getDelayTime();

    List<MagicBoxDescriptionKt> getDescriptionList();

    long getDiamondCount();

    long getDisplayDuration();

    long getJoinFrozenDuration();

    long getMagicBoxId();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ byte[] getRawPayload();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ long getReceiveTime();

    long getSendTime();

    ITextMessageParams getTextMessageParams();

    String getTitle();

    IBaseUser getUser();

    boolean isRiskyOwner();

    /* synthetic */ void setBaseMessage(ICommonMessageData iCommonMessageData);

    void setBoxIdStr(String str);

    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);

    void setMagicBoxId(long j);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean supportDisplayText();
}
