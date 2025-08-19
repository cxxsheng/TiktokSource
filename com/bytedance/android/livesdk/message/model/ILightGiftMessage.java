package com.bytedance.android.livesdk.message.model;

import X.InterfaceC1638630sdO;
import X.InterfaceC1638720sdX;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftInfo;
import com.bytedance.android.livesdk.gift.model.IGiftLiteTrayInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface ILightGiftMessage extends FlexModel<ILightGiftMessage>, InterfaceC1638720sdX, InterfaceC1638630sdO {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    long getBannedDisplayEffects();

    int getComboCount();

    @Override // X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    long getCount();

    String getDiyItemInfo();

    /* synthetic */ IBaseUser getFromUser();

    IGift getGift();

    IGiftInfo getGiftInfo();

    /* synthetic */ long getGiftTimeStamp();

    long getGroupCount();

    @Override // X.InterfaceC1638630sdO
    /* synthetic */ String getLogId();

    /* synthetic */ Map<Integer, Long> getMaps();

    int getRepeatCount();

    int getSendType();

    /* synthetic */ IBaseUser getToUser();

    long getToUserId();

    IGiftLiteTrayInfo getTrayInfo();

    void setBannedDisplayEffects(long j);

    void setComboCount(int i);

    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);

    void setCount(long j);

    void setDiyItemInfo(String str);

    /* synthetic */ void setFromUser(IBaseUser iBaseUser);

    void setGift(IGift iGift);

    void setGiftInfo(IGiftInfo iGiftInfo);

    /* synthetic */ void setGiftTimeStamp(long j);

    void setGroupCount(long j);

    /* synthetic */ void setLogId(String str);

    /* synthetic */ void setMaps(Map<Integer, Long> map);

    void setRepeatCount(int i);

    void setSendType(int i);

    /* synthetic */ void setTimeStampMap(int i, long j);

    /* synthetic */ void setToUser(IBaseUser iBaseUser);

    void setToUserId(long j);

    void setTrayInfo(IGiftLiteTrayInfo iGiftLiteTrayInfo);
}
