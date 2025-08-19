package com.bytedance.android.livesdk.message.model;

import X.InterfaceC1638720sdX;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkMicQuickInteract;
import com.bytedance.android.live.liveinteract.plantform.model.LinkMicQuickInteract;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerContributeMessageBridge;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

@ProtoMessage("webcast.im.LinkerContributeMessage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkerContributeMessage extends BaseLiveMessage implements FlexModel.Delegated<ILinkerContributeMessageBridge>, ILinkerContributeMessageBridge, InterfaceC1638720sdX {

    @SerializedName("quick_interact")
    public LinkMicQuickInteract mQuickInteract;

    @SerializedName("total_score")
    public long mTotalScore;

    @SerializedName("total_score_real_str")
    public String mTotalScoreRealStr;

    @SerializedName("total_score_str")
    public String mTotalScoreStr;

    @SerializedName("micro_time_stamp")
    public long microTimeStamp;

    @SerializedName("open_id")
    public String openId;

    @SerializedName(Scene.SCENE_SERVICE)
    public long scene;

    @SerializedName("user_id")
    public long userId;
    public final transient FlexModelDelegate<ILinkerContributeMessageBridge> delegate = new FlexModelDelegate<>(ILinkerContributeMessageBridge.class, this);

    @SerializedName("user_contribute_list")
    public List<UserContribute> mUserContributeList = new ArrayList();

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerContributeMessageBridge
    public void setQuickInteract(ILinkMicQuickInteract iLinkMicQuickInteract) {
    }

    @ProtoMessage("webcast.im.UserContribute")
    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class UserContribute extends FlexModelBase<IUserContribute> implements IUserContribute {

        @SerializedName("avatar_thumb")
        public ImageModel avatarThumb;

        @SerializedName("nickname")
        public String nickname;

        @SerializedName("open_id")
        public String openId;

        @SerializedName("rank")
        public long rank;

        @SerializedName("score")
        public long score;

        @SerializedName("user_id")
        public long userId;

        @Override // com.bytedance.android.livesdk.message.model.IUserContribute
        public IImageModel getAvatarThumb() {
            return this.avatarThumb;
        }

        @Override // com.bytedance.android.livesdk.message.model.IUserContribute
        public String getNickname() {
            return this.nickname;
        }

        @Override // com.bytedance.android.livesdk.message.model.IUserContribute
        public long getRank() {
            return this.rank;
        }

        @Override // com.bytedance.android.livesdk.message.model.IUserContribute
        public long getScore() {
            return this.score;
        }

        @Override // com.bytedance.android.livesdk.message.model.IUserContribute
        public long getUserId() {
            return this.userId;
        }

        public UserContribute() {
            super(IUserContribute.class);
        }

        @Override // com.bytedance.android.livesdk.message.model.IUserContribute
        public String getUserIdStr() {
            return UserIdCompat.CC.userId(Long.valueOf(this.userId), this.openId);
        }
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated
    public FlexModelDelegate<ILinkerContributeMessageBridge> getDelegate() {
        return this.delegate;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerContributeMessageBridge
    public ILinkMicQuickInteract getQuickInteract() {
        return this.mQuickInteract;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerContributeMessageBridge
    public long getTotalScore() {
        return this.mTotalScore;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerContributeMessageBridge
    public String getTotalScoreRealStr() {
        return this.mTotalScoreRealStr;
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerContributeMessageBridge
    public String getTotalScoreStr() {
        return this.mTotalScoreStr;
    }

    @Override // X.InterfaceC1638720sdX
    public ICommonMessageData getCommonData() {
        return getBaseMessage();
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerContributeMessageBridge
    public List<IUserContribute> getUserContributeList() {
        return ModelXCastToKt.castToRealModelList(this.mUserContributeList);
    }

    @Override // com.bytedance.android.livesdk.link.model.bridge.ILinkerContributeMessageBridge
    public String getUserIdStr() {
        return UserIdCompat.CC.userId(Long.valueOf(this.userId), this.openId);
    }

    public LinkerContributeMessage() {
        this.type = MessageType.LINKER_CONTRIBUTE_MESSAGE;
    }

    public void setCommonData(ICommonMessageData iCommonMessageData) {
        setBaseMessage(iCommonMessageData);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkerContributeMessageBridge>> R castTo(Class<R> cls) {
        return (R) this.delegate.castTo(cls);
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel.Delegated, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<ILinkerContributeMessageBridge>> R castToOrNull(Class<R> cls) {
        return (R) this.delegate.castToOrNull(cls);
    }
}
