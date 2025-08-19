package com.bytedance.android.livesdk.message.model;

import X.AnonymousClass0757;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.im.CommentRoleConfig")
/* loaded from: classes34.dex */
public class VSShowChatMessageCommentRoleConfig implements AnonymousClass0757 {

    @SerializedName("avatar")
    public ImageModel charactorAvatar;

    @SerializedName("name")
    public String charactorName;
    public long roleId;

    @Override // X.AnonymousClass0757
    public ImageModel getCharactorAvatar() {
        return this.charactorAvatar;
    }

    @Override // X.AnonymousClass0757
    public String getCharactorName() {
        return this.charactorName;
    }

    public long getId() {
        return this.roleId;
    }

    @Override // X.AnonymousClass0757
    public void setCharacterName(String str) {
        this.charactorName = str;
    }

    @Override // X.AnonymousClass0757
    public void setId(long j) {
        this.roleId = j;
    }

    @Override // X.AnonymousClass0757
    public void setCharacterAvatar(IImageModel iImageModel) {
        this.charactorAvatar = (ImageModel) iImageModel;
    }
}
