package com.bytedance.android.livesdkapi.depend.model.live.linker;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.LinkerFollowStrongGuideContent")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class LinkerFollowStrongGuideContent extends FlexModelBase<ILinkerFollowStrongGuideContent> implements ILinkerFollowStrongGuideContent {

    @SerializedName("from_user_type")
    public int fromUserType;

    @SerializedName("to_user_id")
    public long toUserId;

    @SerializedName("to_user_open_id")
    public String toUserOpenId;

    @SerializedName("from_user")
    public User user;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerFollowStrongGuideContent
    public int getFromUserType() {
        return this.fromUserType;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerFollowStrongGuideContent
    public IBaseUser getUser() {
        return this.user;
    }

    public LinkerFollowStrongGuideContent() {
        super(ILinkerFollowStrongGuideContent.class);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerFollowStrongGuideContent
    public String getToUserId() {
        return UserIdCompat.CC.userId(Long.valueOf(this.toUserId), this.toUserOpenId);
    }
}
