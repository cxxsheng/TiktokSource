package com.ss.android.ugc.aweme.im.group.impl.business.setting.model;

import X.C1832140xfV;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes31.dex */
public final class GroupUpdateResponse extends BaseResponse {

    @SerializedName("update_fail_popup")
    public C1832140xfV a;

    public final C1832140xfV LJJLIIIJLJLI() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("statusCode:");
        sb.append(this.status_code);
        sb.append(", statusMsg:");
        sb.append(this.status_msg);
        return StringBuilderCache.release(sb);
    }
}
