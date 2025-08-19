package com.ss.android.ugc.aweme.duet.model;

import X.C1326240kVX;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;

/* loaded from: classes2.dex */
public final class DuetDetailResponse extends BaseResponse {

    @SerializedName("duet_info")
    public C1326240kVX a;

    @SerializedName("log_pb")
    public LogPbBean b;

    public final C1326240kVX LJJLIIIJLJLI() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DuetDetailResponse(duetInfo=");
        sb.append(this.a);
        sb.append(", logPb=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
