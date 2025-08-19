package com.ss.android.ugc.aweme.im.sdk.group.model;

import com.bd.im.model.group.tag.TagItem;
import com.bd.im.model.group.tag.UserTag;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.Map;

/* loaded from: classes29.dex */
public final class GroupMemberTagScanResponse extends BaseResponse {

    @SerializedName("has_more")
    public final Boolean a;

    @SerializedName("next_cursor")
    public final Long b;

    @SerializedName("user_tag")
    public final Map<String, UserTag> c;

    @SerializedName("tag_conf")
    public final Map<String, TagItem> d;

    public final Map<String, TagItem> LJJLIIIJLJLI() {
        return this.d;
    }

    public final Map<String, UserTag> LJJLIIIJLLLLLLLZ() {
        return this.c;
    }

    public final Boolean getHasMore() {
        return this.a;
    }

    public final Long getNextCursor() {
        return this.b;
    }
}
