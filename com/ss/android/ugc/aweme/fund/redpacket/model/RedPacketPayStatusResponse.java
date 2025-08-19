package com.ss.android.ugc.aweme.fund.redpacket.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes26.dex */
public final class RedPacketPayStatusResponse extends BaseResponse {

    @SerializedName("pay_status")
    public int a = -1;

    @SerializedName("biz_code")
    public int b = -1;

    @SerializedName("retry_duration")
    public int c;

    @SerializedName("failed_toast")
    public String d;

    @SerializedName("continue_query")
    public boolean e;

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketPayStatusResponse{payStatus=");
        sb.append(this.a);
        sb.append(", bizCode=");
        sb.append(this.b);
        sb.append(", retryDuration=");
        sb.append(this.c);
        sb.append(", bizMsg=");
        sb.append(this.d);
        sb.append(", continueQuery=");
        sb.append(this.e);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
