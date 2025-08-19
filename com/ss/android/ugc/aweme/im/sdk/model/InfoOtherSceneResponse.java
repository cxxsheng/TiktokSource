package com.ss.android.ugc.aweme.im.sdk.model;

import com.bd.im.model.group.dispatch.GroupLinkInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes29.dex */
public final class InfoOtherSceneResponse extends BaseResponse {

    @SerializedName("group_share_info")
    public final GroupLinkInfo a;

    public final GroupLinkInfo LJJLIIIJLJLI() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("statusCode: ");
        sb.append(this.status_code);
        sb.append(", statusMsg: ");
        sb.append(this.status_msg);
        sb.append(", groupLinkInfo: ");
        sb.append(this.a);
        return StringBuilderCache.release(sb);
    }
}
