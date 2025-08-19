package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.FreeCellGiftMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class FreeCellGiftMessage extends BaseLiveMessage implements FlexModel.Delegated<IFreeCellGiftMessage>, IFreeCellGiftMessage {
    public final transient FlexModelDelegate<IFreeCellGiftMessage> delegate = new FlexModelDelegate<>(IFreeCellGiftMessage.class, this);

    @SerializedName("log_id")
    public String logId;

    @SerializedName("combo_count")
    public long mComboCount;

    @SerializedName("fan_ticket_count")
    public long mFanTicketCount;

    @SerializedName("gift_id")
    public long mGiftId;

    @SerializedName("group_count")
    public long mGroupCount;

    @SerializedName("repeat_count")
    public long mRepeatCount;

    @SerializedName("room_fan_ticket_count")
    public long mRoomFanTicketCount;

    @SerializedName("to_user")
    public User mToUser;

    @SerializedName("user")
    public User mUser;

    @SerializedName("public_area_common")
    public PublicAreaCommon publicAreaCommon;

    @Override // com.bytedance.android.livesdk.message.model.IFreeCellGiftMessage
    public long getComboCount() {
        return this.mComboCount;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IFreeCellGiftMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.IFreeCellGiftMessage
    public long getFanTicketCount() {
        return this.mFanTicketCount;
    }

    @Override // com.bytedance.android.livesdk.message.model.IFreeCellGiftMessage
    public long getGiftId() {
        return this.mGiftId;
    }

    @Override // com.bytedance.android.livesdk.message.model.IFreeCellGiftMessage
    public long getGroupCount() {
        return this.mGroupCount;
    }

    @Override // com.bytedance.android.livesdk.message.model.IFreeCellGiftMessage
    public String getLogId() {
        return this.logId;
    }

    @Override // com.bytedance.android.livesdk.message.model.IFreeCellGiftMessage
    public IPublicAreaCommon getPublicAreaCommon() {
        return this.publicAreaCommon;
    }

    @Override // com.bytedance.android.livesdk.message.model.IFreeCellGiftMessage
    public long getRepeatCount() {
        return this.mRepeatCount;
    }

    @Override // com.bytedance.android.livesdk.message.model.IFreeCellGiftMessage
    public long getRoomFanTicketCount() {
        return this.mRoomFanTicketCount;
    }

    @Override // com.bytedance.android.livesdk.message.model.IFreeCellGiftMessage
    public IBaseUser getToUser() {
        return this.mToUser;
    }

    @Override // com.bytedance.android.livesdk.message.model.IFreeCellGiftMessage
    public IBaseUser getUser() {
        return this.mUser;
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean canText() {
        if (this.mUser != null) {
            return true;
        }
        return false;
    }

    public FreeCellGiftMessage() {
        setType(MessageType.FREE_CELL_GIFT_MESSAGE);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IFreeCellGiftMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IFreeCellGiftMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
