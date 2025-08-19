package com.bytedance.android.livesdk.message.model;

import X.C0ADV;
import X.C2527309oa;
import X.InterfaceC1638630sdO;
import X.InterfaceC1638720sdX;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.AssetEffectMixInfo;
import com.bytedance.android.livesdk.gift.model.ExtraEffectInfo;
import com.bytedance.android.livesdk.gift.model.GiftTrayInfo;
import com.bytedance.android.livesdk.gift.model.IAnchorGiftData;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.SendTogetherInfo;
import com.bytedance.android.livesdk.gift.model.SeriesPlayGiftData;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface IGiftMessage extends FlexModel<IGiftMessage>, InterfaceC1638630sdO, C0ADV, IBaseLiveMessage, InterfaceC1638720sdX {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean currUserIsAnchor();

    IAnchorGiftData getAnchorGift();

    AssetEffectMixInfo getAssetEffectMixInfo();

    long getBannedDisplayEffects();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ ICommonMessageData getBaseMessage();

    int getClientGiftSource();

    long getComboCount();

    @Override // X.InterfaceC1638720sdX
    /* synthetic */ ICommonMessageData getCommonData();

    long getCount();

    boolean getDisplayForSelf();

    String getDiyItemInfoList();

    long getEffectDisplayTs();

    ExtraEffectInfo getExtraEffectInfo();

    long getFanTicketCount();

    long getForceDisplayEffects();

    IBaseUser getFromUser();

    IGift getGift();

    /* synthetic */ IGiftIMPriority getGiftIMPriority();

    long getGiftId();

    IGiftIMPriority getGiftPriority();

    /* synthetic */ long getGiftTimeStamp();

    long getGroupCount();

    long getGroupId();

    String getInteractGiftInfo();

    @Override // X.InterfaceC1638630sdO
    /* synthetic */ String getLogId();

    /* synthetic */ Map<Integer, Long> getMaps();

    int getMultiSendEffectLevel();

    /* synthetic */ String getPriorityInfo();

    IPublicAreaCommon getPublicAreaCommon();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ byte[] getRawPayload();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ long getReceiveTime();

    long getRepeatCount();

    int getRepeatEnd();

    long getRoomFanTicketCount();

    C2527309oa getRoomHotInfo();

    long getSendGiftTime();

    SendTogetherInfo getSendTogetherInfo();

    List<SeriesPlayGiftData> getSeriesGiftData();

    ITextEffect getTextEffect();

    /* synthetic */ long getTimeStamp();

    IBaseUser getToUser();

    List<String> getToUserIdStrings();

    List<String> getToUserIds();

    long getTotalCount();

    long getTotalMoney();

    String getTraceId();

    IText getTrayDisplayText();

    GiftTrayInfo getTrayInfo();

    boolean getUseRoomMessage();

    boolean isBannedInChat();

    boolean isBannedInEffect();

    boolean isBannedInTray();

    /* synthetic */ boolean isLocal();

    boolean isUrgent();

    void setAnchorGift(IAnchorGiftData iAnchorGiftData);

    void setAssetEffectMixInfo(AssetEffectMixInfo assetEffectMixInfo);

    void setBannedDisplayEffects(long j);

    /* synthetic */ void setBaseMessage(ICommonMessageData iCommonMessageData);

    void setClientGiftSource(int i);

    void setComboCount(long j);

    /* synthetic */ void setCommonData(ICommonMessageData iCommonMessageData);

    void setCount(long j);

    void setDisplayForSelf(boolean z);

    void setDiyItemInfoList(String str);

    void setExtraEffectInfo(ExtraEffectInfo extraEffectInfo);

    void setFanTicketCount(long j);

    void setForceDisplayEffects(long j);

    void setFromUser(IBaseUser iBaseUser);

    void setGift(IGift iGift);

    void setGiftId(long j);

    /* synthetic */ void setGiftTimeStamp(long j);

    void setGroupCount(long j);

    void setGroupId(long j);

    void setLocal(boolean z);

    /* synthetic */ void setLogId(String str);

    /* synthetic */ void setMaps(Map<Integer, Long> map);

    void setMultiSendEffectLevel(int i);

    void setPublicAreaCommon(IPublicAreaCommon iPublicAreaCommon);

    void setRepeatCount(long j);

    void setRepeatEnd(int i);

    void setRoomFanTicketCount(long j);

    void setSendGiftTime(long j);

    void setSendTogetherInfo(SendTogetherInfo sendTogetherInfo);

    void setSeriesGiftData(List<? extends SeriesPlayGiftData> list);

    /* synthetic */ void setTimeStamp(long j);

    /* synthetic */ void setTimeStampMap(int i, long j);

    void setToUser(IBaseUser iBaseUser);

    void setToUserIdString(List<String> list);

    void setToUserIds(List<String> list);

    void setTotalMoney(long j);

    void setTraceId(String str);

    void setTrayDisplayText(IText iText);

    void setTrayInfo(GiftTrayInfo giftTrayInfo);

    void setUnKnowGift(boolean z);

    void setUrgent(boolean z);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean supportDisplayText();
}
