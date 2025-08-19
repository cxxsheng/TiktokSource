package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.live.api.ICommentRoleConfig;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.api.show.ShowChatResponse.CommentRoleConfig")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class CommentRoleConfig extends FlexModelBase<ICommentRoleConfig> implements ICommentRoleConfig {

    @SerializedName("avatar")
    public ImageModel charactorAvatar;

    @SerializedName("name")
    public String charactorName;

    @SerializedName("role_id")
    public long roleId;

    @Override // com.bytedance.android.live.api.ICommentRoleConfig
    public IImageModel getCharactorAvatarExt() {
        return this.charactorAvatar;
    }

    @Override // com.bytedance.android.live.api.ICommentRoleConfig
    public String getCharactorName() {
        return this.charactorName;
    }

    public CommentRoleConfig() {
        super(ICommentRoleConfig.class);
    }

    @Override // com.bytedance.android.live.api.ICommentRoleConfig
    public Long getRoleId() {
        return Long.valueOf(this.roleId);
    }
}
