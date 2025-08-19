package com.bytedance.android.livesdk.message.model;

import X.C0ADU;
import X.C2527309oa;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.AssetEffectMixInfo;
import com.bytedance.android.livesdk.gift.model.ExtraEffectInfo;
import com.bytedance.android.livesdk.gift.model.Gift;
import com.bytedance.android.livesdk.gift.model.GiftTrayInfo;
import com.bytedance.android.livesdk.gift.model.IAnchorGiftData;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.SendTogetherInfo;
import com.bytedance.android.livesdk.gift.model.SeriesPlayGiftData;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

@ProtoMessage("webcast.im.GiftMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes39.dex */
public class GiftMessage extends C0ADU implements FlexModel.Delegated<IGiftMessage>, IGiftMessage, IPublicScreenMessage {

    @SerializedName("anchor_gift")
    public IAnchorGiftData anchorGift;

    @SerializedName("asset_effect_mix_info")
    public AssetEffectMixInfo assetEffectMixInfo;

    @SerializedName("banned_display_effects")
    public long bannedDisplayEffects;

    @IgnoreProtoFieldCheck
    @SerializedName("client_gift_source")
    public int clientGiftSource;

    @SerializedName("combo_count")
    public long comboCount;

    @SerializedName("display_for_self")
    public boolean displayForSelf;

    @SerializedName("diy_item_info")
    public String diyItemInfoList;

    @SerializedName("effect_display_ts")
    public long effectDisplayTs;

    @SerializedName("extra_effect")
    public ExtraEffectInfo extraEffectInfo;

    @SerializedName("fan_ticket_count")
    public long fanTicketCount;

    @SerializedName("force_display_effects")
    public long forceDisplayEffects;

    @SerializedName("gift")
    public Gift gift;

    @SerializedName("gift_id")
    public long giftId;

    @SerializedName("group_count")
    public long groupCount;

    @SerializedName("group_id")
    public long groupId;

    @SerializedName("interact_gift_info")
    public String interactGiftInfo;
    public transient boolean isLocal;
    public boolean isUrgent;

    @IgnoreProtoFieldCheck
    public int messageFilterTextBackground;

    @SerializedName("min_asset_set")
    public List<Long> minAssetSet;

    @SerializedName("multi_send_effect_level")
    public int multiSendEffectLevel;

    @SerializedName("priority")
    public GiftIMPriority priority;

    @SerializedName("public_area_common")
    public PublicAreaCommon publicAreaCommon;

    @SerializedName("repeat_count")
    public long repeatCount;

    @SerializedName("repeat_end")
    public int repeatEnd;

    @SerializedName("room_fan_ticket_count")
    public long roomFanTicketCount;

    @SerializedName("room_hot_info")
    public C2527309oa roomHotInfo;

    @SerializedName("send_time")
    public long sendGiftTime;

    @SerializedName("send_together")
    public SendTogetherInfo sendTogetherInfo;

    @SerializedName("series_gift_data")
    public List<SeriesPlayGiftData> seriesGiftData;

    @SerializedName("text_effect")
    public TextEffect textEffect;

    @SerializedName("to_user_ids")
    public List<Long> toUserIds;
    public long totalMoney;

    @SerializedName("trace_id")
    public String traceId;

    @SerializedName("tray_display_text")
    public Text trayDisplayText;

    @SerializedName("tray_info")
    public GiftTrayInfo trayInfo;

    @SerializedName("use_room_message")
    public boolean useRoomMessage;
    public final transient FlexModelDelegate<IGiftMessage> delegate = new FlexModelDelegate<>(IGiftMessage.class, this);

    @SerializedName("total_count")
    public long totalCount = 0;

    @SerializedName("to_openids")
    public List<String> toOpenUserIds = new ArrayList();
    public long count = 0;
    public boolean unKnowGift = false;

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public IAnchorGiftData getAnchorGift() {
        return this.anchorGift;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public AssetEffectMixInfo getAssetEffectMixInfo() {
        return this.assetEffectMixInfo;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public long getBannedDisplayEffects() {
        return this.bannedDisplayEffects;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public int getClientGiftSource() {
        return this.clientGiftSource;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public long getComboCount() {
        return this.comboCount;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public long getCount() {
        return this.count;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IGiftMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public boolean getDisplayForSelf() {
        return this.displayForSelf;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public String getDiyItemInfoList() {
        return this.diyItemInfoList;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public long getEffectDisplayTs() {
        return this.effectDisplayTs;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public ExtraEffectInfo getExtraEffectInfo() {
        return this.extraEffectInfo;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public long getFanTicketCount() {
        return this.fanTicketCount;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public long getForceDisplayEffects() {
        return this.forceDisplayEffects;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public Gift getGift() {
        return this.gift;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public GiftIMPriority getGiftIMPriority() {
        return this.priority;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public long getGiftId() {
        return this.giftId;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public IGiftIMPriority getGiftPriority() {
        return this.priority;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public long getGroupCount() {
        return this.groupCount;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public long getGroupId() {
        return this.groupId;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public String getInteractGiftInfo() {
        return this.interactGiftInfo;
    }

    public List<Long> getMinAssetSet() {
        return this.minAssetSet;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public int getMultiSendEffectLevel() {
        return this.multiSendEffectLevel;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public PublicAreaCommon getPublicAreaCommon() {
        return this.publicAreaCommon;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public long getRepeatCount() {
        return this.repeatCount;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public int getRepeatEnd() {
        return this.repeatEnd;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public long getRoomFanTicketCount() {
        return this.roomFanTicketCount;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public C2527309oa getRoomHotInfo() {
        return this.roomHotInfo;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public long getSendGiftTime() {
        return this.sendGiftTime;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public SendTogetherInfo getSendTogetherInfo() {
        return this.sendTogetherInfo;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public List<SeriesPlayGiftData> getSeriesGiftData() {
        return this.seriesGiftData;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public TextEffect getTextEffect() {
        return this.textEffect;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public long getTotalCount() {
        return this.totalCount;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public long getTotalMoney() {
        return this.totalMoney;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public String getTraceId() {
        return this.traceId;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public Text getTrayDisplayText() {
        return this.trayDisplayText;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public GiftTrayInfo getTrayInfo() {
        return this.trayInfo;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public boolean getUseRoomMessage() {
        return this.useRoomMessage;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public IBaseUser getUserInMessage() {
        return this.mFromUser;
    }

    public boolean isDisplayForSelf() {
        return this.displayForSelf;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public boolean isLocal() {
        return this.isLocal;
    }

    public boolean isUnKnowGift() {
        return this.unKnowGift;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public boolean isUrgent() {
        return this.isUrgent;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public List<String> getToUserIds() {
        return getToUserIdStrings();
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean canText() {
        if (getFromUser() != null) {
            return true;
        }
        return false;
    }

    public boolean chatFromServer() {
        if ((this.forceDisplayEffects & 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public PublicAreaCommon getOrInitPublicAreaCommon() {
        if (this.publicAreaCommon == null) {
            this.publicAreaCommon = new PublicAreaCommon();
        }
        return this.publicAreaCommon;
    }

    public ImageModel getUserLabel() {
        PublicAreaCommon publicAreaCommon = this.publicAreaCommon;
        if (publicAreaCommon != null) {
            return publicAreaCommon.userLabel;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public boolean isBannedInChat() {
        if ((this.bannedDisplayEffects & 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public boolean isBannedInEffect() {
        if ((this.bannedDisplayEffects & 4) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public boolean isBannedInTray() {
        if ((this.bannedDisplayEffects & 2) != 0) {
            return true;
        }
        return false;
    }

    public boolean trayFromServer() {
        if ((this.forceDisplayEffects & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.message.model.BaseLiveMessage, X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean supportDisplayText() {
        if (getBaseMessage() != null && getBaseMessage().supportDisplayText()) {
            return true;
        }
        return false;
    }

    public GiftMessage() {
        this.type = MessageType.GIFT;
        this.isUrgent = false;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public String getPriorityInfo() {
        if (this.priority != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GiftMessage: priority: ");
            sb.append(this.priority.priority);
            sb.append(" queue size: ");
            sb.append(this.priority.queueSizes);
            sb.append(" self: ");
            sb.append(this.priority.selfQueuePriority);
            return StringBuilderCache.release(sb);
        }
        return "GiftMessage: invalid configure";
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public List<String> getToUserIdStrings() {
        ArrayList arrayList = new ArrayList();
        List<Long> list = this.toUserIds;
        if (list != null) {
            Iterator<Long> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().toString());
            }
        }
        return arrayList;
    }

    public String toString() {
        Object idString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GiftMessage{fromUserId=");
        sb.append(getFromUser());
        sb.append(", toUserId=");
        if (getToUser() != null) {
            idString = getToUser().getIdString();
        } else {
            idString = 0;
        }
        sb.append(idString);
        sb.append(", giftId=");
        sb.append(this.giftId);
        sb.append(", repeatCount=");
        sb.append(this.repeatCount);
        sb.append(", fanTicketCount=");
        sb.append(this.fanTicketCount);
        sb.append(", repeatEnd=");
        sb.append(this.repeatEnd);
        sb.append(", comboCount=");
        sb.append(this.comboCount);
        sb.append(", groupCount=");
        sb.append(this.groupCount);
        sb.append(", groupId=");
        sb.append(this.groupId);
        sb.append(", textEffect=");
        sb.append(GsonProtectorUtils.toJson(GsonHelper.get(), this.textEffect));
        sb.append(", isUrgent=");
        sb.append(this.isUrgent);
        sb.append(", isLocal=");
        sb.append(this.isLocal);
        sb.append(", bannedDisplayEffects=");
        sb.append(this.bannedDisplayEffects);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setAnchorGift(IAnchorGiftData iAnchorGiftData) {
        this.anchorGift = iAnchorGiftData;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    @SerializedName("asset_effect_info")
    public void setAssetEffectMixInfo(AssetEffectMixInfo assetEffectMixInfo) {
        this.assetEffectMixInfo = assetEffectMixInfo;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setBannedDisplayEffects(long j) {
        this.bannedDisplayEffects = j;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setClientGiftSource(int i) {
        this.clientGiftSource = i;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    @SerializedName("combo_count")
    public void setComboCount(long j) {
        this.comboCount = j;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setCount(long j) {
        this.count = j;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setDisplayForSelf(boolean z) {
        this.displayForSelf = z;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setDiyItemInfoList(String str) {
        this.diyItemInfoList = str;
    }

    public void setEffectDisplayTs(long j) {
        this.effectDisplayTs = j;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setExtraEffectInfo(ExtraEffectInfo extraEffectInfo) {
        this.extraEffectInfo = extraEffectInfo;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setFanTicketCount(long j) {
        this.fanTicketCount = j;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setForceDisplayEffects(long j) {
        this.forceDisplayEffects = j;
    }

    @SerializedName("gift")
    public void setGift(Gift gift) {
        this.gift = gift;
    }

    @SerializedName("priority")
    public void setGiftIMPriority(GiftIMPriority giftIMPriority) {
        this.priority = giftIMPriority;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setGiftId(long j) {
        this.giftId = j;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    @SerializedName("group_count")
    public void setGroupCount(long j) {
        this.groupCount = j;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    @SerializedName("group_id")
    public void setGroupId(long j) {
        this.groupId = j;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setLocal(boolean z) {
        this.isLocal = z;
    }

    @Override // com.bytedance.android.livesdk.message.model.BaseLiveMessage, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public void setLocalInsertMsg(boolean z) {
        this.isLocalInsertMsg = z;
    }

    public void setMinAssetSet(List<Long> list) {
        this.minAssetSet = list;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setMultiSendEffectLevel(int i) {
        this.multiSendEffectLevel = i;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setRepeatCount(long j) {
        this.repeatCount = j;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setRepeatEnd(int i) {
        this.repeatEnd = i;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setRoomFanTicketCount(long j) {
        this.roomFanTicketCount = j;
    }

    public void setRoomHotInfo(C2527309oa c2527309oa) {
        this.roomHotInfo = c2527309oa;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setSendGiftTime(long j) {
        this.sendGiftTime = j;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setSendTogetherInfo(SendTogetherInfo sendTogetherInfo) {
        this.sendTogetherInfo = sendTogetherInfo;
    }

    public void setTextEffect(TextEffect textEffect) {
        this.textEffect = textEffect;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setToUserIds(List<String> list) {
        setToUserIdString(list);
    }

    public void setTotalCount(int i) {
        this.totalCount = i;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setTotalMoney(long j) {
        this.totalMoney = j;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setTraceId(String str) {
        this.traceId = str;
    }

    public void setTrayDisplayText(Text text) {
        this.trayDisplayText = text;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setTrayInfo(GiftTrayInfo giftTrayInfo) {
        this.trayInfo = giftTrayInfo;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setUnKnowGift(boolean z) {
        this.unKnowGift = z;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setUrgent(boolean z) {
        this.isUrgent = z;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGiftMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGiftMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setSeriesGiftData(List<? extends SeriesPlayGiftData> list) {
        this.seriesGiftData = KotlinTypeUtilsKt.LIZ(list);
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setGift(IGift iGift) {
        this.gift = (Gift) ModelUtilsKt.LIZ(Gift.class, iGift);
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setPublicAreaCommon(IPublicAreaCommon iPublicAreaCommon) {
        this.publicAreaCommon = (PublicAreaCommon) ModelUtilsKt.LIZ(PublicAreaCommon.class, iPublicAreaCommon);
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setTrayDisplayText(IText iText) {
        this.trayDisplayText = (Text) ModelUtilsKt.LIZ(Text.class, iText);
    }

    public boolean isSame(GiftMessage giftMessage) {
        if (giftMessage == null || giftMessage.getFromUser() == null || this.giftId != giftMessage.getGiftId() || !getFromUser().getIdString().equals(giftMessage.getFromUser().getIdString())) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.message.model.IGiftMessage
    public void setToUserIdString(List<String> list) {
        if (this.toUserIds == null) {
            this.toUserIds = new ArrayList();
        }
        this.toUserIds.clear();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            this.toUserIds.add(Long.valueOf(it.next()));
        }
    }
}
