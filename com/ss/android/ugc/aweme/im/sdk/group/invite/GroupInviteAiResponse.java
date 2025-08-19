package com.ss.android.ugc.aweme.im.sdk.group.invite;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes44.dex */
public final class GroupInviteAiResponse extends BaseResponse {

    @SerializedName("bots")
    public final List<Bot> a;

    @SerializedName("next_cursor")
    public final Long b = 0L;

    @SerializedName("has_more")
    public final Boolean c = Boolean.FALSE;

    public final List<Bot> LJJLIIIJLJLI() {
        return this.a;
    }

    public final Boolean getHasMore() {
        return this.c;
    }

    public final Long getNextCursor() {
        return this.b;
    }
}
