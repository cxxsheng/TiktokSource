package com.ss.android.ugc.aweme.feed.danmaku.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes54.dex */
public final class DanmakuUserPrivilegeResp extends BaseResponse {

    @SerializedName("is_forbid_set")
    public final boolean a;

    @SerializedName("forbid_msg")
    public final String b;

    public final String LJJLIIIJLJLI() {
        return this.b;
    }

    public final boolean LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DanmakuUserPrivilegeResp(status_code=");
        sb.append(this.status_code);
        sb.append(", status_msg=");
        sb.append(this.status_msg);
        sb.append(", is_forbid_set=");
        sb.append(this.a);
        sb.append(", forbid_msg=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
