package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.chatroom.model.LuckyBoxTextMessageParams;
import com.bytedance.android.livesdk.message.model.ILuckyBoxMessage;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.ref.WeakReference;
import java.util.List;

@ProtoMessage("webcast.im.LuckyBoxMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes39.dex */
public class LuckyBoxMessage extends AbstractC2434109Yy implements FlexModel.Delegated<ILuckyBoxMessage>, ILuckyBoxMessage, IPublicScreenMessage {

    @SerializedName("activity_id")
    public String activityId;

    @SerializedName("biz_extra")
    public String bizExtra;

    @SerializedName("box_id_str")
    public String boxIdStr;

    @SerializedName("box_status")
    public int boxStatus;

    @SerializedName("box_type")
    public int boxType;

    @SerializedName("business_type")
    public long businessType;

    @SerializedName("delay_time")
    public int delayTime;

    @SerializedName("description_list")
    public List<MagicBoxDescriptionKt> descriptionList;

    @SerializedName("diamond_count")
    public int diamondCount;

    @SerializedName("display_duration")
    public long displayDuration;
    public transient boolean hasLogShow;
    public transient boolean hasShownEnterAnimation;
    public transient boolean hasShownLargeAnimation;
    public transient boolean hasShownRushAnimation;

    @SerializedName("is_risky_owner")
    public boolean isRiskyOwner;

    @SerializedName("join_frozen_duration")
    public long joinFrozenDuration;

    @SerializedName("lucky_icon")
    public ImageModel luckyIcon;

    @SerializedName("box_id")
    public long magicBoxId;

    @SerializedName("public_area_common")
    public PublicAreaCommon publicAreaCommon;
    public transient boolean repeat;

    @SerializedName("send_time")
    public long sendTime;

    @SerializedName("bottom_comment_msg")
    public LuckyBoxTextMessageParams textMessageParams;
    public transient WeakReference<Object> textMessageReference;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("user")
    public User user;
    public final transient FlexModelDelegate<ILuckyBoxMessage> delegate = new FlexModelDelegate<>(ILuckyBoxMessage.class, this);
    public transient boolean shouldShowPushMessage = true;

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean canText() {
        return true;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxMessage
    public long getBoxType() {
        return this.boxType;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxMessage
    public long getDelayTime() {
        return this.delayTime;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxMessage
    public long getDiamondCount() {
        return this.diamondCount;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxMessage
    public String getActivityId() {
        return this.activityId;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxMessage
    public String getBizExtra() {
        return this.bizExtra;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxMessage
    public String getBoxIdStr() {
        return this.boxIdStr;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxMessage
    public int getBoxStatus() {
        return this.boxStatus;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxMessage
    public long getBusinessType() {
        return this.businessType;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILuckyBoxMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxMessage
    public List<MagicBoxDescriptionKt> getDescriptionList() {
        return this.descriptionList;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxMessage
    public long getDisplayDuration() {
        return this.displayDuration;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxMessage
    public long getJoinFrozenDuration() {
        return this.joinFrozenDuration;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxMessage
    public long getMagicBoxId() {
        return this.magicBoxId;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxMessage
    public long getSendTime() {
        return this.sendTime;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxMessage
    public ILuckyBoxMessage.ITextMessageParams getTextMessageParams() {
        return this.textMessageParams;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxMessage
    public String getTitle() {
        return this.title;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxMessage
    public IBaseUser getUser() {
        return this.user;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxMessage
    public boolean isRiskyOwner() {
        return this.isRiskyOwner;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public IBaseUser getUserInMessage() {
        return getUser();
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public PublicAreaCommon getOrInitPublicAreaCommon() {
        if (this.publicAreaCommon == null) {
            this.publicAreaCommon = new PublicAreaCommon();
        }
        return this.publicAreaCommon;
    }

    public long getWaitTime() {
        return (this.sendTime + (this.delayTime * 1000)) - LiveNtpUtil.currentTimeMillis();
    }

    public LuckyBoxMessage() {
        setType(MessageType.LUCKY_BOX);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxMessage
    public void setBoxIdStr(String str) {
        this.boxIdStr = str;
    }

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxMessage
    public void setMagicBoxId(long j) {
        this.magicBoxId = j;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILuckyBoxMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILuckyBoxMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
