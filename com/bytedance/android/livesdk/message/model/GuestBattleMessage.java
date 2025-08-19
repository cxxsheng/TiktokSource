package com.bytedance.android.livesdk.message.model;

import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IGuestBattleFinishContent;
import com.bytedance.android.live.base.model.message.IGuestBattleMessage;
import com.bytedance.android.live.base.model.message.IGuestBattleUpdateContent;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleInfo;
import com.bytedance.android.livesdk.chatroom.model.interact.IGuestBattleInfo;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;

@ProtoMessage("webcast.im.GuestBattleMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class GuestBattleMessage extends BaseLiveMessage implements FlexModel.Delegated<IGuestBattleMessage>, IGuestBattleMessage {

    @SerializedName("battle_info")
    public GuestBattleInfo battleInfo;

    @SerializedName("finish_content")
    public GuestBattleFinishContent finishContent;

    @SerializedName("finish_toast")
    public String finishToast;
    public transient FlexModelDelegate<IGuestBattleMessage> modelDefaultDelegate = new FlexModelDelegate<>(IGuestBattleMessage.class, this);

    @SerializedName("msg_type")
    public int msgType;

    @SerializedName("update_content")
    public GuestBattleUpdateContent updateContent;

    @ProtoMessage("webcast.im.GuestBattleFinishContent")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class GuestBattleFinishContent extends FlexModelBase<IGuestBattleFinishContent> implements IGuestBattleFinishContent {

        @SerializedName("finish_open_id")
        public String finishOpenUserId;

        @SerializedName(MiPushCommandMessage.KEY_REASON)
        public int finishReason;

        @SerializedName("finish_user_id")
        public long finishUserId;

        @Override // com.bytedance.android.live.base.model.message.IGuestBattleFinishContent
        public long getFinishAwemeUserId() {
            return this.finishUserId;
        }

        @Override // com.bytedance.android.live.base.model.message.IGuestBattleFinishContent
        public String getFinishOpenUserId() {
            return this.finishOpenUserId;
        }

        @Override // com.bytedance.android.live.base.model.message.IGuestBattleFinishContent
        public int getFinishReason() {
            return this.finishReason;
        }

        public GuestBattleFinishContent() {
            super(IGuestBattleFinishContent.class);
        }

        @Override // com.bytedance.android.live.base.model.message.IGuestBattleFinishContent
        public String getFinishUserIdStr() {
            return UserIdCompat.CC.userId(Long.valueOf(this.finishUserId), this.finishOpenUserId);
        }
    }

    @ProtoMessage("webcast.im.GuestBattleUpdateContent")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class GuestBattleUpdateContent extends FlexModelBase<IGuestBattleUpdateContent> implements IGuestBattleUpdateContent {

        @SerializedName("crown_upgrade")
        public boolean crownUpgrade;

        @Override // com.bytedance.android.live.base.model.message.IGuestBattleUpdateContent
        public boolean isCrownUpgrade() {
            return this.crownUpgrade;
        }

        public GuestBattleUpdateContent() {
            super(IGuestBattleUpdateContent.class);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GuestBattleUpdateContent{crownUpgrade=");
            sb.append(this.crownUpgrade);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        @Override // com.bytedance.android.live.base.model.message.IGuestBattleUpdateContent
        public void setCrownUpgrade(boolean z) {
            this.crownUpgrade = z;
        }
    }

    @Override // com.bytedance.android.live.base.model.message.IGuestBattleMessage
    public IGuestBattleInfo getBattleInfo() {
        return this.battleInfo;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<IGuestBattleMessage> getDelegate() {
        return this.modelDefaultDelegate;
    }

    @Override // com.bytedance.android.live.base.model.message.IGuestBattleMessage
    public IGuestBattleFinishContent getFinishContent() {
        return this.finishContent;
    }

    @Override // com.bytedance.android.live.base.model.message.IGuestBattleMessage
    public String getFinishToast() {
        return this.finishToast;
    }

    @Override // com.bytedance.android.live.base.model.message.IGuestBattleMessage
    public int getMsgType() {
        return this.msgType;
    }

    @Override // com.bytedance.android.live.base.model.message.IGuestBattleMessage
    public IGuestBattleUpdateContent getUpdateContent() {
        return this.updateContent;
    }

    public GuestBattleMessage() {
        this.type = MessageType.LINK_GUEST_BATTLE_MESSAGE;
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGuestBattleMessage>> R castTo(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IGuestBattleMessage>> R castToOrNull(Class<R> cls) {
        return (R) this.modelDefaultDelegate.castToOrNull(cls);
    }
}
