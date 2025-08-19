package com.ss.android.ugc.aweme.fund.transfer.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes26.dex */
public final class TransferRemindResponse extends BaseResponse {

    @SerializedName("biz_msg")
    public final String b;

    @SerializedName("biz_code")
    public final int a = -1;

    @SerializedName("notify_status")
    public final int c = -1;

    public final int LJJLIIIJLJLI() {
        return this.a;
    }

    public final int LJJLIIIJLLLLLLLZ() {
        return this.c;
    }

    public final String getBizMsg() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransferRemindResponse(bizCode=");
        sb.append(this.a);
        sb.append(", bizMsg=");
        sb.append(this.b);
        sb.append(", notifyStatus=");
        sb.append(this.c);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
