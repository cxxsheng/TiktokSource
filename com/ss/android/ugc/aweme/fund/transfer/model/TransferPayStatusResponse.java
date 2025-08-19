package com.ss.android.ugc.aweme.fund.transfer.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes26.dex */
public final class TransferPayStatusResponse extends BaseResponse {

    @SerializedName("pay_status")
    public final int a = -1;

    @SerializedName("biz_code")
    public final String b = "";

    @SerializedName("biz_msg")
    public final String c;

    @SerializedName("retry_duration")
    public final int d;

    @SerializedName("continue_query")
    public final boolean e;

    public final boolean LJJLIIIJLJLI() {
        return this.e;
    }

    public final int LJJLIIIJLLLLLLLZ() {
        return this.a;
    }

    public final int LJJLIIJ() {
        return this.d;
    }

    public final String getBizMsg() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransferPayStatusResponse(payStatus=");
        sb.append(this.a);
        sb.append(", bizCode=");
        sb.append(this.b);
        sb.append(", retryDuration=");
        sb.append(this.d);
        sb.append(", bizMsg=");
        sb.append(this.c);
        sb.append(", continueQuery=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
