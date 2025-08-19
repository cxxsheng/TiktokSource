package com.bytedance.android.livesdk.message.model;

import X.AbstractC2434109Yy;
import X.C09YI;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IPublicScreenMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.PublicAreaCommon;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;

@ProtoMessage("webcast.im.FansclubMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class FansclubMessage extends AbstractC2434109Yy implements FlexModel.Delegated<IFansclubMessage>, IFansclubMessage, IPublicScreenMessage {

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("left_diamond")
    public Long leftDiamond;
    public boolean mIsWorking;

    @SerializedName("public_area_common")
    public PublicAreaCommon publicAreaCommon;

    @SerializedName("upgrade_privilege")
    public C09YI upgradePrivilege;

    @SerializedName("user")
    public User user;
    public final transient FlexModelDelegate<IFansclubMessage> delegate = new FlexModelDelegate<>(IFansclubMessage.class, this);

    @SerializedName("action")
    public int action = 0;

    @Override // com.bytedance.android.livesdk.message.model.IFansclubMessage
    public int getAction() {
        return this.action;
    }

    @Override // com.bytedance.android.livesdk.message.model.IFansclubMessage
    public String getContent() {
        return this.content;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IFansclubMessage> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.message.model.IFansclubMessage
    public Long getLeftDiamond() {
        return this.leftDiamond;
    }

    @Override // com.bytedance.android.livesdk.message.model.IFansclubMessage
    public User getUser() {
        return this.user;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public IBaseUser getUserInMessage() {
        return this.user;
    }

    public boolean isWorking() {
        return this.mIsWorking;
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean canText() {
        return !StringUtils.isEmpty(this.content);
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public PublicAreaCommon getOrInitPublicAreaCommon() {
        if (this.publicAreaCommon == null) {
            this.publicAreaCommon = new PublicAreaCommon();
        }
        return this.publicAreaCommon;
    }

    public FansclubMessage() {
        setType(MessageType.FANS_CLUB);
    }

    @Override // com.bytedance.android.livesdk.message.model.BaseLiveMessage, X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean supportDisplayText() {
        if (getBaseMessage() != null && getBaseMessage().supportDisplayText()) {
            return true;
        }
        return false;
    }

    public void setWorkState(boolean z) {
        this.mIsWorking = z;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IFansclubMessage>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IFansclubMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
