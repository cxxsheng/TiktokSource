package com.ss.android.ugc.aweme.fund.transfer.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;

/* loaded from: classes2.dex */
public final class TransferInfoResponse extends BaseResponse {

    @SerializedName("mask_name")
    public final String a;

    @SerializedName("risk_hint")
    public final String b;

    public final String LJJLIIIJLJLI() {
        return this.a;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public final String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TransferInfoResponse{maskName=");
        sb.append(this.a);
        sb.append(", antiFraudTips=");
        sb.append(this.b);
        sb.append(",status=");
        sb.append(this.status_code);
        sb.append(", message=");
        sb.append(this.status_msg);
        sb.append(", logId=");
        BaseResponse.ServerTimeExtra serverTimeExtra = this.extra;
        if (serverTimeExtra != null) {
            str = serverTimeExtra.logid;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
