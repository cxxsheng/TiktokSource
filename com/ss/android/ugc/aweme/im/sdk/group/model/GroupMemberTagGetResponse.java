package com.ss.android.ugc.aweme.im.sdk.group.model;

import com.bd.im.model.group.tag.TagItem;
import com.bd.im.model.group.tag.UserTag;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Map;

/* loaded from: classes29.dex */
public final class GroupMemberTagGetResponse extends BaseResponse {

    @SerializedName("user_tag")
    public final Map<String, UserTag> a;

    @SerializedName("tag_conf")
    public final Map<String, TagItem> b;

    public final Map<String, TagItem> LJJLIIIJLJLI() {
        return this.b;
    }

    public final Map<String, UserTag> LJJLIIIJLLLLLLLZ() {
        return this.a;
    }
}
