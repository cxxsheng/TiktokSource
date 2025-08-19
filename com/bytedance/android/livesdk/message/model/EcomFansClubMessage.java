package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.InterfaceC21248217yn;
import com.bytedance.android.livesdk.message.model.IEcomFansClubMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.EcomFansClubMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class EcomFansClubMessage extends AbstractC2434109Yy implements FlexModel.Delegated<IEcomFansClubMessage>, IEcomFansClubMessage {

    @SerializedName("user")
    public UserInfo user;
    public final transient FlexModelDelegate<IEcomFansClubMessage> delegate = new FlexModelDelegate<>(IEcomFansClubMessage.class, this);

    @SerializedName("action")
    public int action = 0;

    @ProtoMessage("webcast.im.UserInfo")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class UserInfo extends FlexModelBase<IEcomFansClubMessage.IUserInfo> implements IEcomFansClubMessage.IUserInfo {

        @SerializedName("level")
        public int level;

        @SerializedName("user_id")
        public long userId;

        @Override // com.bytedance.android.livesdk.message.model.IEcomFansClubMessage.IUserInfo
        public int getLevel() {
            return this.level;
        }

        @Override // com.bytedance.android.livesdk.message.model.IEcomFansClubMessage.IUserInfo
        public long getUserId() {
            return this.userId;
        }

        public UserInfo() {
            super(IEcomFansClubMessage.IUserInfo.class);
        }
    }

    @Override // com.bytedance.android.livesdk.message.model.IEcomFansClubMessage
    public int getAction() {
        return this.action;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IEcomFansClubMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.IEcomFansClubMessage
    public IEcomFansClubMessage.IUserInfo getUser() {
        return this.user;
    }

    public EcomFansClubMessage() {
        setType(MessageType.ECOM_FANS_CLUB);
    }

    @Override // com.bytedance.android.livesdk.message.model.BaseLiveMessage, X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean supportDisplayText() {
        if (getBaseMessage() != null && getBaseMessage().supportDisplayText()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IEcomFansClubMessage>> R castTo(Class<R> cls) {
        return (R) getDelegate().castTo(cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IEcomFansClubMessage>> R castToOrNull(Class<R> cls) {
        return (R) getDelegate().castToOrNull(cls);
    }
}
