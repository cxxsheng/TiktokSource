package com.ss.android.ugc.aweme.im.sdk.group.invite;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes44.dex */
public final class Bot implements Serializable {

    @SerializedName("avatar_thumb")
    public final UrlModel avatar;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String des;

    @SerializedName("nick_name")
    public final String name;

    @SerializedName("tags")
    public final List<String> tagList;

    @SerializedName("user_id")
    public final Long uid;

    public final UrlModel getAvatar() {
        return this.avatar;
    }

    public final String getDes() {
        return this.des;
    }

    public final String getName() {
        return this.name;
    }

    public final List<String> getTagList() {
        return this.tagList;
    }

    public final Long getUid() {
        return this.uid;
    }
}
